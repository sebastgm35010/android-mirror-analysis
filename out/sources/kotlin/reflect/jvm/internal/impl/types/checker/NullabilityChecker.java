package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractNullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes7.dex */
public final class NullabilityChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NullabilityChecker f52329a = new NullabilityChecker();

    private NullabilityChecker() {
    }

    public final boolean a(UnwrappedType type) {
        Intrinsics.j(type, "type");
        return AbstractNullabilityChecker.f52177a.a(SimpleClassicTypeSystemContext.f52331a.I0(false, true), FlexibleTypesKt.c(type), TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f52268a);
    }
}
