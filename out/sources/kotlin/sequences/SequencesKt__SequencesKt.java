package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SequencesKt__SequencesKt extends kotlin.sequences.d {

    static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f52631b = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke(Sequence it) {
            Intrinsics.j(it, "it");
            return it.getF52632a();
        }
    }

    static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f52633b = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    }

    static final class c extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f52634b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function0 function0) {
            super(1);
            this.f52634b = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object it) {
            Intrinsics.j(it, "it");
            return this.f52634b.invoke();
        }
    }

    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f52635b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Object obj) {
            super(0);
            this.f52635b = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.f52635b;
        }
    }

    public static Sequence c(final Iterator it) {
        Intrinsics.j(it, "<this>");
        return d(new Sequence<Object>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            /* JADX INFO: renamed from: iterator, reason: from getter */
            public Iterator getF52632a() {
                return it;
            }
        });
    }

    public static final Sequence d(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        return sequence instanceof ConstrainedOnceSequence ? sequence : new ConstrainedOnceSequence(sequence);
    }

    public static Sequence e() {
        return kotlin.sequences.b.f52684a;
    }

    public static final Sequence f(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        return g(sequence, a.f52631b);
    }

    private static final Sequence g(Sequence sequence, Function1 function1) {
        return sequence instanceof TransformingSequence ? ((TransformingSequence) sequence).d(function1) : new FlatteningSequence(sequence, b.f52633b, function1);
    }

    public static Sequence h(Object obj, Function1 nextFunction) {
        Intrinsics.j(nextFunction, "nextFunction");
        return obj == null ? kotlin.sequences.b.f52684a : new GeneratorSequence(new d(obj), nextFunction);
    }

    public static Sequence i(Function0 nextFunction) {
        Intrinsics.j(nextFunction, "nextFunction");
        return d(new GeneratorSequence(nextFunction, new c(nextFunction)));
    }

    public static Sequence j(Object... elements) {
        Intrinsics.j(elements, "elements");
        return ArraysKt___ArraysKt.y(elements);
    }
}
