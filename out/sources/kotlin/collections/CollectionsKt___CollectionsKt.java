package kotlin.collections;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CollectionsKt___CollectionsKt extends m {

    static final class a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f48831b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Iterable iterable) {
            super(0);
            this.f48831b = iterable;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke() {
            return this.f48831b.iterator();
        }
    }

    public static List A0(Collection collection, Iterable elements) {
        Intrinsics.j(collection, "<this>");
        Intrinsics.j(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            k.A(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List B0(Collection collection, Object obj) {
        Intrinsics.j(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List C0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return S0(iterable);
        }
        List listT0 = T0(iterable);
        m.U(listT0);
        return listT0;
    }

    public static Object D0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof List) {
            return E0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static Object E0(List list) {
        Intrinsics.j(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static Object F0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object G0(List list) {
        Intrinsics.j(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List H0(List list, IntRange indices) {
        Intrinsics.j(list, "<this>");
        Intrinsics.j(indices, "indices");
        return indices.isEmpty() ? f.k() : S0(list.subList(indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    public static List I0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listT0 = T0(iterable);
            j.y(listT0);
            return listT0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return S0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        ArraysKt___ArraysJvmKt.u((Comparable[]) array);
        return ArraysKt___ArraysJvmKt.f(array);
    }

    public static List J0(Iterable iterable, Comparator comparator) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listT0 = T0(iterable);
            j.z(listT0, comparator);
            return listT0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return S0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        ArraysKt___ArraysJvmKt.v(array, comparator);
        return ArraysKt___ArraysJvmKt.f(array);
    }

    public static Set K0(Iterable iterable, Iterable other) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(other, "other");
        Set setV0 = V0(iterable);
        k.G(setV0, other);
        return setV0;
    }

    public static double L0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        Iterator it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    public static List M0(Iterable iterable, int i7) {
        Intrinsics.j(iterable, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i7 + " is less than zero.").toString());
        }
        if (i7 == 0) {
            return f.k();
        }
        if (iterable instanceof Collection) {
            if (i7 >= ((Collection) iterable).size()) {
                return S0(iterable);
            }
            if (i7 == 1) {
                return e.e(f0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i7);
        Iterator it = iterable.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i8++;
            if (i8 == i7) {
                break;
            }
        }
        return f.r(arrayList);
    }

    public static List N0(List list, int i7) {
        Intrinsics.j(list, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i7 + " is less than zero.").toString());
        }
        if (i7 == 0) {
            return f.k();
        }
        int size = list.size();
        if (i7 >= size) {
            return S0(list);
        }
        if (i7 == 1) {
            return e.e(r0(list));
        }
        ArrayList arrayList = new ArrayList(i7);
        if (list instanceof RandomAccess) {
            for (int i8 = size - i7; i8 < size; i8++) {
                arrayList.add(list.get(i8));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i7);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static final Collection O0(Iterable iterable, Collection destination) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(destination, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static double[] P0(Collection collection) {
        Intrinsics.j(collection, "<this>");
        double[] dArr = new double[collection.size()];
        Iterator it = collection.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            dArr[i7] = ((Number) it.next()).doubleValue();
            i7++;
        }
        return dArr;
    }

    public static float[] Q0(Collection collection) {
        Intrinsics.j(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            fArr[i7] = ((Number) it.next()).floatValue();
            i7++;
        }
        return fArr;
    }

    public static int[] R0(Collection collection) {
        Intrinsics.j(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            iArr[i7] = ((Number) it.next()).intValue();
            i7++;
        }
        return iArr;
    }

    public static List S0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return f.r(T0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return f.k();
        }
        if (size != 1) {
            return U0(collection);
        }
        return e.e(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final List T0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        return iterable instanceof Collection ? U0((Collection) iterable) : (List) O0(iterable, new ArrayList());
    }

    public static List U0(Collection collection) {
        Intrinsics.j(collection, "<this>");
        return new ArrayList(collection);
    }

    public static boolean V(Iterable iterable, Function1 predicate) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!((Boolean) predicate.invoke(it.next())).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static Set V0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) O0(iterable, new LinkedHashSet());
    }

    public static Sequence W(final Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        return new Sequence<Object>() { // from class: kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            /* JADX INFO: renamed from: iterator */
            public Iterator getF52632a() {
                return iterable.iterator();
            }
        };
    }

    public static Set W0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return x.g((Set) O0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return x.e();
        }
        if (size != 1) {
            return (Set) O0(iterable, new LinkedHashSet(s.e(collection.size())));
        }
        return w.d(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static double X(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        Iterator it = iterable.iterator();
        double dDoubleValue = 0.0d;
        int i7 = 0;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
            i7++;
            if (i7 < 0) {
                f.t();
            }
        }
        if (i7 == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i7);
    }

    public static Set X0(Iterable iterable, Iterable other) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(other, "other");
        Set setV0 = V0(iterable);
        k.A(setV0, other);
        return setV0;
    }

    public static boolean Y(Iterable iterable, Object obj) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return k0(iterable, obj) >= 0;
    }

    public static Iterable Y0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        return new IndexingIterable(new a(iterable));
    }

    public static List Z(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        return S0(V0(iterable));
    }

    public static List Z0(Iterable iterable, Iterable other) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(other, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(g.v(iterable, 10), g.v(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(TuplesKt.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static List a0(Iterable iterable, int i7) {
        ArrayList arrayList;
        Intrinsics.j(iterable, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i7 + " is less than zero.").toString());
        }
        if (i7 == 0) {
            return S0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i7;
            if (size <= 0) {
                return f.k();
            }
            if (size == 1) {
                return e.e(q0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i7 < size2) {
                        arrayList.add(((List) iterable).get(i7));
                        i7++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i7);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i8 = 0;
        for (Object obj : iterable) {
            if (i8 >= i7) {
                arrayList.add(obj);
            } else {
                i8++;
            }
        }
        return f.r(arrayList);
    }

    public static List b0(List list, int i7) {
        Intrinsics.j(list, "<this>");
        if (i7 >= 0) {
            return M0(list, kotlin.ranges.d.f(list.size() - i7, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i7 + " is less than zero.").toString());
    }

    public static List c0(Iterable iterable, Function1 predicate) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static List d0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        return (List) e0(iterable, new ArrayList());
    }

    public static final Collection e0(Iterable iterable, Collection destination) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(destination, "destination");
        for (Object obj : iterable) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static Object f0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof List) {
            return g0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object g0(List list) {
        Intrinsics.j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object h0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object i0(List list) {
        Intrinsics.j(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object j0(List list, int i7) {
        Intrinsics.j(list, "<this>");
        if (i7 < 0 || i7 >= list.size()) {
            return null;
        }
        return list.get(i7);
    }

    public static final int k0(Iterable iterable, Object obj) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i7 = 0;
        for (Object obj2 : iterable) {
            if (i7 < 0) {
                f.u();
            }
            if (Intrinsics.e(obj, obj2)) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static Set l0(Iterable iterable, Iterable other) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(other, "other");
        Set setV0 = V0(iterable);
        k.K(setV0, other);
        return setV0;
    }

    public static final Appendable m0(Iterable iterable, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i7, CharSequence truncated, Function1 function1) throws IOException {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(buffer, "buffer");
        Intrinsics.j(separator, "separator");
        Intrinsics.j(prefix, "prefix");
        Intrinsics.j(postfix, "postfix");
        Intrinsics.j(truncated, "truncated");
        buffer.append(prefix);
        int i8 = 0;
        for (Object obj : iterable) {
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

    public static /* synthetic */ Appendable n0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i7, CharSequence charSequence4, Function1 function1, int i8, Object obj) {
        return m0(iterable, appendable, (charSequence & 2) != 0 ? SearchAddress.SEPARATOR : charSequence, (charSequence & 4) != 0 ? "" : charSequence2, (charSequence & 8) == 0 ? charSequence3 : "", (charSequence & 16) != 0 ? -1 : i7, (charSequence & 32) != 0 ? "..." : charSequence4, (charSequence & 64) != 0 ? null : function1);
    }

    public static final String o0(Iterable iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i7, CharSequence truncated, Function1 function1) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(separator, "separator");
        Intrinsics.j(prefix, "prefix");
        Intrinsics.j(postfix, "postfix");
        Intrinsics.j(truncated, "truncated");
        String string = ((StringBuilder) m0(iterable, new StringBuilder(), separator, prefix, postfix, i7, truncated, function1)).toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String p0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i7, CharSequence charSequence4, Function1 function1, int i8, Object obj) {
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
        return o0(iterable, charSequence, charSequence5, charSequence6, i9, charSequence7, function1);
    }

    public static Object q0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof List) {
            return r0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object r0(List list) {
        Intrinsics.j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(f.m(list));
    }

    public static Object s0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object t0(List list) {
        Intrinsics.j(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static List u0(Iterable iterable, Function1 transform) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(transform, "transform");
        ArrayList arrayList = new ArrayList(g.v(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    public static Comparable v0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable w0(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static List x0(Iterable iterable, Object obj) {
        Intrinsics.j(iterable, "<this>");
        ArrayList arrayList = new ArrayList(g.v(iterable, 10));
        boolean z6 = false;
        for (Object obj2 : iterable) {
            boolean z7 = true;
            if (!z6 && Intrinsics.e(obj2, obj)) {
                z6 = true;
                z7 = false;
            }
            if (z7) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static List y0(Iterable iterable, Iterable elements) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(elements, "elements");
        if (iterable instanceof Collection) {
            return A0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        k.A(arrayList, iterable);
        k.A(arrayList, elements);
        return arrayList;
    }

    public static List z0(Iterable iterable, Object obj) {
        Intrinsics.j(iterable, "<this>");
        if (iterable instanceof Collection) {
            return B0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        k.A(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }
}
