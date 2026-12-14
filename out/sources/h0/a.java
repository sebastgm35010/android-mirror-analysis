package h0;

import g0.b;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class[] f47766a = {Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE};

    public static int a(Class[] clsArr, Class[] clsArr2, Class[] clsArr3) {
        float fD = d(clsArr3, clsArr);
        float fD2 = d(clsArr3, clsArr2);
        if (fD < fD2) {
            return -1;
        }
        return fD2 < fD ? 1 : 0;
    }

    private static float b(Class cls, Class cls2) {
        if (cls2.isPrimitive()) {
            return c(cls, cls2);
        }
        float f7 = 0.0f;
        while (cls != null && !cls2.equals(cls)) {
            if (cls2.isInterface() && b.c(cls, cls2)) {
                f7 += 0.25f;
                break;
            }
            f7 += 1.0f;
            cls = cls.getSuperclass();
        }
        return cls == null ? f7 + 1.5f : f7;
    }

    private static float c(Class cls, Class cls2) {
        float f7;
        if (cls.isPrimitive()) {
            f7 = 0.0f;
        } else {
            cls = b.h(cls);
            f7 = 0.1f;
        }
        int i7 = 0;
        while (cls != cls2) {
            Class[] clsArr = f47766a;
            if (i7 >= clsArr.length) {
                break;
            }
            if (cls == clsArr[i7]) {
                f7 += 0.1f;
                if (i7 < clsArr.length - 1) {
                    cls = clsArr[i7 + 1];
                }
            }
            i7++;
        }
        return f7;
    }

    private static float d(Class[] clsArr, Class[] clsArr2) {
        float fB = 0.0f;
        for (int i7 = 0; i7 < clsArr.length; i7++) {
            fB += b(clsArr[i7], clsArr2[i7]);
        }
        return fB;
    }
}
