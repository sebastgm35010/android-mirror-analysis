package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
public final class NewCapturedType extends SimpleType implements CapturedTypeMarker {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final CaptureStatus f52312f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final NewCapturedTypeConstructor f52313g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final UnwrappedType f52314h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final TypeAttributes f52315i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final boolean f52316j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final boolean f52317k0;

    public /* synthetic */ NewCapturedType(CaptureStatus captureStatus, NewCapturedTypeConstructor newCapturedTypeConstructor, UnwrappedType unwrappedType, TypeAttributes typeAttributes, boolean z6, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(captureStatus, newCapturedTypeConstructor, unwrappedType, (i7 & 8) != 0 ? TypeAttributes.f52255f0.j() : typeAttributes, (i7 & 16) != 0 ? false : z6, (i7 & 32) != 0 ? false : z7);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public List F0() {
        return kotlin.collections.f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public TypeAttributes G0() {
        return this.f52315i0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public boolean I0() {
        return this.f52316j0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: P0 */
    public SimpleType N0(TypeAttributes newAttributes) {
        Intrinsics.j(newAttributes, "newAttributes");
        return new NewCapturedType(this.f52312f0, H0(), this.f52314h0, newAttributes, I0(), this.f52317k0);
    }

    public final CaptureStatus Q0() {
        return this.f52312f0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public NewCapturedTypeConstructor H0() {
        return this.f52313g0;
    }

    public final UnwrappedType S0() {
        return this.f52314h0;
    }

    public final boolean T0() {
        return this.f52317k0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType L0(boolean z6) {
        return new NewCapturedType(this.f52312f0, H0(), this.f52314h0, G0(), z6, false, 32, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType R0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        CaptureStatus captureStatus = this.f52312f0;
        NewCapturedTypeConstructor newCapturedTypeConstructorA = H0().a(kotlinTypeRefiner);
        UnwrappedType unwrappedType = this.f52314h0;
        return new NewCapturedType(captureStatus, newCapturedTypeConstructorA, unwrappedType != null ? kotlinTypeRefiner.a(unwrappedType).K0() : null, G0(), I0(), false, 32, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public MemberScope o() {
        return ErrorUtils.a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public NewCapturedType(CaptureStatus captureStatus, NewCapturedTypeConstructor constructor, UnwrappedType unwrappedType, TypeAttributes attributes, boolean z6, boolean z7) {
        Intrinsics.j(captureStatus, "captureStatus");
        Intrinsics.j(constructor, "constructor");
        Intrinsics.j(attributes, "attributes");
        this.f52312f0 = captureStatus;
        this.f52313g0 = constructor;
        this.f52314h0 = unwrappedType;
        this.f52315i0 = attributes;
        this.f52316j0 = z6;
        this.f52317k0 = z7;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewCapturedType(CaptureStatus captureStatus, UnwrappedType unwrappedType, TypeProjection projection, TypeParameterDescriptor typeParameter) {
        this(captureStatus, new NewCapturedTypeConstructor(projection, null, null, typeParameter, 6, null), unwrappedType, null, false, false, 56, null);
        Intrinsics.j(captureStatus, "captureStatus");
        Intrinsics.j(projection, "projection");
        Intrinsics.j(typeParameter, "typeParameter");
    }
}
