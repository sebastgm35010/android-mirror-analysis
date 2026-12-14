package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public final class ErrorType extends SimpleType {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TypeConstructor f52356f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final MemberScope f52357g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ErrorTypeKind f52358h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final List f52359i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final boolean f52360j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final String[] f52361k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final String f52362l0;

    public /* synthetic */ ErrorType(TypeConstructor typeConstructor, MemberScope memberScope, ErrorTypeKind errorTypeKind, List list, boolean z6, String[] strArr, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeConstructor, memberScope, errorTypeKind, (i7 & 8) != 0 ? f.k() : list, (i7 & 16) != 0 ? false : z6, strArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public List F0() {
        return this.f52359i0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public TypeAttributes G0() {
        return TypeAttributes.f52255f0.j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public TypeConstructor H0() {
        return this.f52356f0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public boolean I0() {
        return this.f52360j0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: O0 */
    public SimpleType L0(boolean z6) {
        TypeConstructor typeConstructorH0 = H0();
        MemberScope memberScopeO = o();
        ErrorTypeKind errorTypeKind = this.f52358h0;
        List listF0 = F0();
        String[] strArr = this.f52361k0;
        return new ErrorType(typeConstructorH0, memberScopeO, errorTypeKind, listF0, z6, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: P0 */
    public SimpleType N0(TypeAttributes newAttributes) {
        Intrinsics.j(newAttributes, "newAttributes");
        return this;
    }

    public final String Q0() {
        return this.f52362l0;
    }

    public final ErrorTypeKind R0() {
        return this.f52358h0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public ErrorType R0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public final ErrorType T0(List newArguments) {
        Intrinsics.j(newArguments, "newArguments");
        TypeConstructor typeConstructorH0 = H0();
        MemberScope memberScopeO = o();
        ErrorTypeKind errorTypeKind = this.f52358h0;
        boolean zI0 = I0();
        String[] strArr = this.f52361k0;
        return new ErrorType(typeConstructorH0, memberScopeO, errorTypeKind, newArguments, zI0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public MemberScope o() {
        return this.f52357g0;
    }

    public ErrorType(TypeConstructor constructor, MemberScope memberScope, ErrorTypeKind kind, List arguments, boolean z6, String... formatParams) {
        Intrinsics.j(constructor, "constructor");
        Intrinsics.j(memberScope, "memberScope");
        Intrinsics.j(kind, "kind");
        Intrinsics.j(arguments, "arguments");
        Intrinsics.j(formatParams, "formatParams");
        this.f52356f0 = constructor;
        this.f52357g0 = memberScope;
        this.f52358h0 = kind;
        this.f52359i0 = arguments;
        this.f52360j0 = z6;
        this.f52361k0 = formatParams;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
        String strG = kind.g();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strG, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.i(str, "format(...)");
        this.f52362l0 = str;
    }
}
