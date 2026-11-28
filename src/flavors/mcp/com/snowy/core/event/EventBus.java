package com.snowy.core.event;

import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.util.Uninject;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class EventBus {
   private static final Logger LOGGER = LogManager.getLogger(S.d("CMbtXYcrc6qSaz/B", 256443479));
   private final List<EventBus.Handler> handlers = new CopyOnWriteArrayList<>();
   private final Map<Class<?>, List<EventBus.Handler>> byType = new ConcurrentHashMap<>();
   public static volatile boolean PROFILE;
   public static volatile long DISPATCH_NANOS;
   public static volatile int FAILURES;
   public static volatile long DISPATCH_CALLS;
   public static volatile long DISPATCH_BYTES;
   public static final Map<String, long[]> BY_EVENT = new ConcurrentHashMap<>();
   public static final Map<String, long[]> BY_HANDLER = new ConcurrentHashMap<>();
   private static final ThreadLocal<boolean[]> IN_DISPATCH = new ThreadLocal<boolean[]>() {
      protected boolean[] initialValue() {
         return new boolean[1];
      }
   };

   public void register(Object var1) {
      for (Class var2 = var1.getClass(); var2 != null && var2 != Object.class; var2 = var2.getSuperclass()) {
         for (Method var6 : var2.getDeclaredMethods()) {
            if (var6.isAnnotationPresent(SubscribeEvent.class)
               && var6.getParameterTypes().length == 1
               && Event.class.isAssignableFrom(var6.getParameterTypes()[0])) {
               var6.setAccessible(true);
               this.handlers.add(new EventBus.Handler(var1, var6, var6.getAnnotation(SubscribeEvent.class).priority()));
            }
         }
      }

      this.byType.clear();
   }

   public static long threadAllocatedBytes() {
      try {
         ThreadMXBean var0 = ManagementFactory.getThreadMXBean();
         return ((com.sun.management.ThreadMXBean)var0).getThreadAllocatedBytes(Thread.currentThread().getId());
      } catch (Throwable var1) {
         return 0L;
      }
   }

   public <T extends Event> T post(T var1) {
      if (Licensing.ok() && !Uninject.off()) {
         List var2 = this.byType.get(var1.getClass());
         if (var2 == null) {
            var2 = new ArrayList();

            for (EventBus.Handler var4 : this.handlers) {
               if (var4.method.getParameterTypes()[0].isAssignableFrom(var1.getClass())) {
                  var2.add(var4);
               }
            }

            Collections.sort(var2, new Comparator<EventBus.Handler>() {
               public int compare(EventBus.Handler var1, EventBus.Handler var2x) {
                  return Integer.compare(var2x.priority, var1.priority);
               }
            });
            this.byType.put(var1.getClass(), var2);
         }

         boolean[] var33 = PROFILE ? IN_DISPATCH.get() : null;
         boolean var34 = var33 != null && !var33[0];
         long var5 = var34 ? System.nanoTime() : 0L;
         long var7 = var34 ? threadAllocatedBytes() : 0L;
         if (var34) {
            var33[0] = true;
         }

         try {
            for (EventBus.Handler var10 : var2) {
               long var11 = var34 ? threadAllocatedBytes() : 0L;
               long var13 = var34 ? System.nanoTime() : 0L;

               try {
                  var10.method.invoke(var10.owner, var1);
               } catch (InvocationTargetException var30) {
                  FAILURES++;
                  LOGGER.error(
                     S.d("MHri6kIlbBMnGne/BkUAdoPvHlSpxkjIPdESxNJXcdoVcupFZHqg9/01NlIf7M+DzH+zuMP+1ddOWDg9QNtsfCHa", -1410548539),
                     new Object[]{var10.owner.getClass().getSimpleName(), var10.method.getName(), var1.getClass().getSimpleName(), var30.getCause()}
                  );
               } catch (IllegalAccessException var31) {
                  FAILURES++;
                  LOGGER.error(
                     S.d("7AinfZbP3B/z0yijp/st8f8KZs21YpiK6kPq7ikH27NIqFbehwOWdXyqe03NHGNOfGeRilBb8bq/X9j/qaafKFa9YOPt0A==", 667554207),
                     new Object[]{var10.method, var31}
                  );
               }

               if (var34) {
                  long var15 = System.nanoTime() - var13;
                  long var17 = threadAllocatedBytes() - var11;
                  String var19 = var10.owner.getClass().getSimpleName();
                  long[] var20 = BY_HANDLER.get(var19);
                  if (var20 == null) {
                     var20 = new long[3];
                     BY_HANDLER.put(var19, var20);
                  }

                  var20[0] += var15;
                  var20[1] += var17;
                  var20[2]++;
               }
            }
         } finally {
            if (var34) {
               var33[0] = false;
               long var22 = System.nanoTime() - var5;
               long var24 = threadAllocatedBytes() - var7;
               DISPATCH_NANOS += var22;
               DISPATCH_BYTES += var24;
               DISPATCH_CALLS = DISPATCH_CALLS + var2.size();
               long[] var26 = BY_EVENT.get(var1.getClass().getSimpleName());
               if (var26 == null) {
                  var26 = new long[3];
                  BY_EVENT.put(var1.getClass().getSimpleName(), var26);
               }

               var26[0] += var22;
               var26[1] += var24;
               var26[2]++;
            }
         }

         return (T)var1;
      } else {
         return (T)var1;
      }
   }

   private static final class Handler {
      final Object owner;
      final Method method;
      final int priority;

      Handler(Object var1, Method var2, int var3) {
         this.owner = var1;
         this.method = var2;
         this.priority = var3;
      }
   }
}
