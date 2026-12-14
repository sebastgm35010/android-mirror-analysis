package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes7.dex */
public final class NewKotlinTypeCheckerImpl implements NewKotlinTypeChecker {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KotlinTypeRefiner f52326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final KotlinTypePreparator f52327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final OverridingUtil f52328e;

    public NewKotlinTypeCheckerImpl(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.j(kotlinTypePreparator, "kotlinTypePreparator");
        this.f52326c = kotlinTypeRefiner;
        this.f52327d = kotlinTypePreparator;
        OverridingUtil overridingUtilM = OverridingUtil.m(c());
        Intrinsics.i(overridingUtilM, "createWithTypeRefiner(...)");
        this.f52328e = overridingUtilM;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker
    public boolean a(KotlinType a7, KotlinType b7) {
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        return e(ClassicTypeCheckerStateKt.b(false, false, null, f(), c(), 6, null), a7.K0(), b7.K0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker
    public OverridingUtil b() {
        return this.f52328e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker
    public KotlinTypeRefiner c() {
        return this.f52326c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker
    public boolean d(KotlinType subtype, KotlinType supertype) {
        Intrinsics.j(subtype, "subtype");
        Intrinsics.j(supertype, "supertype");
        return g(ClassicTypeCheckerStateKt.b(true, false, null, f(), c(), 6, null), subtype.K0(), supertype.K0());
    }

    public final boolean e(TypeCheckerState typeCheckerState, UnwrappedType a7, UnwrappedType b7) {
        Intrinsics.j(typeCheckerState, "<this>");
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        return AbstractTypeChecker.f52183a.m(typeCheckerState, a7, b7);
    }

    public KotlinTypePreparator f() {
        return this.f52327d;
    }

    public final boolean g(TypeCheckerState typeCheckerState, UnwrappedType subType, UnwrappedType superType) {
        Intrinsics.j(typeCheckerState, "<this>");
        Intrinsics.j(subType, "subType");
        Intrinsics.j(superType, "superType");
        return AbstractTypeChecker.v(AbstractTypeChecker.f52183a, typeCheckerState, subType, superType, false, 8, null);
    }

    public /* synthetic */ NewKotlinTypeCheckerImpl(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinTypeRefiner, (i7 & 2) != 0 ? KotlinTypePreparator.Default.f52309a : kotlinTypePreparator);
    }
}
