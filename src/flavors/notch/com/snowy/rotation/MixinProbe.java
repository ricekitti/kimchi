package com.snowy.rotation;

import com.snowy.auth.S;
import java.lang.reflect.Method;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class MixinProbe {
   private static final Logger LOGGER = LogManager.getLogger(S.d("FF6VMAatbbMLOpwO3dJQfrRF", 565081428));
   private static final String CONFIG = S.d("zIWLAtT1Ku9vpFuZGqGJKMjf98bROJujkMu0fO/Cym1Duw==", 1723296918);
   private static final String WALKING_SRG = S.d("F0Z9Uw6kdZwb76Jr+FG76Sop+DPir3syuIk=", 1339025904);

   private MixinProbe() {
   }

   public static void report() {
      LOGGER.info(
         S.d("LhRnrB2C3mpodzMrTznZpBd1ZIr8BferoZxErZcbxgo8z3UcOzZXnm05uMlO7W1akNIV+tFtY8b1YUIlWsbhmOiWlkhaoVC5Ql/wJ6JpK4eDcKBTxrSEBKAF", 2017294876),
         new Object[]{System.identityHashCode(RotationManager.get()), RotationManager.class.getClassLoader()}
      );
      if (injectedIntoPlayer()) {
         LOGGER.info(
            S.d(
               "wjiFRltElQAW7g5VUkRQj5oxQsFN/7haBMAiKy2qS25COP5Cxqh6unZ4AHy/Lf2PIb7r1Cdp+alzTJat5RXf2t8skA5NsZQ8R/FQekxsbkfUiK0dXbnm11qQ6w1sW6113Se4Cu31svyiU7TAC7bYkGQhKHKah1JBliWipuy3aWxjSHE4pAiI1w==",
               -1153775534
            )
         );
      } else {
         LOGGER.warn(
            S.d(
               "PR1ISh+kgtl9OOw5zzo0yXco32Xlcn7LVc8ZEIQejLjPfigbzFAfUt3MGkMNhLbuCep+LEaP4imHQCo+hFNz1zKDB/hrWLgQn9Ec9YvzO4wOMNbv/ulGcs+7O8+cP5L5h4jcT25JMJcwIuVL8BsbHa22NCFsz3lEmrCJbWG3fRF5xCIrP2BLKBMAav2vOdyO8T1CiWl2+nLpp2xHuBfw7Kuwqszhiq1TEr49FX6EnWz/k2Y68ti1xm28lLtQMz+wNh0QNqQF2sbDUlFCQRjEuMpNsCH1THZDFmo03LOaFHqF7h9S8NP5TC1CO/kqtFcclTIPrYebksqbiSqt7ca7XOYysL1LOP4ZDQOiFXpgiOIHNJDn4TBy+pgyz+K1iTgPJ186JI0kJPxeGFRhCncsAgANs9vpPOd5Sxmn/9C3M4FHkHfBWkjPPTWCewt4GsnyqiTeXvlv2SrcpKVDF0SYwh7QXbN2Yv2RiKrwQTkZ+zu/Gym/vtcXrLtfqj5pWmug1D8HigNvFxeMQx/TBWd1OsYk7T5aRTYHNFTNtThLXaFtepv26Rw6qYtXbiSKvjS6cMSN2idVJfGQf5DrXehCLeGZLORzBdvPDkv73/MJP29Buuo85AnyVbU6xBxRODDbSqMMtAVSYnndcBsBPyZZ7zxQi9wJeSJJZrTjJ8aSq3Lh61cS4CVg+lNCO1LeW+qYWlzuMVfrkSU7YgToG45YBYrNfJRS2gfMYYLRNXSEK/F99mBw7IhFPKu3mvu6EyCBt5vZve0Gd7J65OCCEeX8dA==",
               1720527746
            )
         );
         listPendingConfigs();
      }
   }

   public static boolean injectedIntoPlayer() {
      try {
         for (Method var3 : bew.class.getDeclaredMethods()) {
            if (var3.getName().contains(S.d("0kvEHwdxJgyamDCTgkA2erfU", 654568740))) {
               return true;
            }
         }
      } catch (Throwable var4) {
      }

      return false;
   }

   public static void reportPlayer(Object var0) {
      if (var0 != null) {
         StringBuilder var1 = new StringBuilder();

         for (Class var2 = var0.getClass(); var2 != null && !Object.class.equals(var2); var2 = var2.getSuperclass()) {
            var1.append(var1.length() == 0 ? "" : S.d("qbAt9mBtCLA=", -746817918)).append(var2.getName());
         }

         boolean var10 = bew.class.equals(var0.getClass());
         LOGGER.info(
            S.d("hvzbO4SZwC3JN5p4BS4yvcq332DJZJ7d5JsEgKECn7cdrxIqEmTPNaUh", -697408671),
            new Object[]{var1, var10 ? "" : S.d("Fd4+6h8Y74QYevwVNhy7H9YQLcGsARYXPoaokxnjcvlX9bpkAB8cxcnyWHjnH+mMakWPaVw2YqeZVXfQQSqiZQ==", 1281570762)}
         );
         StringBuilder var3 = new StringBuilder();

         try {
            for (Method var7 : bew.class.getDeclaredMethods()) {
               if (var7.getName().contains(S.d("n2CYkMS7IwQaP3NKKglM2sfI", 1062512586))) {
                  var3.append(var3.length() == 0 ? "" : S.d("ElNsBQ==", -1138903140)).append(var7.getName());
               }
            }
         } catch (Throwable var9) {
            var3.append(S.d("qMI8I81cOXWbLIWbJzDrN2EMKO+i3FaQw+YlxZxlGA0rUg==", 133212747));
         }

         LOGGER.info(
            S.d("qd5egzl8382yvHibbOBc5UiwU0ocXk1z09xJ0auvNr14aA6mNpBBaEd5uY5mzk0XNBNfZcKQJUGG+y/MuE2iF1FYRm6Zhm+HU3VJ+Gy2cfA=", -377123160),
            new Object[]{var3.length() == 0 ? S.d("UYpl1e2RQ3c=", -1998738706) : var3}
         );

         try {
            Method var11 = var0.getClass().getMethod(S.d("0s5hsbZfmvGVk8F2/VwohomKbfFQGI/PWZ8=", 542392844));
            LOGGER.info(
               S.d("VRvD1pXyr7r8SCD1AQv1iBMNUse3C0ZAGPDcelFEikBn3dFJUT7SwQ==", -777420169),
               new Object[]{S.d("v59WsabmXVKvQBQ8yNHqV+GFDZDim1+mLP8=", -1645677945), var11.getDeclaringClass().getName()}
            );
         } catch (Throwable var8) {
            LOGGER.info(
               S.d(
                  "NHUyyINTgmY5GPHTC1nH0YgzzBPPa6DmRF8GrWIeXyW1GrIfwOi/eNxcLbNG0EHZF6sDgfZkg2EZ/EMTzE9Ngr7DNtnCgfmvlceNeavUuVnBQMZ8t7B+sSCHaf9DXnrUsQkkq5H7Q8FfRv+v8HlnZiDu",
                  911049650
               ),
               new Object[]{S.d("9iwooncyMUcPWtmDBHp/tBxOhvPTLL24SSg=", 558988126)}
            );
         }
      }
   }

   private static void listPendingConfigs() {
      try {
         ClassLoader var0 = launchClassLoader();
         Class var1 = Class.forName(S.d("7lW970iTVoM6S38HuOHaMZbksh3ymwy7xTssHvgVKu8Y16Zf/Z/jvqtce2YO4k5ZmwWyhBtaufxYV4ogWJ7msl/xijs=", -193217108), true, var0);
         LOGGER.info(S.d("3NPu2cHuKQdw+ekbNKWMX//iU8JwFYEzzQtjtmzUNj0=", 1203304337), new Object[]{sourceOf(var1)});
         Object var2 = var1.getMethod(S.d("LqQU4grGcXlWk8yqKfj7pwGJ9t8=", -1968073615)).invoke(null);
         StringBuilder var3 = new StringBuilder();

         for (Object var5 : (Iterable)var2) {
            var3.append(var3.length() == 0 ? "" : S.d("VxzjiQ==", 114059336))
               .append(var5.getClass().getMethod(S.d("pSgB1LSH0c8dQoH4Q/o=", 24884491)).invoke(var5));
         }

         LOGGER.info(
            S.d("qtqekPb+hRegHEtc5bRMOgiukkcBiqF03XxMopOkdPtKJR39M0EyQusrNfJ6GSIgipdZG3fZIJ4fi4NsYUiFM72kJybMNesi", -1749076580),
            new Object[]{var3.length() == 0 ? S.d("ZLK6/T8l9Sw=", 912861903) : var3}
         );
      } catch (Throwable var6) {
         LOGGER.warn(
            S.d("xbMPz2PccIP8IhpgmgatPwhO0NVTVEfopWmnoxoHFqFS3OunwFNcfzQ9elOLNej3Ys1VWSOWyeDS5/chU3Ji2MyxZTvyV4gcSm0EIWGeSfYz2g8jmTs=", -355988685), var6
         );
      }
   }

   private static String sourceOf(Class<?> var0) {
      try {
         return var0.getProtectionDomain().getCodeSource().getLocation()
            + S.d("17owzG0kYZDW3Fr5q4uzccGS", 1342185279)
            + var0.getClassLoader()
            + S.d("gZg=", -2031012796);
      } catch (Throwable var2) {
         return S.d("e3vDGOdYigCXvNdVhihkVti8tD/vA5AFyOT4awn/gnNwUIxAxuk=", -806657269);
      }
   }

   private static ClassLoader launchClassLoader() {
      try {
         Object var0 = Class.forName(S.d("2nz25mTn+ZLcaC9A75d1ktUtt944SQF1nYMTUKs2kvyK5fZQomGt7PRNGS2+6xWEMQ1PPGwdoGnIS6qP4nY0gQNWrd8=", 1501734650))
            .getField(S.d("YdARqqIUSR1k99w+xw7d2/Vzk+PWRA==", -1859283470))
            .get(null);
         if (var0 instanceof ClassLoader) {
            return (ClassLoader)var0;
         }
      } catch (Throwable var1) {
      }

      return MixinProbe.class.getClassLoader();
   }
}
