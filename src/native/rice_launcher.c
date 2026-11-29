#include <windows.h>
#include <wincrypt.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <wchar.h>

/* build_exe.py appends the JAR bytes and this fixed-size footer to the PE. */
#define FOOTER_SIZE 48
static const unsigned char MAGIC[8] = {'R', 'I', 'C', 'E', 'J', 'A', 'R', '1'};

static void prepare_console(void) {
    SetConsoleTitleW(L"Rice Injector | Minecraft 1.8.9");
    HANDLE output = GetStdHandle(STD_OUTPUT_HANDLE);
    DWORD mode;
    if (output != INVALID_HANDLE_VALUE && GetConsoleMode(output, &mode)
        && SetConsoleMode(output, mode | ENABLE_VIRTUAL_TERMINAL_PROCESSING)) {
        SetConsoleOutputCP(CP_UTF8);
        SetEnvironmentVariableW(L"RICE_COLOR", L"1");
        CONSOLE_SCREEN_BUFFER_INFO info;
        if (GetConsoleScreenBufferInfo(output, &info)) {
            wchar_t width[16], height[16];
            swprintf(width, 16, L"%d", info.srWindow.Right - info.srWindow.Left + 1);
            swprintf(height, 16, L"%d", info.srWindow.Bottom - info.srWindow.Top + 1);
            SetEnvironmentVariableW(L"RICE_CONSOLE_WIDTH", width);
            SetEnvironmentVariableW(L"RICE_CONSOLE_HEIGHT", height);
        }
    }
}

static void pause_if_new_console(void) {
    DWORD processes[4];
    if (GetConsoleProcessList(processes, 4) <= 1) {
        Sleep(5000);
    }
}

static int sha256_file(const wchar_t *path, unsigned char result[32]) {
    FILE *file = _wfopen(path, L"rb");
    HCRYPTPROV provider = 0;
    HCRYPTHASH hash = 0;
    DWORD length = 32;
    unsigned char buffer[65536];
    int okay = 0;
    if (!file) return 0;
    if (!CryptAcquireContextW(&provider, NULL, NULL, PROV_RSA_AES, CRYPT_VERIFYCONTEXT)) goto done;
    if (!CryptCreateHash(provider, CALG_SHA_256, 0, 0, &hash)) goto done;
    for (;;) {
        size_t count = fread(buffer, 1, sizeof(buffer), file);
        if (count && !CryptHashData(hash, buffer, (DWORD)count, 0)) goto done;
        if (count < sizeof(buffer)) {
            if (ferror(file)) goto done;
            break;
        }
    }
    okay = CryptGetHashParam(hash, HP_HASHVAL, result, &length, 0) && length == 32;
done:
    if (hash) CryptDestroyHash(hash);
    if (provider) CryptReleaseContext(provider, 0);
    fclose(file);
    return okay;
}

static int good_cache(const wchar_t *path, uint64_t size, const unsigned char digest[32]) {
    WIN32_FILE_ATTRIBUTE_DATA info;
    unsigned char actual[32];
    if (!GetFileAttributesExW(path, GetFileExInfoStandard, &info)) return 0;
    uint64_t found = ((uint64_t)info.nFileSizeHigh << 32) | info.nFileSizeLow;
    return found == size && sha256_file(path, actual) && memcmp(actual, digest, 32) == 0;
}

static int unpack_jar(const wchar_t *self, wchar_t *jar, size_t capacity) {
    FILE *source = _wfopen(self, L"rb");
    unsigned char footer[FOOTER_SIZE];
    uint64_t size;
    __int64 total;
    wchar_t temp[MAX_PATH], directory[MAX_PATH], staged[MAX_PATH];
    wchar_t suffix[17];
    FILE *target = NULL;
    if (!source) return 0;
    if (_fseeki64(source, 0, SEEK_END) != 0) goto fail;
    total = _ftelli64(source);
    if (total < FOOTER_SIZE || _fseeki64(source, total - FOOTER_SIZE, SEEK_SET) != 0) goto fail;
    if (fread(footer, 1, FOOTER_SIZE, source) != FOOTER_SIZE) goto fail;
    if (memcmp(footer + 40, MAGIC, 8) != 0) goto fail;
    memcpy(&size, footer + 32, 8);
    if (size == 0 || size > (uint64_t)(total - FOOTER_SIZE)) goto fail;
    if (!GetTempPathW(MAX_PATH, temp)) goto fail;
    if (swprintf(directory, MAX_PATH, L"%lsRice", temp) < 0) goto fail;
    if (!CreateDirectoryW(directory, NULL) && GetLastError() != ERROR_ALREADY_EXISTS) goto fail;
    for (int i = 0; i < 8; ++i) swprintf(suffix + i * 2, 3, L"%02x", footer[i]);
    suffix[16] = 0;
    if (swprintf(jar, capacity, L"%ls\\agent-%ls.jar", directory, suffix) < 0) goto fail;
    if (good_cache(jar, size, footer)) { fclose(source); return 1; }
    if (swprintf(staged, MAX_PATH, L"%ls\\agent-%ls-%lu.tmp", directory, suffix, GetCurrentProcessId()) < 0) goto fail;
    target = _wfopen(staged, L"wb");
    if (!target || _fseeki64(source, total - FOOTER_SIZE - (__int64)size, SEEK_SET) != 0) goto fail;
    uint64_t remaining = size;
    unsigned char buffer[65536];
    while (remaining) {
        size_t chunk = remaining < sizeof(buffer) ? (size_t)remaining : sizeof(buffer);
        if (fread(buffer, 1, chunk, source) != chunk || fwrite(buffer, 1, chunk, target) != chunk) goto fail;
        remaining -= chunk;
    }
    fclose(target); target = NULL;
    fclose(source); source = NULL;
    if (!good_cache(staged, size, footer)) goto fail;
    if (!MoveFileExW(staged, jar, MOVEFILE_REPLACE_EXISTING | MOVEFILE_WRITE_THROUGH)) {
        DeleteFileW(staged);
        return good_cache(jar, size, footer);
    }
    return 1;
fail:
    if (target) fclose(target);
    if (source) fclose(source);
    return 0;
}

