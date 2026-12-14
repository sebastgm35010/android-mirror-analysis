package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.List;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class CapturedType extends SimpleType implements CapturedTypeMarker {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TypeProjection f51721f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final CapturedTypeConstructor f51722g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final boolean f51723h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final TypeAttributes f51724i0;

    public /* synthetic */ CapturedType(TypeProjection typeProjection, CapturedTypeConstructor capturedTypeConstructor, boolean z6, TypeAttributes typeAttributes, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, (i7 & 2) != 0 ? new CapturedTypeConstructorImpl(typeProjection) : capturedTypeConstructor, (i7 & 4) != 0 ? false : z6, (i7 & 8) != 0 ? TypeAttributes.f52255f0.j() : typeAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public List F0() {
        return f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public TypeAttributes G0() {
        return this.f51724i0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public boolean I0() {
        return this.f51723h0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: P0 */
    public SimpleType N0(TypeAttributes newAttributes) {
        Intrinsics.j(newAttributes, "newAttributes");
        return new CapturedType(this.f51721f0, H0(), I0(), newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor H0() {
        return this.f51722g0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public CapturedType L0(boolean z6) {
        return z6 == I0() ? this : new CapturedType(this.f51721f0, H0(), z6, G0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public CapturedType R0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionA = this.f51721f0.a(kotlinTypeRefiner);
        Intrinsics.i(typeProjectionA, "refine(...)");
        return new CapturedType(typeProjectionA, H0(), I0(), G0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public MemberScope o() {
        return ErrorUtils.a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Captured(");
        sb.append(this.f51721f0);
        sb.append(')');
        sb.append(I0() ? "?" : "");
        return sb.toString();
    }

    public CapturedType(TypeProjection typeProjection, CapturedTypeConstructor constructor, boolean z6, TypeAttributes attributes) {
        Intrinsics.j(typeProjection, "typeProjection");
        Intrinsics.j(constructor, "constructor");
        Intrinsics.j(attributes, "attributes");
        this.f51721f0 = typeProjection;
        this.f51722g0 = constructor;
        this.f51723h0 = z6;
        this.f51724i0 = attributes;
    }
}
