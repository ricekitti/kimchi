package org.codehaus.commons.compiler;

import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.CodeSource;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.Permissions;
import java.security.Policy;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.security.ProtectionDomain;
import org.codehaus.commons.nullanalysis.NotNullByDefault;

public final class Sandbox {
   private final AccessControlContext accessControlContext;

   public Sandbox(PermissionCollection var1) {
      this.accessControlContext = new AccessControlContext(new ProtectionDomain[]{new ProtectionDomain(null, var1)});
   }

   public <R> R confine(PrivilegedAction<R> var1) {
      return AccessController.doPrivileged(var1, this.accessControlContext);
   }

   public <R> R confine(PrivilegedExceptionAction<R> var1) throws Exception {
      try {
         return AccessController.doPrivileged(var1, this.accessControlContext);
      } catch (PrivilegedActionException var3) {
         throw var3.getException();
      }
   }

   static {
      if (System.getSecurityManager() == null) {
         Policy.setPolicy(new Policy() {
            @NotNullByDefault(false)
            @Override
            public PermissionCollection getPermissions(CodeSource var1) {
               for (StackTraceElement var5 : Thread.currentThread().getStackTrace()) {
                  if ("sun.rmi.server.LoaderHandler".equals(var5.getClassName()) && "loadClass".equals(var5.getMethodName())) {
                     return new Permissions();
                  }
               }

               return super.getPermissions(var1);
            }

            @NotNullByDefault(false)
            @Override
            public boolean implies(ProtectionDomain var1, Permission var2) {
               return true;
            }
         });
         System.setSecurityManager(new SecurityManager());
      }
   }
}
