package top.canyie.cloudpine.entry;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public class Arm64MarshmallowEntry {
    static boolean booleanBridge(long j7, long j8) throws Throwable {
        return booleanBridge(j7, j8, 0L);
    }

    static byte byteBridge(long j7, long j8) throws Throwable {
        return byteBridge(j7, j8, 0L);
    }

    static char charBridge(long j7, long j8) throws Throwable {
        return charBridge(j7, j8, 0L);
    }

    static double doubleBridge(long j7, long j8) throws Throwable {
        return doubleBridge(j7, j8, 0L);
    }

    static float floatBridge(long j7, long j8) throws Throwable {
        return floatBridge(j7, j8, 0L);
    }

    public static Method getBridge(String str, int i7) {
        if (i7 < 2) {
            i7 = 2;
        }
        Class[] clsArr = new Class[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            clsArr[i8] = Long.TYPE;
        }
        try {
            Method declaredMethod = Arm64MarshmallowEntry.class.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    static int intBridge(long j7, long j8) throws Throwable {
        return intBridge(j7, j8, 0L);
    }

    static long longBridge(long j7, long j8) throws Throwable {
        return longBridge(j7, j8, 0L);
    }

    static Object objectBridge(long j7, long j8) throws Throwable {
        return objectBridge(j7, j8, 0L);
    }

    static short shortBridge(long j7, long j8) throws Throwable {
        return shortBridge(j7, j8, 0L);
    }

    static void voidBridge(long j7, long j8) throws Throwable {
        voidBridge(j7, j8, 0L);
    }

    static boolean booleanBridge(long j7, long j8, long j9) throws Throwable {
        return booleanBridge(j7, j8, j9, 0L);
    }

    static byte byteBridge(long j7, long j8, long j9) throws Throwable {
        return byteBridge(j7, j8, j9, 0L);
    }

    static char charBridge(long j7, long j8, long j9) throws Throwable {
        return charBridge(j7, j8, j9, 0L);
    }

    static double doubleBridge(long j7, long j8, long j9) throws Throwable {
        return doubleBridge(j7, j8, j9, 0L);
    }

    static float floatBridge(long j7, long j8, long j9) throws Throwable {
        return floatBridge(j7, j8, j9, 0L);
    }

    static int intBridge(long j7, long j8, long j9) throws Throwable {
        return intBridge(j7, j8, j9, 0L);
    }

    static long longBridge(long j7, long j8, long j9) throws Throwable {
        return longBridge(j7, j8, j9, 0L);
    }

    static Object objectBridge(long j7, long j8, long j9) throws Throwable {
        return objectBridge(j7, j8, j9, 0L);
    }

    static short shortBridge(long j7, long j8, long j9) throws Throwable {
        return shortBridge(j7, j8, j9, 0L);
    }

    static void voidBridge(long j7, long j8, long j9) throws Throwable {
        voidBridge(j7, j8, j9, 0L);
    }

    static boolean booleanBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return booleanBridge(j7, j8, j9, j10, 0L);
    }

    static byte byteBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return byteBridge(j7, j8, j9, j10, 0L);
    }

    static char charBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return charBridge(j7, j8, j9, j10, 0L);
    }

    static double doubleBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return doubleBridge(j7, j8, j9, j10, 0L);
    }

    static float floatBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return floatBridge(j7, j8, j9, j10, 0L);
    }

    static int intBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return intBridge(j7, j8, j9, j10, 0L);
    }

    static long longBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return longBridge(j7, j8, j9, j10, 0L);
    }

    static Object objectBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return objectBridge(j7, j8, j9, j10, 0L);
    }

    static short shortBridge(long j7, long j8, long j9, long j10) throws Throwable {
        return shortBridge(j7, j8, j9, j10, 0L);
    }

    static void voidBridge(long j7, long j8, long j9, long j10) throws Throwable {
        voidBridge(j7, j8, j9, j10, 0L);
    }

    static boolean booleanBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return booleanBridge(j7, j8, j9, j10, j11, 0L);
    }

    static byte byteBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return byteBridge(j7, j8, j9, j10, j11, 0L);
    }

    static char charBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return charBridge(j7, j8, j9, j10, j11, 0L);
    }

    static double doubleBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return doubleBridge(j7, j8, j9, j10, j11, 0L);
    }

    static float floatBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return floatBridge(j7, j8, j9, j10, j11, 0L);
    }

    static int intBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return intBridge(j7, j8, j9, j10, j11, 0L);
    }

    static long longBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return longBridge(j7, j8, j9, j10, j11, 0L);
    }

    static Object objectBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return objectBridge(j7, j8, j9, j10, j11, 0L);
    }

    static short shortBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        return shortBridge(j7, j8, j9, j10, j11, 0L);
    }

    static void voidBridge(long j7, long j8, long j9, long j10, long j11) throws Throwable {
        voidBridge(j7, j8, j9, j10, j11, 0L);
    }

    static boolean booleanBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return booleanBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static byte byteBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return byteBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static char charBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return charBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static double doubleBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return doubleBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static float floatBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return floatBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static int intBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return intBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static long longBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return longBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static Object objectBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return objectBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static short shortBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return shortBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static void voidBridge(long j7, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        voidBridge(j7, j8, j9, j10, j11, j12, 0L);
    }

    static boolean booleanBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.booleanBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static byte byteBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.byteBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static char charBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.charBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static double doubleBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.doubleBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static float floatBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.floatBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static int intBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.intBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static long longBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.longBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static Object objectBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.objectBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static short shortBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        return Arm64Entry.shortBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }

    static void voidBridge(long j7, long j8, long j9, long j10, long j11, long j12, long j13) throws Throwable {
        Arm64Entry.voidBridge(j7, Long.valueOf(j8), j9, j10, j11, j12, j13);
    }
}
