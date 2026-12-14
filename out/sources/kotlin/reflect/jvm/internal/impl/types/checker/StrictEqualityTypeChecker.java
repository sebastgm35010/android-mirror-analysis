package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractStrictEqualityTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes7.dex */
public final class StrictEqualityTypeChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StrictEqualityTypeChecker f52332a = new StrictEqualityTypeChecker();

    private StrictEqualityTypeChecker() {
    }

    public final boolean a(UnwrappedType a7, UnwrappedType b7) {
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        return AbstractStrictEqualityTypeChecker.f52178a.b(SimpleClassicTypeSystemContext.f52331a, a7, b7);
    }
}
