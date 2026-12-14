package kotlin.reflect.jvm.internal.impl.types;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
public class TypeSubstitutor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TypeSubstitutor f52289b = g(TypeSubstitution.f52287b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeSubstitution f52290a;

    static class a implements Function1 {
        a() {
        }

        private static /* synthetic */ void a(int i7) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(FqName fqName) {
            if (fqName == null) {
                a(0);
            }
            return Boolean.valueOf(!fqName.equals(StandardNames.FqNames.Q));
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52291a;

        static {
            int[] iArr = new int[d.values().length];
            f52291a = iArr;
            try {
                iArr[d.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52291a[d.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52291a[d.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static final class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    private enum d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    protected TypeSubstitutor(TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            a(7);
        }
        this.f52290a = typeSubstitution;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    private static /* synthetic */ void a(int i7) {
        String str;
        int i8;
        if (i7 != 1 && i7 != 2 && i7 != 8 && i7 != 34 && i7 != 37) {
            switch (i7) {
                default:
                    switch (i7) {
                        default:
                            switch (i7) {
                                default:
                                    switch (i7) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i7 != 1 && i7 != 2 && i7 != 8 && i7 != 34 && i7 != 37) {
            switch (i7) {
                case 11:
                case 12:
                case 13:
                    i8 = 2;
                    break;
                default:
                    switch (i7) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i8 = 2;
                            break;
                        default:
                            switch (i7) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i8 = 2;
                                    break;
                                default:
                                    switch (i7) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            i8 = 2;
                                            break;
                                        default:
                                            i8 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i8 = 2;
        }
        Object[] objArr = new Object[i8];
        switch (i7) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = DirectionsCriteria.SOURCE_FIRST;
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i7 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i7 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i7 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i7 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i7 != 37) {
            switch (i7) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i7) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i7) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i7) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i7) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 1 && i7 != 2 && i7 != 8 && i7 != 34 && i7 != 37) {
            switch (i7) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i7) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i7) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i7) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    private static void b(int i7, TypeProjection typeProjection, TypeSubstitution typeSubstitution) {
        if (i7 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + o(typeProjection) + "; substitution: " + o(typeSubstitution));
    }

    public static Variance c(Variance variance, TypeProjection typeProjection) {
        if (variance == null) {
            a(35);
        }
        if (typeProjection == null) {
            a(36);
        }
        if (!typeProjection.b()) {
            return d(variance, typeProjection.c());
        }
        Variance variance2 = Variance.OUT_VARIANCE;
        if (variance2 == null) {
            a(37);
        }
        return variance2;
    }

    public static Variance d(Variance variance, Variance variance2) {
        if (variance == null) {
            a(38);
        }
        if (variance2 == null) {
            a(39);
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 == null) {
                a(40);
            }
            return variance2;
        }
        if (variance2 == variance3) {
            if (variance == null) {
                a(41);
            }
            return variance;
        }
        if (variance == variance2) {
            if (variance2 == null) {
                a(42);
            }
            return variance2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    private static d e(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        if (variance == variance3 && variance2 == Variance.OUT_VARIANCE) {
            return d.OUT_IN_IN_POSITION;
        }
        return (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? d.IN_IN_OUT_POSITION : d.NO_CONFLICT;
    }

    public static TypeSubstitutor f(KotlinType kotlinType) {
        if (kotlinType == null) {
            a(6);
        }
        return g(TypeConstructorSubstitution.i(kotlinType.H0(), kotlinType.F0()));
    }

    public static TypeSubstitutor g(TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            a(0);
        }
        return new TypeSubstitutor(typeSubstitution);
    }

    public static TypeSubstitutor h(TypeSubstitution typeSubstitution, TypeSubstitution typeSubstitution2) {
        if (typeSubstitution == null) {
            a(3);
        }
        if (typeSubstitution2 == null) {
            a(4);
        }
        return g(DisjointKeysUnionTypeSubstitution.i(typeSubstitution, typeSubstitution2));
    }

    private static Annotations i(Annotations annotations) {
        if (annotations == null) {
            a(33);
        }
        return !annotations.j(StandardNames.FqNames.Q) ? annotations : new FilteredAnnotations(annotations, new a());
    }

    private static TypeProjection l(KotlinType kotlinType, TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, TypeProjection typeProjection2) {
        if (kotlinType == null) {
            a(26);
        }
        if (typeProjection == null) {
            a(27);
        }
        if (typeProjection2 == null) {
            a(28);
        }
        if (!kotlinType.getAnnotations().j(StandardNames.FqNames.Q)) {
            if (typeProjection == null) {
                a(29);
            }
            return typeProjection;
        }
        TypeConstructor typeConstructorH0 = typeProjection.getType().H0();
        if (!(typeConstructorH0 instanceof NewCapturedTypeConstructor)) {
            return typeProjection;
        }
        TypeProjection projection = ((NewCapturedTypeConstructor) typeConstructorH0).getProjection();
        Variance varianceC = projection.c();
        d dVarE = e(typeProjection2.c(), varianceC);
        d dVar = d.OUT_IN_IN_POSITION;
        if (dVarE == dVar) {
            return new TypeProjectionImpl(projection.getType());
        }
        return (typeParameterDescriptor != null && e(typeParameterDescriptor.h(), varianceC) == dVar) ? new TypeProjectionImpl(projection.getType()) : typeProjection;
    }

    private static String o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (ExceptionUtilsKt.a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    private TypeProjection r(TypeProjection typeProjection, int i7) {
        KotlinType type = typeProjection.getType();
        Variance varianceC = typeProjection.c();
        if (type.H0().c() instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        SimpleType simpleTypeB = SpecialTypesKt.b(type);
        KotlinType kotlinTypeP = simpleTypeB != null ? m().p(simpleTypeB, Variance.INVARIANT) : null;
        KotlinType kotlinTypeB = TypeSubstitutionKt.b(type, s(type.H0().getParameters(), type.F0(), i7), this.f52290a.d(type.getAnnotations()));
        if ((kotlinTypeB instanceof SimpleType) && (kotlinTypeP instanceof SimpleType)) {
            kotlinTypeB = SpecialTypesKt.j((SimpleType) kotlinTypeB, (SimpleType) kotlinTypeP);
        }
        return new TypeProjectionImpl(varianceC, kotlinTypeB);
    }

    private List s(List list, List list2, int i7) throws c {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z6 = false;
        for (int i8 = 0; i8 < list.size(); i8++) {
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) list.get(i8);
            TypeProjection typeProjection = (TypeProjection) list2.get(i8);
            TypeProjection typeProjectionU = u(typeProjection, typeParameterDescriptor, i7 + 1);
            int i9 = b.f52291a[e(typeParameterDescriptor.h(), typeProjectionU.c()).ordinal()];
            if (i9 == 1 || i9 == 2) {
                typeProjectionU = TypeUtils.s(typeParameterDescriptor);
            } else if (i9 == 3) {
                Variance varianceH = typeParameterDescriptor.h();
                Variance variance = Variance.INVARIANT;
                if (varianceH != variance && !typeProjectionU.b()) {
                    typeProjectionU = new TypeProjectionImpl(variance, typeProjectionU.getType());
                }
            }
            if (typeProjectionU != typeProjection) {
                z6 = true;
            }
            arrayList.add(typeProjectionU);
        }
        return !z6 ? list2 : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private TypeProjection u(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, int i7) throws c {
        if (typeProjection == null) {
            a(18);
        }
        b(i7, typeProjection, this.f52290a);
        if (typeProjection.b()) {
            return typeProjection;
        }
        KotlinType type = typeProjection.getType();
        if (type instanceof TypeWithEnhancement) {
            TypeWithEnhancement typeWithEnhancement = (TypeWithEnhancement) type;
            UnwrappedType origin = typeWithEnhancement.getOrigin();
            KotlinType kotlinTypeM0 = typeWithEnhancement.m0();
            TypeProjection typeProjectionU = u(new TypeProjectionImpl(typeProjection.c(), origin), typeParameterDescriptor, i7 + 1);
            return typeProjectionU.b() ? typeProjectionU : new TypeProjectionImpl(typeProjectionU.c(), TypeWithEnhancementKt.d(typeProjectionU.getType().K0(), p(kotlinTypeM0, typeProjection.c())));
        }
        if (!DynamicTypesKt.a(type) && !(type.K0() instanceof RawType)) {
            TypeProjection typeProjectionE = this.f52290a.e(type);
            TypeProjection typeProjectionL = typeProjectionE != null ? l(type, typeProjectionE, typeParameterDescriptor, typeProjection) : null;
            Variance varianceC = typeProjection.c();
            if (typeProjectionL == null && FlexibleTypesKt.b(type) && !TypeCapabilitiesKt.b(type)) {
                FlexibleType flexibleTypeA = FlexibleTypesKt.a(type);
                int i8 = i7 + 1;
                TypeProjection typeProjectionU2 = u(new TypeProjectionImpl(varianceC, flexibleTypeA.P0()), typeParameterDescriptor, i8);
                TypeProjection typeProjectionU3 = u(new TypeProjectionImpl(varianceC, flexibleTypeA.Q0()), typeParameterDescriptor, i8);
                return (typeProjectionU2.getType() == flexibleTypeA.P0() && typeProjectionU3.getType() == flexibleTypeA.Q0()) ? typeProjection : new TypeProjectionImpl(typeProjectionU2.c(), KotlinTypeFactory.e(TypeSubstitutionKt.a(typeProjectionU2.getType()), TypeSubstitutionKt.a(typeProjectionU3.getType())));
            }
            if (!KotlinBuiltIns.n0(type) && !KotlinTypeKt.a(type)) {
                if (typeProjectionL != null) {
                    d dVarE = e(varianceC, typeProjectionL.c());
                    if (!CapturedTypeConstructorKt.f(type)) {
                        int i9 = b.f52291a[dVarE.ordinal()];
                        if (i9 == 1) {
                            throw new c("Out-projection in in-position");
                        }
                        if (i9 == 2) {
                            return new TypeProjectionImpl(Variance.OUT_VARIANCE, type.H0().m().I());
                        }
                    }
                    CustomTypeParameter customTypeParameterA = TypeCapabilitiesKt.a(type);
                    if (typeProjectionL.b()) {
                        return typeProjectionL;
                    }
                    KotlinType kotlinTypeN0 = customTypeParameterA != null ? customTypeParameterA.n0(typeProjectionL.getType()) : TypeUtils.q(typeProjectionL.getType(), type.I0());
                    if (!type.getAnnotations().isEmpty()) {
                        kotlinTypeN0 = TypeUtilsKt.C(kotlinTypeN0, new CompositeAnnotations(kotlinTypeN0.getAnnotations(), i(this.f52290a.d(type.getAnnotations()))));
                    }
                    if (dVarE == d.NO_CONFLICT) {
                        varianceC = d(varianceC, typeProjectionL.c());
                    }
                    return new TypeProjectionImpl(varianceC, kotlinTypeN0);
                }
                typeProjection = r(typeProjection, i7);
                if (typeProjection == null) {
                    a(25);
                }
            }
        }
        return typeProjection;
    }

    public TypeSubstitution j() {
        TypeSubstitution typeSubstitution = this.f52290a;
        if (typeSubstitution == null) {
            a(8);
        }
        return typeSubstitution;
    }

    public boolean k() {
        return this.f52290a.f();
    }

    public TypeSubstitutor m() {
        TypeSubstitution typeSubstitution = this.f52290a;
        return ((typeSubstitution instanceof IndexedParametersSubstitution) && typeSubstitution.b()) ? new TypeSubstitutor(new IndexedParametersSubstitution(((IndexedParametersSubstitution) this.f52290a).j(), ((IndexedParametersSubstitution) this.f52290a).i(), false)) : this;
    }

    public KotlinType n(KotlinType kotlinType, Variance variance) {
        if (kotlinType == null) {
            a(9);
        }
        if (variance == null) {
            a(10);
        }
        if (k()) {
            if (kotlinType == null) {
                a(11);
            }
            return kotlinType;
        }
        try {
            KotlinType type = u(new TypeProjectionImpl(variance, kotlinType), null, 0).getType();
            if (type == null) {
                a(12);
            }
            return type;
        } catch (c e7) {
            ErrorType errorTypeD = ErrorUtils.d(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e7.getMessage());
            if (errorTypeD == null) {
                a(13);
            }
            return errorTypeD;
        }
    }

    public KotlinType p(KotlinType kotlinType, Variance variance) {
        if (kotlinType == null) {
            a(14);
        }
        if (variance == null) {
            a(15);
        }
        TypeProjection typeProjectionQ = q(new TypeProjectionImpl(variance, j().g(kotlinType, variance)));
        if (typeProjectionQ == null) {
            return null;
        }
        return typeProjectionQ.getType();
    }

    public TypeProjection q(TypeProjection typeProjection) {
        if (typeProjection == null) {
            a(16);
        }
        TypeProjection typeProjectionT = t(typeProjection);
        return (this.f52290a.a() || this.f52290a.b()) ? CapturedTypeApproximationKt.d(typeProjectionT, this.f52290a.b()) : typeProjectionT;
    }

    public TypeProjection t(TypeProjection typeProjection) {
        if (typeProjection == null) {
            a(17);
        }
        if (k()) {
            return typeProjection;
        }
        try {
            return u(typeProjection, null, 0);
        } catch (c unused) {
            return null;
        }
    }
}
