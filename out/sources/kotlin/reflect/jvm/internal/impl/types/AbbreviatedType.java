package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public final class AbbreviatedType extends DelegatingSimpleType {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final SimpleType f52175f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final SimpleType f52176g0;

    public AbbreviatedType(SimpleType delegate, SimpleType abbreviation) {
        Intrinsics.j(delegate, "delegate");
        Intrinsics.j(abbreviation, "abbreviation");
        this.f52175f0 = delegate;
        this.f52176g0 = abbreviation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: P0 */
    public SimpleType N0(TypeAttributes newAttributes) {
        Intrinsics.j(newAttributes, "newAttributes");
        return new AbbreviatedType(Q0().N0(newAttributes), this.f52176g0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    protected SimpleType Q0() {
        return this.f52175f0;
    }

    public final SimpleType T0() {
        return this.f52176g0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public AbbreviatedType L0(boolean z6) {
        return new AbbreviatedType(Q0().L0(z6), this.f52176g0.L0(z6));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AbbreviatedType R0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeA = kotlinTypeRefiner.a(Q0());
        Intrinsics.h(kotlinTypeA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType kotlinTypeA2 = kotlinTypeRefiner.a(this.f52176g0);
        Intrinsics.h(kotlinTypeA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new AbbreviatedType((SimpleType) kotlinTypeA, (SimpleType) kotlinTypeA2);
    }

    public final SimpleType W() {
        return Q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public AbbreviatedType S0(SimpleType delegate) {
        Intrinsics.j(delegate, "delegate");
        return new AbbreviatedType(delegate, this.f52176g0);
    }
}
