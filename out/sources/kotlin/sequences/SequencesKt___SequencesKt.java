package kotlin.sequences;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SequencesKt___SequencesKt extends e {

    static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f52636b = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj == null);
        }
    }

    /* synthetic */ class b extends FunctionReferenceImpl implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f52638b = new b();

        b() {
            super(1, Sequence.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke(Sequence p6) {
            Intrinsics.j(p6, "p0");
            return p6.getF52632a();
        }
    }

    public static Sequence A(Sequence sequence, Function2 transform) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(transform, "transform");
        return new TransformingIndexedSequence(sequence, transform);
    }

    public static Sequence B(Sequence sequence, Function1 transform) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(transform, "transform");
        return q(new TransformingSequence(sequence, transform));
    }

    public static Sequence C(Sequence sequence, Iterable elements) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(elements, "elements");
        return SequencesKt__SequencesKt.f(SequencesKt__SequencesKt.j(sequence, CollectionsKt___CollectionsKt.W(elements)));
    }

    public static Sequence D(Sequence sequence, Object obj) {
        Intrinsics.j(sequence, "<this>");
        return SequencesKt__SequencesKt.f(SequencesKt__SequencesKt.j(sequence, SequencesKt__SequencesKt.j(obj)));
    }

    public static Sequence E(Sequence sequence, Sequence elements) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(elements, "elements");
        return SequencesKt__SequencesKt.f(SequencesKt__SequencesKt.j(sequence, elements));
    }

    public static Sequence F(Sequence sequence, Function1 predicate) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(predicate, "predicate");
        return new TakeWhileSequence(sequence, predicate);
    }

    public static final Collection G(Sequence sequence, Collection destination) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(destination, "destination");
        Iterator it = sequence.getF52632a();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static List H(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        Iterator it = sequence.getF52632a();
        if (!it.hasNext()) {
            return kotlin.collections.f.k();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kotlin.collections.e.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static List I(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        return (List) G(sequence, new ArrayList());
    }

    public static Iterable k(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        return new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1(sequence);
    }

    public static boolean l(Sequence sequence, Object obj) {
        Intrinsics.j(sequence, "<this>");
        return u(sequence, obj) >= 0;
    }

    public static int m(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        Iterator it = sequence.getF52632a();
        int i7 = 0;
        while (it.hasNext()) {
            it.next();
            i7++;
            if (i7 < 0) {
                kotlin.collections.f.t();
            }
        }
        return i7;
    }

    public static Sequence n(Sequence sequence, int i7) {
        Intrinsics.j(sequence, "<this>");
        if (i7 >= 0) {
            if (i7 == 0) {
                return sequence;
            }
            return sequence instanceof DropTakeSequence ? ((DropTakeSequence) sequence).a(i7) : new DropSequence(sequence, i7);
        }
        throw new IllegalArgumentException(("Requested element count " + i7 + " is less than zero.").toString());
    }

    public static Sequence o(Sequence sequence, Function1 predicate) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(predicate, "predicate");
        return new FilteringSequence(sequence, true, predicate);
    }

    public static Sequence p(Sequence sequence, Function1 predicate) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(predicate, "predicate");
        return new FilteringSequence(sequence, false, predicate);
    }

    public static Sequence q(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        Sequence sequenceP = p(sequence, a.f52636b);
        Intrinsics.h(sequenceP, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return sequenceP;
    }

    public static Object r(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        Iterator it = sequence.getF52632a();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static Object s(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        Iterator it = sequence.getF52632a();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Sequence t(Sequence sequence, Function1 transform) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(transform, "transform");
        return new FlatteningSequence(sequence, transform, b.f52638b);
    }

    public static final int u(Sequence sequence, Object obj) {
        Intrinsics.j(sequence, "<this>");
        int i7 = 0;
        for (Object obj2 : sequence) {
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            if (Intrinsics.e(obj, obj2)) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static final Appendable v(Sequence sequence, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i7, CharSequence truncated, Function1 function1) throws IOException {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(buffer, "buffer");
        Intrinsics.j(separator, "separator");
        Intrinsics.j(prefix, "prefix");
        Intrinsics.j(postfix, "postfix");
        Intrinsics.j(truncated, "truncated");
        buffer.append(prefix);
        int i8 = 0;
        for (Object obj : sequence) {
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

    public static final String w(Sequence sequence, CharSequence separator, CharSequence prefix, CharSequence postfix, int i7, CharSequence truncated, Function1 function1) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(separator, "separator");
        Intrinsics.j(prefix, "prefix");
        Intrinsics.j(postfix, "postfix");
        Intrinsics.j(truncated, "truncated");
        String string = ((StringBuilder) v(sequence, new StringBuilder(), separator, prefix, postfix, i7, truncated, function1)).toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String x(Sequence sequence, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i7, CharSequence charSequence4, Function1 function1, int i8, Object obj) {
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
        return w(sequence, charSequence, charSequence5, charSequence6, i9, charSequence7, function1);
    }

    public static Object y(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        Iterator it = sequence.getF52632a();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Sequence z(Sequence sequence, Function1 transform) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(transform, "transform");
        return new TransformingSequence(sequence, transform);
    }
}
