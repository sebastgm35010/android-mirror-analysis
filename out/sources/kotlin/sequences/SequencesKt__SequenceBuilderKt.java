package kotlin.sequences;

import java.util.Iterator;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SequencesKt__SequenceBuilderKt {
    public static Iterator a(Function2 block) {
        Intrinsics.j(block, "block");
        c cVar = new c();
        cVar.k(IntrinsicsKt__IntrinsicsJvmKt.a(block, cVar, cVar));
        return cVar;
    }

    public static Sequence b(final Function2 block) {
        Intrinsics.j(block, "block");
        return new Sequence<Object>() { // from class: kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            public Iterator iterator() {
                return SequencesKt__SequenceBuilderKt.a(block);
            }
        };
    }
}
