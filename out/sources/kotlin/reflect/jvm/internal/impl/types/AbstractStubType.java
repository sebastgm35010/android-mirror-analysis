package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractStubType extends SimpleType {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final Companion f52179i0 = new Companion(null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final NewTypeVariableConstructor f52180f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final boolean f52181g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final MemberScope f52182h0;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AbstractStubType(NewTypeVariableConstructor originalTypeVariable, boolean z6) {
        Intrinsics.j(originalTypeVariable, "originalTypeVariable");
        this.f52180f0 = originalTypeVariable;
        this.f52181g0 = z6;
        this.f52182h0 = ErrorUtils.b(ErrorScopeKind.STUB_TYPE_SCOPE, originalTypeVariable.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public List F0() {
        return kotlin.collections.f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public TypeAttributes G0() {
        return TypeAttributes.f52255f0.j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public boolean I0() {
        return this.f52181g0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: O0 */
    public SimpleType L0(boolean z6) {
        return z6 == I0() ? this : R0(z6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: P0 */
    public SimpleType N0(TypeAttributes newAttributes) {
        Intrinsics.j(newAttributes, "newAttributes");
        return this;
    }

    public final NewTypeVariableConstructor Q0() {
        return this.f52180f0;
    }

    public abstract AbstractStubType R0(boolean z6);

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public AbstractStubType R0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public MemberScope o() {
        return this.f52182h0;
    }
}
