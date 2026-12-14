package kotlin.collections;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ArraysKt___ArraysKt extends ArraysKt___ArraysJvmKt {

    static final class a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object[] f48808b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object[] objArr) {
            super(0);
            this.f48808b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke() {
            return ArrayIteratorKt.a(this.f48808b);
        }
    }

    public static boolean A(char[] cArr, char c7) {
        Intrinsics.j(cArr, "<this>");
        return R(cArr, c7) >= 0;
    }

    public static List A0(short[] sArr) {
        Intrinsics.j(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? J0(sArr) : e.e(Short.valueOf(sArr[0]));
        }
        return f.k();
    }

    public static boolean B(int[] iArr, int i7) {
        Intrinsics.j(iArr, "<this>");
        return S(iArr, i7) >= 0;
    }

    public static List B0(boolean[] zArr) {
        Intrinsics.j(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? K0(zArr) : e.e(Boolean.valueOf(zArr[0]));
        }
        return f.k();
    }

    public static boolean C(long[] jArr, long j7) {
        Intrinsics.j(jArr, "<this>");
        return T(jArr, j7) >= 0;
    }

    public static final List C0(byte[] bArr) {
        Intrinsics.j(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b7 : bArr) {
            arrayList.add(Byte.valueOf(b7));
        }
        return arrayList;
    }

    public static boolean D(Object[] objArr, Object obj) {
        Intrinsics.j(objArr, "<this>");
        return U(objArr, obj) >= 0;
    }

    public static final List D0(char[] cArr) {
        Intrinsics.j(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c7 : cArr) {
            arrayList.add(Character.valueOf(c7));
        }
        return arrayList;
    }

    public static boolean E(short[] sArr, short s6) {
        Intrinsics.j(sArr, "<this>");
        return V(sArr, s6) >= 0;
    }

    public static final List E0(double[] dArr) {
        Intrinsics.j(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d7 : dArr) {
            arrayList.add(Double.valueOf(d7));
        }
        return arrayList;
    }

    public static final boolean F(boolean[] zArr, boolean z6) {
        Intrinsics.j(zArr, "<this>");
        return W(zArr, z6) >= 0;
    }

    public static final List F0(float[] fArr) {
        Intrinsics.j(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f7 : fArr) {
            arrayList.add(Float.valueOf(f7));
        }
        return arrayList;
    }

    public static List G(Object[] objArr, int i7) {
        Intrinsics.j(objArr, "<this>");
        if (i7 >= 0) {
            return q0(objArr, kotlin.ranges.d.f(objArr.length - i7, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i7 + " is less than zero.").toString());
    }

    public static final List G0(int[] iArr) {
        Intrinsics.j(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i7 : iArr) {
            arrayList.add(Integer.valueOf(i7));
        }
        return arrayList;
    }

    public static List H(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return (List) I(objArr, new ArrayList());
    }

    public static final List H0(long[] jArr) {
        Intrinsics.j(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j7 : jArr) {
            arrayList.add(Long.valueOf(j7));
        }
        return arrayList;
    }

    public static final Collection I(Object[] objArr, Collection destination) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(destination, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static List I0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return new ArrayList(f.h(objArr));
    }

    public static Object J(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final List J0(short[] sArr) {
        Intrinsics.j(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s6 : sArr) {
            arrayList.add(Short.valueOf(s6));
        }
        return arrayList;
    }

    public static Object K(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static final List K0(boolean[] zArr) {
        Intrinsics.j(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z6 : zArr) {
            arrayList.add(Boolean.valueOf(z6));
        }
        return arrayList;
    }

    public static IntRange L(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return new IntRange(0, N(objArr));
    }

    public static Set L0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? (Set) r0(objArr, new LinkedHashSet(s.e(objArr.length))) : w.d(objArr[0]);
        }
        return x.e();
    }

    public static final int M(double[] dArr) {
        Intrinsics.j(dArr, "<this>");
        return dArr.length - 1;
    }

    public static Iterable M0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return new IndexingIterable(new a(objArr));
    }

    public static int N(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return objArr.length - 1;
    }

    public static List N0(Object[] objArr, Iterable other) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(other, "other");
        int length = objArr.length;
        ArrayList arrayList = new ArrayList(Math.min(g.v(other, 10), length));
        int i7 = 0;
        for (Object obj : other) {
            if (i7 >= length) {
                break;
            }
            arrayList.add(TuplesKt.a(objArr[i7], obj));
            i7++;
        }
        return arrayList;
    }

    public static Integer O(int[] iArr, int i7) {
        Intrinsics.j(iArr, "<this>");
        if (i7 < 0 || i7 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i7]);
    }

    public static List O0(Object[] objArr, Object[] other) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(other, "other");
        int iMin = Math.min(objArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i7 = 0; i7 < iMin; i7++) {
            arrayList.add(TuplesKt.a(objArr[i7], other[i7]));
        }
        return arrayList;
    }

    public static Object P(Object[] objArr, int i7) {
        Intrinsics.j(objArr, "<this>");
        if (i7 < 0 || i7 >= objArr.length) {
            return null;
        }
        return objArr[i7];
    }

    public static int Q(byte[] bArr, byte b7) {
        Intrinsics.j(bArr, "<this>");
        int length = bArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (b7 == bArr[i7]) {
                return i7;
            }
        }
        return -1;
    }

    public static final int R(char[] cArr, char c7) {
        Intrinsics.j(cArr, "<this>");
        int length = cArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (c7 == cArr[i7]) {
                return i7;
            }
        }
        return -1;
    }

    public static int S(int[] iArr, int i7) {
        Intrinsics.j(iArr, "<this>");
        int length = iArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (i7 == iArr[i8]) {
                return i8;
            }
        }
        return -1;
    }

    public static int T(long[] jArr, long j7) {
        Intrinsics.j(jArr, "<this>");
        int length = jArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (j7 == jArr[i7]) {
                return i7;
            }
        }
        return -1;
    }

    public static int U(Object[] objArr, Object obj) {
        Intrinsics.j(objArr, "<this>");
        int i7 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i7 < length) {
                if (objArr[i7] == null) {
                    return i7;
                }
                i7++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i7 < length2) {
            if (Intrinsics.e(obj, objArr[i7])) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static int V(short[] sArr, short s6) {
        Intrinsics.j(sArr, "<this>");
        int length = sArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (s6 == sArr[i7]) {
                return i7;
            }
        }
        return -1;
    }

    public static final int W(boolean[] zArr, boolean z6) {
        Intrinsics.j(zArr, "<this>");
        int length = zArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (z6 == zArr[i7]) {
                return i7;
            }
        }
        return -1;
    }

    public static final Appendable X(Object[] objArr, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i7, CharSequence truncated, Function1 function1) throws IOException {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(buffer, "buffer");
        Intrinsics.j(separator, "separator");
        Intrinsics.j(prefix, "prefix");
        Intrinsics.j(postfix, "postfix");
        Intrinsics.j(truncated, "truncated");
        buffer.append(prefix);
        int i8 = 0;
        for (Object obj : objArr) {
            i8++;
            if (i8 > 1) {
                buffer.append(separator);
            }
            if (i7 >= 0 && i8 > i7) {
                break;
            }
            kotlin.text.e.a(buffer, obj, function1);
        }
        if (i7 >= 0 && i8 > i7) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final String Z(Object[] objArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i7, CharSequence truncated, Function1 function1) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(separator, "separator");
        Intrinsics.j(prefix, "prefix");
        Intrinsics.j(postfix, "postfix");
        Intrinsics.j(truncated, "truncated");
        String string = ((StringBuilder) X(objArr, new StringBuilder(), separator, prefix, postfix, i7, truncated, function1)).toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String a0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i7, CharSequence charSequence4, Function1 function1, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            charSequence = SearchAddress.SEPARATOR;
        }
        CharSequence charSequence5 = (i8 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i8 & 4) == 0 ? charSequence3 : "";
        if ((i8 & 8) != 0) {
            i7 = -1;
        }
        int i9 = i7;
        if ((i8 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i8 & 32) != 0) {
            function1 = null;
        }
        return Z(objArr, charSequence, charSequence5, charSequence6, i9, charSequence7, function1);
    }

    public static double b0(double[] dArr) {
        Intrinsics.j(dArr, "<this>");
        if (dArr.length != 0) {
            return dArr[M(dArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object c0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[N(objArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static int d0(byte[] bArr, byte b7) {
        Intrinsics.j(bArr, "<this>");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i7 = length - 1;
                if (b7 == bArr[length]) {
                    return length;
                }
                if (i7 >= 0) {
                    length = i7;
                }
            }
        }
        return -1;
    }

    public static final int e0(char[] cArr, char c7) {
        Intrinsics.j(cArr, "<this>");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i7 = length - 1;
                if (c7 == cArr[length]) {
                    return length;
                }
                if (i7 >= 0) {
                    length = i7;
                }
            }
        }
        return -1;
    }

    public static int f0(int[] iArr, int i7) {
        Intrinsics.j(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i8 = length - 1;
                if (i7 == iArr[length]) {
                    return length;
                }
                if (i8 >= 0) {
                    length = i8;
                }
            }
        }
        return -1;
    }

    public static int g0(long[] jArr, long j7) {
        Intrinsics.j(jArr, "<this>");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i7 = length - 1;
                if (j7 == jArr[length]) {
                    return length;
                }
                if (i7 >= 0) {
                    length = i7;
                }
            }
        }
        return -1;
    }

    public static int h0(short[] sArr, short s6) {
        Intrinsics.j(sArr, "<this>");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i7 = length - 1;
                if (s6 == sArr[length]) {
                    return length;
                }
                if (i7 >= 0) {
                    length = i7;
                }
            }
        }
        return -1;
    }

    public static final int i0(boolean[] zArr, boolean z6) {
        Intrinsics.j(zArr, "<this>");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i7 = length - 1;
                if (z6 == zArr[length]) {
                    return length;
                }
                if (i7 >= 0) {
                    length = i7;
                }
            }
        }
        return -1;
    }

    public static List j0(Object[] objArr, Function1 transform) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(transform, "transform");
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(transform.invoke(obj));
        }
        return arrayList;
    }

    public static Object[] k0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException("null element found in " + objArr + '.');
            }
        }
        return objArr;
    }

    public static char l0(char[] cArr) {
        Intrinsics.j(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object m0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object n0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final Object[] o0(Object[] objArr, Comparator comparator) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(comparator, "comparator");
        if (objArr.length == 0) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.i(objArrCopyOf, "copyOf(...)");
        ArraysKt___ArraysJvmKt.v(objArrCopyOf, comparator);
        return objArrCopyOf;
    }

    public static List p0(Object[] objArr, Comparator comparator) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(comparator, "comparator");
        return ArraysKt___ArraysJvmKt.f(o0(objArr, comparator));
    }

    public static final List q0(Object[] objArr, int i7) {
        Intrinsics.j(objArr, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i7 + " is less than zero.").toString());
        }
        if (i7 == 0) {
            return f.k();
        }
        int length = objArr.length;
        if (i7 >= length) {
            return z0(objArr);
        }
        if (i7 == 1) {
            return e.e(objArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i7);
        for (int i8 = length - i7; i8 < length; i8++) {
            arrayList.add(objArr[i8]);
        }
        return arrayList;
    }

    public static final Collection r0(Object[] objArr, Collection destination) {
        Intrinsics.j(objArr, "<this>");
        Intrinsics.j(destination, "destination");
        for (Object obj : objArr) {
            destination.add(obj);
        }
        return destination;
    }

    public static HashSet s0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return (HashSet) r0(objArr, new HashSet(s.e(objArr.length)));
    }

    public static List t0(byte[] bArr) {
        Intrinsics.j(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? C0(bArr) : e.e(Byte.valueOf(bArr[0]));
        }
        return f.k();
    }

    public static List u0(char[] cArr) {
        Intrinsics.j(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? D0(cArr) : e.e(Character.valueOf(cArr[0]));
        }
        return f.k();
    }

    public static List v0(double[] dArr) {
        Intrinsics.j(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? E0(dArr) : e.e(Double.valueOf(dArr[0]));
        }
        return f.k();
    }

    public static List w0(float[] fArr) {
        Intrinsics.j(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? F0(fArr) : e.e(Float.valueOf(fArr[0]));
        }
        return f.k();
    }

    public static Iterable x(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return objArr.length == 0 ? f.k() : new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(objArr);
    }

    public static List x0(int[] iArr) {
        Intrinsics.j(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? G0(iArr) : e.e(Integer.valueOf(iArr[0]));
        }
        return f.k();
    }

    public static Sequence y(final Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return objArr.length == 0 ? SequencesKt__SequencesKt.e() : new Sequence<Object>() { // from class: kotlin.collections.ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            /* JADX INFO: renamed from: iterator */
            public Iterator getF52632a() {
                return ArrayIteratorKt.a(objArr);
            }
        };
    }

    public static List y0(long[] jArr) {
        Intrinsics.j(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? H0(jArr) : e.e(Long.valueOf(jArr[0]));
        }
        return f.k();
    }

    public static boolean z(byte[] bArr, byte b7) {
        Intrinsics.j(bArr, "<this>");
        return Q(bArr, b7) >= 0;
    }

    public static List z0(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? I0(objArr) : e.e(objArr[0]);
        }
        return f.k();
    }
}