static int regular_file(const wchar_t *path) {
    DWORD attributes = GetFileAttributesW(path);
    return attributes != INVALID_FILE_ATTRIBUTES && !(attributes & FILE_ATTRIBUTE_DIRECTORY);
}

static int find_java(wchar_t *result, size_t capacity) {
    wchar_t base[MAX_PATH];
    DWORD length = GetEnvironmentVariableW(L"JAVA_HOME", base, MAX_PATH);
    if (length && length < MAX_PATH && swprintf(result, capacity, L"%ls\\bin\\java.exe", base) > 0 && regular_file(result)) return 1;
    length = SearchPathW(NULL, L"java.exe", NULL, (DWORD)capacity, result, NULL);
    if (length && length < capacity && regular_file(result)) return 1;
    length = GetEnvironmentVariableW(L"APPDATA", base, MAX_PATH);
    if (!length || length >= MAX_PATH) return 0;
    const wchar_t *runtimes[] = {L"java-runtime-gamma", L"jre-legacy"};
    for (int i = 0; i < 2; ++i) {
        if (swprintf(result, capacity, L"%ls\\.minecraft\\runtime\\%ls\\windows-x64\\%ls\\bin\\java.exe", base, runtimes[i], runtimes[i]) > 0 && regular_file(result)) return 1;
    }
    return 0;
}

static const wchar_t *argument_tail(void) {
    const wchar_t *text = GetCommandLineW();
    if (*text == L'"') {
        ++text;
        while (*text && *text != L'"') ++text;
        if (*text) ++text;
    } else {
        while (*text && *text != L' ' && *text != L'\t') ++text;
    }
    while (*text == L' ' || *text == L'\t') ++text;
    return text;
}

int wmain(void) {
    prepare_console();
    wchar_t self[32768], jar[MAX_PATH], java[MAX_PATH];
    DWORD length = GetModuleFileNameW(NULL, self, 32768);
    if (!length || length >= 32768 || !unpack_jar(self, jar, MAX_PATH)) {
        fputs("Rice launcher could not read its embedded JAR. Rebuild or download the EXE again.\n", stderr);
        pause_if_new_console();
        return 1;
    }
    if (!find_java(java, MAX_PATH)) {
        fputs("Rice needs Java. Install a JDK or set JAVA_HOME, then try again.\n", stderr);
        pause_if_new_console();
        return 1;
    }
    const wchar_t *tail = argument_tail();
    size_t needed = wcslen(java) + wcslen(jar) + wcslen(tail) + 64;
    wchar_t *command = (wchar_t *)calloc(needed, sizeof(wchar_t));
    if (!command) return 1;
    swprintf(command, needed, L"\"%ls\" -Dfile.encoding=UTF-8 -jar \"%ls\" %ls", java, jar, tail);
    STARTUPINFOW startup;
    PROCESS_INFORMATION process;
    ZeroMemory(&startup, sizeof(startup));
    ZeroMemory(&process, sizeof(process));
    startup.cb = sizeof(startup);
    if (!CreateProcessW(java, command, NULL, NULL, TRUE, 0, NULL, NULL, &startup, &process)) {
        fwprintf(stderr, L"Rice could not start Java (Windows error %lu).\n", GetLastError());
        free(command);
        pause_if_new_console();
        return 1;
    }
    free(command);
    CloseHandle(process.hThread);
    WaitForSingleObject(process.hProcess, INFINITE);
    DWORD exit_code = 1;
    GetExitCodeProcess(process.hProcess, &exit_code);
    CloseHandle(process.hProcess);
    return (int)exit_code;
}
