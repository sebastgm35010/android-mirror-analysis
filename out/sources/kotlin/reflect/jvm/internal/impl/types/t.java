package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class t extends DelegatingSimpleTypeImpl {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TypeAttributes f52401g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(SimpleType delegate, TypeAttributes attributes) {
        super(delegate);
        Intrinsics.j(delegate, "delegate");
        Intrinsics.j(attributes, "attributes");
        this.f52401g0 = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    public TypeAttributes G0() {
        return this.f52401g0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public t S0(SimpleType delegate) {
        Intrinsics.j(delegate, "delegate");
        return new t(delegate, G0());
    }
}
