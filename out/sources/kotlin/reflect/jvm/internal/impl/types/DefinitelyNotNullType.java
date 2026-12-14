package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class DefinitelyNotNullType extends DelegatingSimpleType implements CustomTypeParameter, DefinitelyNotNullTypeMarker {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final Companion f52202h0 = new Companion(null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final SimpleType f52203f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final boolean f52204g0;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean a(UnwrappedType unwrappedType) {
            return (unwrappedType.H0() instanceof NewTypeVariableConstructor) || (unwrappedType.H0().c() instanceof TypeParameterDescriptor) || (unwrappedType instanceof NewCapturedType) || (unwrappedType instanceof StubTypeForBuilderInference);
        }

        public static /* synthetic */ DefinitelyNotNullType c(Companion companion, UnwrappedType unwrappedType, boolean z6, boolean z7, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                z6 = false;
            }
            if ((i7 & 4) != 0) {
                z7 = false;
            }
            return companion.b(unwrappedType, z6, z7);
        }

        private final boolean d(UnwrappedType unwrappedType, boolean z6) {
            if (!a(unwrappedType)) {
                return false;
            }
            if (unwrappedType instanceof StubTypeForBuilderInference) {
                return TypeUtils.l(unwrappedType);
            }
            ClassifierDescriptor classifierDescriptorC = unwrappedType.H0().c();
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = classifierDescriptorC instanceof TypeParameterDescriptorImpl ? (TypeParameterDescriptorImpl) classifierDescriptorC : null;
            if (typeParameterDescriptorImpl == null || typeParameterDescriptorImpl.O0()) {
                return (z6 && (unwrappedType.H0().c() instanceof TypeParameterDescriptor)) ? TypeUtils.l(unwrappedType) : !NullabilityChecker.f52329a.a(unwrappedType);
            }
            return true;
        }

        public final DefinitelyNotNullType b(UnwrappedType type, boolean z6, boolean z7) {
            Intrinsics.j(type, "type");
            if (type instanceof DefinitelyNotNullType) {
                return (DefinitelyNotNullType) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z7 && !d(type, z6)) {
                return null;
            }
            if (type instanceof FlexibleType) {
                FlexibleType flexibleType = (FlexibleType) type;
                Intrinsics.e(flexibleType.P0().H0(), flexibleType.Q0().H0());
            }
            return new DefinitelyNotNullType(FlexibleTypesKt.c(type).L0(false), z6, defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    public /* synthetic */ DefinitelyNotNullType(SimpleType simpleType, boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(simpleType, z6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    public boolean C0() {
        return (Q0().H0() instanceof NewTypeVariableConstructor) || (Q0().H0().c() instanceof TypeParameterDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    public boolean I0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: O0 */
    public SimpleType L0(boolean z6) {
        return z6 ? Q0().L0(z6) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: P0 */
    public SimpleType N0(TypeAttributes newAttributes) {
        Intrinsics.j(newAttributes, "newAttributes");
        return new DefinitelyNotNullType(Q0().N0(newAttributes), this.f52204g0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    protected SimpleType Q0() {
        return this.f52203f0;
    }

    public final SimpleType T0() {
        return this.f52203f0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public DefinitelyNotNullType S0(SimpleType delegate) {
        Intrinsics.j(delegate, "delegate");
        return new DefinitelyNotNullType(delegate, this.f52204g0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    public KotlinType n0(KotlinType replacement) {
        Intrinsics.j(replacement, "replacement");
        return SpecialTypesKt.e(replacement.K0(), this.f52204g0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    public String toString() {
        return Q0() + " & Any";
    }

    private DefinitelyNotNullType(SimpleType simpleType, boolean z6) {
        this.f52203f0 = simpleType;
        this.f52204g0 = z6;
    }
}
