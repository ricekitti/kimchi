$ErrorActionPreference = 'Stop'
# Find Minecraft by its game window (LWJGL/GLFW), not the Attach API, so clients that disable
# attachment (Badlion) are still found. Prints "PID <n>" for each 1.8.9 (LWJGL) game, and "INFO <msg>"
# lines the loader relays. Adapted from OpenJade's find-minecraft.ps1.
Add-Type @'
using System;
using System.Text;
using System.Collections.Generic;
using System.Runtime.InteropServices;
public class SnowyWindows {
    public delegate bool Callback(IntPtr window, IntPtr parameter);
    [DllImport("user32.dll")] static extern bool EnumWindows(Callback callback, IntPtr parameter);
    [DllImport("user32.dll", CharSet = CharSet.Unicode)] static extern int GetClassName(IntPtr window, StringBuilder text, int length);
    [DllImport("user32.dll", CharSet = CharSet.Unicode)] static extern int GetWindowText(IntPtr window, StringBuilder text, int length);
    [DllImport("user32.dll")] static extern uint GetWindowThreadProcessId(IntPtr window, out uint pid);
    public uint Pid;
    public string ClassName;
    public string Title;
    public static SnowyWindows[] Find() {
        var results = new List<SnowyWindows>();
        EnumWindows((window, parameter) => {
            var name = new StringBuilder(256);
            var title = new StringBuilder(512);
            GetClassName(window, name, name.Capacity);
            GetWindowText(window, title, title.Capacity);
            uint pid;
            GetWindowThreadProcessId(window, out pid);
            if (name.ToString() == "LWJGL" || name.ToString() == "GLFW30"
                || title.ToString().IndexOf("minecraft", StringComparison.OrdinalIgnoreCase) >= 0)
                results.Add(new SnowyWindows { Pid = pid, ClassName = name.ToString(), Title = title.ToString() });
            return true;
        }, IntPtr.Zero);
        return results.ToArray();
    }
}
'@
$seen = @{}
foreach ($window in [SnowyWindows]::Find()) {
    if ($seen.ContainsKey($window.Pid)) { continue }
    try {
        $game = Get-Process -Id $window.Pid -ErrorAction Stop
        $modules = @($game.Modules | ForEach-Object { $_.ModuleName.ToLowerInvariant() })
        if ($modules -notcontains 'jvm.dll') { continue }
        $seen[$window.Pid] = $true
        if ($window.Title -and $window.Title.ToLowerInvariant().Contains('1.8.9')) {
            # Ornithe/Fabric run 1.8.9 on LWJGL 3 (legacy-lwjgl3) with a GLFW or SDL window, which the
            # branch below would reject as "modern". legacy-lwjgl3 still forwards Display.setTitle, so a
            # "1.8.9" in the window title means an injectable 1.8.9 game whatever its window backend.
            Write-Output "PID $($window.Pid)"
        } elseif ($window.ClassName -eq 'GLFW30' -or $modules -contains 'glfw.dll') {
            Write-Output "INFO Modern LWJGL game detected (PID $($window.Pid)); Snowy requires Minecraft 1.8.9."
        } elseif ($modules -contains 'lwjgl64.dll' -or $modules -contains 'lwjgl.dll') {
            Write-Output "PID $($window.Pid)"
        } else {
            Write-Output "INFO JVM game window detected (PID $($window.Pid)); wait until the game reaches its title screen."
        }
    } catch {
        Write-Output "INFO Could not inspect game window PID $($window.Pid). Run the loader under the same account and permissions as the game."
    }
}
