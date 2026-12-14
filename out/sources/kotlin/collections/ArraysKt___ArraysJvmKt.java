package kotlin.collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ArraysKt___ArraysJvmKt extends c {
    public static List e(int[] iArr) {
        Intrinsics.j(iArr, "<this>");
        return new ArraysKt___ArraysJvmKt$asList$3(iArr);
    }

    public static List f(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        List listA = d.a(objArr);
        Intrinsics.i(listA, "asList(...)");
        return listA;
    }

    public static byte[] g(byte[] bArr, byte[] destination, int i7, int i8, int i9) {
        Intrinsics.j(bArr, "<this>");
        Intrinsics.j(destination, "destination");
        System.arraycopy(bArr, i8, destination, i7, i9 - i8);
        return destination;
    }

    public static float[] h(float[] fArr, float[] destination, int i7, int i8, int i9) {
        Intrinsics.j(fArr, "<this>");
        Intrinsics.j(destination, "destination");
        System.arraycopy(fArr, i8, destination, i7, i9 - i8);
        return destination;
    }

    public static Object[] i(Object[] objArr, Object[] destination, int i7, int i8, int i9) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(destination, "destination");
        System.arraycopy(objArr, i8, destination, i7, i9 - i8);
        return destination;
    }

    public static /* synthetic */ byte[] j(byte[] bArr, byte[] bArr2, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i7 = 0;
        }
        if ((i10 & 4) != 0) {
            i8 = 0;
        }
        if ((i10 & 8) != 0) {
            i9 = bArr.length;
        }
        return g(bArr, bArr2, i7, i8, i9);
    }

    public static /* synthetic */ Object[] k(Object[] objArr, Object[] objArr2, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i7 = 0;
        }
        if ((i10 & 4) != 0) {
            i8 = 0;
        }
        if ((i10 & 8) != 0) {
            i9 = objArr.length;
        }
        return i(objArr, objArr2, i7, i8, i9);
    }

    public static byte[] l(byte[] bArr, int i7, int i8) {
        Intrinsics.j(bArr, "<this>");
        b.c(i8, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i8);
        Intrinsics.i(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] m(Object[] objArr, int i7, int i8) {
        Intrinsics.j(objArr, "<this>");
        b.c(i8, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i7, i8);
        Intrinsics.i(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static void n(int[] iArr, int i7, int i8, int i9) {
        Intrinsics.j(iArr, "<this>");
        Arrays.fill(iArr, i8, i9, i7);
    }

    public static void o(Object[] objArr, Object obj, int i7, int i8) {
        Intrinsics.j(objArr, "<this>");
        Arrays.fill(objArr, i7, i8, obj);
    }

    public static /* synthetic */ void p(int[] iArr, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = iArr.length;
        }
        n(iArr, i7, i8, i9);
    }

    public static /* synthetic */ void q(Object[] objArr, Object obj, int i7, int i8, int i9, Object obj2) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            i8 = objArr.length;
        }
        o(objArr, obj, i7, i8);
    }

    public static int[] r(int[] iArr, int i7) {
        Intrinsics.j(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i7;
        Intrinsics.g(iArrCopyOf);
        return iArrCopyOf;
    }

    public static int[] s(int[] iArr, int[] elements) {
        Intrinsics.j(iArr, "<this>");
        Intrinsics.j(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        Intrinsics.g(iArrCopyOf);
        return iArrCopyOf;
    }

    public static Object[] t(Object[] objArr, Object[] elements) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(elements, "elements");
        int length = objArr.length;
        int length2 = elements.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(elements, 0, objArrCopyOf, length, length2);
        Intrinsics.g(objArrCopyOf);
        return objArrCopyOf;
    }

    public static final void u(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    public static final void v(Object[] objArr, Comparator comparator) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static Double[] w(double[] dArr) {
        Intrinsics.j(dArr, "<this>");
        Double[] dArr2 = new Double[dArr.length];
        int length = dArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            dArr2[i7] = Double.valueOf(dArr[i7]);
        }
        return dArr2;
    }
}
