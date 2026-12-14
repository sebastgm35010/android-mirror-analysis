package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: loaded from: classes7.dex */
public final class ClassicTypeCheckerStateKt {
    public static final TypeCheckerState a(boolean z6, boolean z7, ClassicTypeSystemContext typeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(typeSystemContext, "typeSystemContext");
        Intrinsics.j(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new TypeCheckerState(z6, z7, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    public static /* synthetic */ TypeCheckerState b(boolean z6, boolean z7, ClassicTypeSystemContext classicTypeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z7 = true;
        }
        if ((i7 & 4) != 0) {
            classicTypeSystemContext = SimpleClassicTypeSystemContext.f52331a;
        }
        if ((i7 & 8) != 0) {
            kotlinTypePreparator = KotlinTypePreparator.Default.f52309a;
        }
        if ((i7 & 16) != 0) {
            kotlinTypeRefiner = KotlinTypeRefiner.Default.f52310a;
        }
        return a(z6, z7, classicTypeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
