package top.canyie.cloudpine.entry;

import k6.c;
import okhttp3.internal.ws.WebSocketProtocol;
import top.canyie.cloudpine.Pine;

/* JADX INFO: loaded from: classes8.dex */
public final class Arm64Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean[] f60278a = new boolean[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long[] f60279b = new long[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double[] f60280c = new double[0];

    private static class ParamTypesCache {
        int crLength;
        int fprLength;
        int stackLength;
        boolean[] typeWides;

        private ParamTypesCache() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0045  */
    /* JADX WARN: Code duplicated, block: B:31:0x0048  */
    /* JADX WARN: Code duplicated, block: B:33:0x004b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0050  */
    /* JADX WARN: Code duplicated, block: B:39:0x0056  */
    /* JADX WARN: Code duplicated, block: B:40:0x0059  */
    private static c a(Pine.HookRecord hookRecord, long j7, long j8, long j9, long j10, long j11, Object[] objArr) {
        int i7;
        int i8;
        int i9;
        boolean[] zArr;
        boolean z6;
        boolean z7;
        if (hookRecord.paramTypesCache == null) {
            int i10 = hookRecord.paramNumber;
            boolean z8 = hookRecord.isStatic;
            if (z8) {
                i7 = 0;
            } else {
                i10++;
                i7 = 1;
            }
            i8 = i7;
            if (i10 != 0) {
                zArr = new boolean[i10];
                if (!z8) {
                    zArr[0] = false;
                }
                i9 = 0;
                for (int i11 = 0; i11 < hookRecord.paramNumber; i11++) {
                    Class<?> cls = hookRecord.paramTypes[i11];
                    if (cls == Double.TYPE) {
                        z6 = true;
                    } else {
                        if (cls == Float.TYPE) {
                            z7 = false;
                            z6 = true;
                        } else if (cls == Long.TYPE) {
                            z6 = false;
                            z7 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            if (i9 < 8) {
                                i9++;
                            }
                        } else if (i7 < 7) {
                            i7++;
                        }
                        i8 += z7 ? 8 : 4;
                        if (hookRecord.isStatic) {
                            zArr[i11] = z7;
                        } else {
                            zArr[i11 + 1] = z7;
                        }
                    }
                    z7 = z6;
                    if (z6) {
                        if (i9 < 8) {
                            i9++;
                        }
                    } else if (i7 < 7) {
                        i7++;
                    }
                    i8 += z7 ? 8 : 4;
                    if (hookRecord.isStatic) {
                        zArr[i11] = z7;
                    } else {
                        zArr[i11 + 1] = z7;
                    }
                }
            } else {
                zArr = f60278a;
                i9 = 0;
            }
            ParamTypesCache paramTypesCache = new ParamTypesCache();
            paramTypesCache.crLength = i7;
            paramTypesCache.stackLength = i8;
            paramTypesCache.fprLength = i9;
            paramTypesCache.typeWides = (boolean[]) zArr.clone();
            hookRecord.paramTypesCache = paramTypesCache;
        } else {
            ParamTypesCache paramTypesCache2 = (ParamTypesCache) hookRecord.paramTypesCache;
            i7 = paramTypesCache2.crLength;
            i8 = paramTypesCache2.stackLength;
            i9 = paramTypesCache2.fprLength;
            zArr = (boolean[]) paramTypesCache2.typeWides.clone();
        }
        boolean[] zArr2 = zArr;
        int i12 = j7 != 0 ? i8 : 0;
        long[] jArr = i7 != 0 ? new long[i7] : f60279b;
        long[] jArr2 = i12 != 0 ? new long[i12] : f60279b;
        double[] dArr = i9 != 0 ? new double[i9] : f60280c;
        Pine.getArgsArm64(hookRecord.artMethod, j7, zArr2, jArr, jArr2, dArr, objArr);
        if (i7 >= 4) {
            jArr[3] = j8;
            if (i7 != 4) {
                jArr[4] = j9;
                if (i7 != 5) {
                    jArr[5] = j10;
                    if (i7 != 6) {
                        jArr[6] = j11;
                    }
                }
            }
        }
        return new c(jArr, jArr2, dArr);
    }

    static boolean booleanBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return ((Boolean) handleBridge(j7, obj, j8, j9, j10, j11, j12)).booleanValue();
    }

    static byte byteBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return ((Byte) handleBridge(j7, obj, j8, j9, j10, j11, j12)).byteValue();
    }

    static char charBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return ((Character) handleBridge(j7, obj, j8, j9, j10, j11, j12)).charValue();
    }

    static double doubleBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return ((Double) handleBridge(j7, obj, j8, j9, j10, j11, j12)).doubleValue();
    }

    static float floatBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return ((Float) handleBridge(j7, obj, j8, j9, j10, j11, j12)).floatValue();
    }

    private static Object handleBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        Object obj2;
        int i7;
        int i8;
        Object[] objArr;
        long j13;
        Object objValueOf;
        long jDoubleToLongBits;
        Pine.log("handleBridge: artMethod=%#x  extras=%#x sp=%#x", Long.valueOf(j7), 0L, Long.valueOf(j8));
        Pine.HookRecord hookRecord = Pine.getHookRecord(j7);
        Object[] objArr2 = new Object[hookRecord.paramNumber];
        c cVarA = a(hookRecord, j8, j9, j10, j11, j12, objArr2);
        long[] jArr = (long[]) cVarA.f48722a;
        long[] jArr2 = (long[]) cVarA.f48723b;
        double[] dArr = (double[]) cVarA.f48724c;
        Pine.currentArtThread0();
        if (hookRecord.isStatic) {
            obj2 = null;
            i7 = 0;
            i8 = 0;
        } else {
            obj2 = obj;
            i7 = 1;
            i8 = 1;
        }
        int i9 = hookRecord.paramNumber;
        if (i9 > 0) {
            objArr = new Object[i9];
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < hookRecord.paramNumber; i12++) {
                Class<?> cls = hookRecord.paramTypes[i12];
                if (cls == Double.TYPE) {
                    if (i10 < dArr.length) {
                        objValueOf = Double.valueOf(dArr[i10]);
                        i10++;
                    } else {
                        objValueOf = Double.valueOf(Double.longBitsToDouble(jArr2[i8]));
                    }
                } else if (cls == Float.TYPE) {
                    if (i10 < dArr.length) {
                        jDoubleToLongBits = Double.doubleToLongBits(dArr[i10]);
                        i10++;
                    } else {
                        jDoubleToLongBits = jArr2[i8];
                    }
                    objValueOf = Float.valueOf(Float.intBitsToFloat((int) (jDoubleToLongBits & 4294967295L)));
                } else {
                    if (i7 < jArr.length) {
                        j13 = jArr[i7];
                        i7++;
                    } else {
                        j13 = jArr2[i8];
                    }
                    if (!cls.isPrimitive()) {
                        objValueOf = objArr2[i11];
                        i11++;
                    } else if (cls == Integer.TYPE) {
                        objValueOf = Integer.valueOf((int) (j13 & 4294967295L));
                    } else if (cls == Long.TYPE) {
                        objValueOf = Long.valueOf(j13);
                    } else if (cls == Boolean.TYPE) {
                        objValueOf = Boolean.valueOf((j13 & 4294967295L) != 0);
                    } else if (cls == Short.TYPE) {
                        objValueOf = Short.valueOf((short) (j13 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
                    } else if (cls == Character.TYPE) {
                        objValueOf = Character.valueOf((char) (j13 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
                    } else {
                        if (cls != Byte.TYPE) {
                            throw new AssertionError("Unknown primitive type: " + cls);
                        }
                        objValueOf = Byte.valueOf((byte) (j13 & 255));
                    }
                }
                objArr[i12] = objValueOf;
                i8++;
            }
        } else {
            objArr = Pine.EMPTY_OBJECT_ARRAY;
        }
        return Pine.handleCall(hookRecord, obj2, objArr);
    }

    static int intBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return ((Integer) handleBridge(j7, obj, j8, j9, j10, j11, j12)).intValue();
    }

    static long longBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return ((Long) handleBridge(j7, obj, j8, j9, j10, j11, j12)).longValue();
    }

    static Object objectBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return handleBridge(j7, obj, j8, j9, j10, j11, j12);
    }

    static short shortBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        return ((Short) handleBridge(j7, obj, j8, j9, j10, j11, j12)).shortValue();
    }

    static void voidBridge(long j7, Object obj, long j8, long j9, long j10, long j11, long j12) throws Throwable {
        handleBridge(j7, obj, j8, j9, j10, j11, j12);
    }
}
