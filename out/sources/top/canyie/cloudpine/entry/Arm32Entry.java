package top.canyie.cloudpine.entry;

import k6.a;
import k6.c;
import top.canyie.cloudpine.Pine;
import top.canyie.cloudpine.b;

/* JADX INFO: loaded from: classes8.dex */
public final class Arm32Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f60274a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f60275b = new float[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f60276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f60277d;

    private static class ParamTypesCache {
        int crLength;
        int fpLength;
        int stackLength;

        private ParamTypesCache() {
        }
    }

    static {
        int i7 = b.f60264a;
        f60276c = i7 >= 23;
        f60277d = i7 >= 31;
    }

    private static c a(Pine.HookRecord hookRecord, int i7, Object[] objArr) {
        int i8;
        int i9;
        int iMin;
        if (hookRecord.paramTypesCache == null) {
            iMin = !hookRecord.isStatic ? 1 : 0;
            int i10 = 0;
            int i11 = 0;
            i8 = iMin;
            for (Class<?> cls : hookRecord.paramTypes) {
                if (cls == Double.TYPE) {
                    i10++;
                    i8++;
                } else if (cls == Float.TYPE) {
                    i11++;
                } else {
                    if (cls == Long.TYPE) {
                        if (iMin == 0) {
                            iMin++;
                        }
                        if (iMin < 3) {
                            iMin++;
                        }
                        i8++;
                    }
                    if (iMin < 3) {
                        iMin++;
                    }
                }
                i8++;
            }
            i9 = (i10 * 2) + i11;
            ParamTypesCache paramTypesCache = new ParamTypesCache();
            paramTypesCache.crLength = iMin;
            paramTypesCache.stackLength = i8;
            paramTypesCache.fpLength = i9;
            hookRecord.paramTypesCache = paramTypesCache;
        } else {
            ParamTypesCache paramTypesCache2 = (ParamTypesCache) hookRecord.paramTypesCache;
            int i12 = paramTypesCache2.crLength;
            i8 = paramTypesCache2.stackLength;
            i9 = paramTypesCache2.fpLength;
            iMin = i12;
        }
        float[] fArr = f60275b;
        if (!f60276c) {
            iMin = Math.min(iMin + i9, 3);
        } else if (i9 != 0) {
            fArr = new float[Math.min(a.a(i9), 16)];
        }
        int[] iArr = iMin != 0 ? new int[iMin] : f60274a;
        int[] iArr2 = i8 != 0 ? new int[i8] : f60274a;
        Pine.getArgsArm32(hookRecord.artMethod, i7, iArr, iArr2, fArr, objArr);
        return new c(iArr, iArr2, fArr);
    }

    private static boolean booleanBridge(int i7, Object obj, int i8) throws Throwable {
        return ((Boolean) handleBridge(i7, obj, i8)).booleanValue();
    }

    private static byte byteBridge(int i7, Object obj, int i8) throws Throwable {
        return ((Byte) handleBridge(i7, obj, i8)).byteValue();
    }

    private static char charBridge(int i7, Object obj, int i8) throws Throwable {
        return ((Character) handleBridge(i7, obj, i8)).charValue();
    }

    private static double doubleBridge(int i7, Object obj, int i8) throws Throwable {
        return ((Double) handleBridge(i7, obj, i8)).doubleValue();
    }

    private static float floatBridge(int i7, Object obj, int i8) throws Throwable {
        return ((Float) handleBridge(i7, obj, i8)).floatValue();
    }

    private static Object handleBridge(int i7, Object obj, int i8) throws Throwable {
        Object obj2;
        int i9;
        Object[] objArr;
        int i10;
        int i11;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        int i12;
        int i13;
        int i14;
        char c7;
        Object objValueOf4;
        int i15;
        int i16;
        int i17;
        Pine.log("handleBridge: artMethod=%#x  extras=%#x sp=%#x", Integer.valueOf(i7), 0, Integer.valueOf(i8));
        Pine.HookRecord hookRecord = Pine.getHookRecord(i7);
        Object[] objArr2 = new Object[hookRecord.paramNumber];
        c cVarA = a(hookRecord, i8, objArr2);
        int[] iArr = (int[]) cVarA.f48722a;
        int[] iArr2 = (int[]) cVarA.f48723b;
        float[] fArr = (float[]) cVarA.f48724c;
        Pine.currentArtThread0();
        char c8 = 1;
        if (hookRecord.isStatic) {
            obj2 = null;
            i9 = 0;
        } else {
            obj2 = obj;
            i9 = 1;
        }
        int i18 = i9;
        int i19 = hookRecord.paramNumber;
        if (i19 > 0) {
            objArr = new Object[i19];
            int i20 = 0;
            int iMax = 0;
            int iMax2 = 0;
            int i21 = 0;
            while (i20 < hookRecord.paramNumber) {
                Class<?> cls = hookRecord.paramTypes[i20];
                if (cls == Double.TYPE) {
                    iMax = Math.max(iMax, a.a(iMax2));
                    if (iMax < fArr.length) {
                        int i22 = iMax + 1;
                        float f7 = fArr[iMax];
                        iMax += 2;
                        objValueOf3 = Double.valueOf(a.b(f7, fArr[i22]));
                        i18++;
                    } else {
                        if (i9 >= iArr.length || f60276c) {
                            i16 = iArr2[i18];
                        } else {
                            int i23 = i9 + 1;
                            int i24 = iArr[i9];
                            i9 = i23;
                            i16 = i24;
                        }
                        i18++;
                        if (i9 >= iArr.length || f60276c) {
                            i13 = i9;
                            i17 = iArr2[i18];
                        } else {
                            i13 = i9 + 1;
                            i17 = iArr[i9];
                        }
                        objValueOf3 = Double.valueOf(a.c(i16, i17));
                        i9 = i13;
                    }
                    objArr[i20] = objValueOf3;
                    c7 = 1;
                    i18++;
                } else {
                    if (cls == Float.TYPE) {
                        if (iMax2 % 2 == 0) {
                            iMax2 = Math.max(iMax, iMax2);
                        }
                        if (iMax2 < fArr.length) {
                            objValueOf4 = Float.valueOf(fArr[iMax2]);
                            iMax2++;
                        } else {
                            if (i9 >= iArr.length || f60276c) {
                                int i25 = i9;
                                i15 = iArr2[i18];
                                i11 = i25;
                            } else {
                                i11 = i9 + 1;
                                i15 = iArr[i9];
                            }
                            objValueOf = Float.valueOf(Float.intBitsToFloat(i15));
                        }
                        objValueOf3 = objValueOf4;
                        objArr[i20] = objValueOf3;
                        c7 = 1;
                        i18++;
                    } else if (cls != Long.TYPE) {
                        if (i9 < iArr.length) {
                            i11 = i9 + 1;
                            i10 = iArr[i9];
                        } else {
                            int i26 = i9;
                            i10 = iArr2[i18];
                            i11 = i26;
                        }
                        if (cls.isPrimitive()) {
                            if (cls == Integer.TYPE) {
                                objValueOf2 = Integer.valueOf(i10);
                            } else if (cls == Boolean.TYPE) {
                                objValueOf2 = Boolean.valueOf(i10 != 0);
                            } else if (cls == Short.TYPE) {
                                objValueOf2 = Short.valueOf((short) i10);
                            } else if (cls == Character.TYPE) {
                                objValueOf2 = Character.valueOf((char) i10);
                            } else {
                                if (cls != Byte.TYPE) {
                                    throw new AssertionError("Unknown primitive type: " + cls);
                                }
                                objValueOf2 = Byte.valueOf((byte) i10);
                            }
                            i9 = i11;
                            objValueOf3 = objValueOf2;
                        } else {
                            objValueOf = objArr2[i21];
                            i21++;
                        }
                        objArr[i20] = objValueOf3;
                        c7 = 1;
                        i18++;
                    } else if (i9 == 0 && hookRecord.isStatic && f60276c) {
                        objArr[i20] = Long.valueOf(a.d(iArr[c8], iArr[2]));
                        i18 += 2;
                        c7 = c8;
                        i9 = 3;
                    } else {
                        if (i9 == 2 && f60277d) {
                            i9 = 3;
                        }
                        if (i9 < iArr.length) {
                            int i27 = i9 + 1;
                            int i28 = iArr[i9];
                            i9 = i27;
                            i12 = i28;
                        } else {
                            i12 = iArr2[i18];
                        }
                        i18++;
                        if (i9 < iArr.length) {
                            i13 = i9 + 1;
                            i14 = iArr[i9];
                        } else {
                            i13 = i9;
                            i14 = iArr2[i18];
                        }
                        objValueOf3 = Long.valueOf(a.d(i12, i14));
                        i9 = i13;
                        objArr[i20] = objValueOf3;
                        c7 = 1;
                        i18++;
                    }
                    objValueOf4 = objValueOf;
                    i9 = i11;
                    objValueOf3 = objValueOf4;
                    objArr[i20] = objValueOf3;
                    c7 = 1;
                    i18++;
                }
                i20++;
                c8 = c7;
            }
        } else {
            objArr = Pine.EMPTY_OBJECT_ARRAY;
        }
        return Pine.handleCall(hookRecord, obj2, objArr);
    }

    private static int intBridge(int i7, Object obj, int i8) throws Throwable {
        return ((Integer) handleBridge(i7, obj, i8)).intValue();
    }

    private static long longBridge(int i7, Object obj, int i8) throws Throwable {
        return ((Long) handleBridge(i7, obj, i8)).longValue();
    }

    private static Object objectBridge(int i7, Object obj, int i8) throws Throwable {
        return handleBridge(i7, obj, i8);
    }

    private static short shortBridge(int i7, Object obj, int i8) throws Throwable {
        return ((Short) handleBridge(i7, obj, i8)).shortValue();
    }

    private static void voidBridge(int i7, Object obj, int i8) throws Throwable {
        handleBridge(i7, obj, i8);
    }
}
