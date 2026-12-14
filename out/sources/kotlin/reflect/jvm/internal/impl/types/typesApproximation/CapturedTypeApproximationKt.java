package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nCapturedTypeApproximation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapturedTypeApproximation.kt\norg/jetbrains/kotlin/types/typesApproximation/CapturedTypeApproximationKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1755#2,3:179\n1557#2:183\n1628#2,3:184\n1#3:182\n*S KotlinDebug\n*F\n+ 1 CapturedTypeApproximation.kt\norg/jetbrains/kotlin/types/typesApproximation/CapturedTypeApproximationKt\n*L\n158#1:179,3\n167#1:183\n167#1:184,3\n*E\n"})
public final class CapturedTypeApproximationKt {

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52407a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f52407a = iArr;
        }
    }

    public static final ApproximationBounds b(KotlinType type) {
        Object objG;
        Intrinsics.j(type, "type");
        if (FlexibleTypesKt.b(type)) {
            ApproximationBounds approximationBoundsB = b(FlexibleTypesKt.c(type));
            ApproximationBounds approximationBoundsB2 = b(FlexibleTypesKt.d(type));
            return new ApproximationBounds(TypeWithEnhancementKt.b(KotlinTypeFactory.e(FlexibleTypesKt.c((KotlinType) approximationBoundsB.c()), FlexibleTypesKt.d((KotlinType) approximationBoundsB2.c())), type), TypeWithEnhancementKt.b(KotlinTypeFactory.e(FlexibleTypesKt.c((KotlinType) approximationBoundsB.d()), FlexibleTypesKt.d((KotlinType) approximationBoundsB2.d())), type));
        }
        TypeConstructor typeConstructorH0 = type.H0();
        if (CapturedTypeConstructorKt.f(type)) {
            Intrinsics.h(typeConstructorH0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            TypeProjection projection = ((CapturedTypeConstructor) typeConstructorH0).getProjection();
            KotlinType type2 = projection.getType();
            Intrinsics.i(type2, "getType(...)");
            KotlinType kotlinTypeC = c(type2, type);
            int i7 = WhenMappings.f52407a[projection.c().ordinal()];
            if (i7 == 2) {
                return new ApproximationBounds(kotlinTypeC, TypeUtilsKt.n(type).I());
            }
            if (i7 == 3) {
                SimpleType simpleTypeH = TypeUtilsKt.n(type).H();
                Intrinsics.i(simpleTypeH, "getNothingType(...)");
                return new ApproximationBounds(c(simpleTypeH, type), kotlinTypeC);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + projection);
        }
        if (type.F0().isEmpty() || type.F0().size() != typeConstructorH0.getParameters().size()) {
            return new ApproximationBounds(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listF0 = type.F0();
        List parameters = typeConstructorH0.getParameters();
        Intrinsics.i(parameters, "getParameters(...)");
        for (Pair pair : CollectionsKt___CollectionsKt.Z0(listF0, parameters)) {
            TypeProjection typeProjection = (TypeProjection) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) pair.getSecond();
            Intrinsics.g(typeParameterDescriptor);
            b bVarI = i(typeProjection, typeParameterDescriptor);
            if (typeProjection.b()) {
                arrayList.add(bVarI);
                arrayList2.add(bVarI);
            } else {
                ApproximationBounds approximationBoundsF = f(bVarI);
                b bVar = (b) approximationBoundsF.a();
                b bVar2 = (b) approximationBoundsF.b();
                arrayList.add(bVar);
                arrayList2.add(bVar2);
            }
        }
        boolean z6 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((b) it.next()).d()) {
                    z6 = true;
                    break;
                }
            }
        }
        if (z6) {
            objG = TypeUtilsKt.n(type).H();
            Intrinsics.i(objG, "getNothingType(...)");
        } else {
            objG = g(type, arrayList);
        }
        return new ApproximationBounds(objG, g(type, arrayList2));
    }

    private static final KotlinType c(KotlinType kotlinType, KotlinType kotlinType2) {
        KotlinType kotlinTypeQ = TypeUtils.q(kotlinType, kotlinType2.I0());
        Intrinsics.i(kotlinTypeQ, "makeNullableIfNeeded(...)");
        return kotlinTypeQ;
    }

    public static final TypeProjection d(TypeProjection typeProjection, boolean z6) {
        if (typeProjection == null) {
            return null;
        }
        if (typeProjection.b()) {
            return typeProjection;
        }
        KotlinType type = typeProjection.getType();
        Intrinsics.i(type, "getType(...)");
        if (!TypeUtils.c(type, a.f52408b)) {
            return typeProjection;
        }
        Variance varianceC = typeProjection.c();
        Intrinsics.i(varianceC, "getProjectionKind(...)");
        if (varianceC == Variance.OUT_VARIANCE) {
            return new TypeProjectionImpl(varianceC, (KotlinType) b(type).d());
        }
        return z6 ? new TypeProjectionImpl(varianceC, (KotlinType) b(type).c()) : h(typeProjection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e(UnwrappedType unwrappedType) {
        Intrinsics.g(unwrappedType);
        return Boolean.valueOf(CapturedTypeConstructorKt.f(unwrappedType));
    }

    private static final ApproximationBounds f(b bVar) {
        ApproximationBounds approximationBoundsB = b(bVar.a());
        KotlinType kotlinType = (KotlinType) approximationBoundsB.a();
        KotlinType kotlinType2 = (KotlinType) approximationBoundsB.b();
        ApproximationBounds approximationBoundsB2 = b(bVar.b());
        return new ApproximationBounds(new b(bVar.c(), kotlinType2, (KotlinType) approximationBoundsB2.a()), new b(bVar.c(), kotlinType, (KotlinType) approximationBoundsB2.b()));
    }

    private static final KotlinType g(KotlinType kotlinType, List list) {
        kotlinType.F0().size();
        list.size();
        List list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(j((b) it.next()));
        }
        return TypeSubstitutionKt.e(kotlinType, arrayList, null, null, 6, null);
    }

    private static final TypeProjection h(TypeProjection typeProjection) {
        TypeSubstitutor typeSubstitutorG = TypeSubstitutor.g(new TypeConstructorSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$substituteCapturedTypesWithProjections$typeSubstitutor$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution
            public TypeProjection k(TypeConstructor key) {
                Intrinsics.j(key, "key");
                CapturedTypeConstructor capturedTypeConstructor = key instanceof CapturedTypeConstructor ? (CapturedTypeConstructor) key : null;
                if (capturedTypeConstructor == null) {
                    return null;
                }
                return capturedTypeConstructor.getProjection().b() ? new TypeProjectionImpl(Variance.OUT_VARIANCE, capturedTypeConstructor.getProjection().getType()) : capturedTypeConstructor.getProjection();
            }
        });
        Intrinsics.i(typeSubstitutorG, "create(...)");
        return typeSubstitutorG.t(typeProjection);
    }

    private static final b i(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        int i7 = WhenMappings.f52407a[TypeSubstitutor.c(typeParameterDescriptor.h(), typeProjection).ordinal()];
        if (i7 == 1) {
            KotlinType type = typeProjection.getType();
            Intrinsics.i(type, "getType(...)");
            KotlinType type2 = typeProjection.getType();
            Intrinsics.i(type2, "getType(...)");
            return new b(typeParameterDescriptor, type, type2);
        }
        if (i7 == 2) {
            KotlinType type3 = typeProjection.getType();
            Intrinsics.i(type3, "getType(...)");
            SimpleType simpleTypeI = DescriptorUtilsKt.m(typeParameterDescriptor).I();
            Intrinsics.i(simpleTypeI, "getNullableAnyType(...)");
            return new b(typeParameterDescriptor, type3, simpleTypeI);
        }
        if (i7 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        SimpleType simpleTypeH = DescriptorUtilsKt.m(typeParameterDescriptor).H();
        Intrinsics.i(simpleTypeH, "getNothingType(...)");
        KotlinType type4 = typeProjection.getType();
        Intrinsics.i(type4, "getType(...)");
        return new b(typeParameterDescriptor, simpleTypeH, type4);
    }

    private static final TypeProjection j(b bVar) {
        bVar.d();
        if (!Intrinsics.e(bVar.a(), bVar.b())) {
            Variance varianceH = bVar.c().h();
            Variance variance = Variance.IN_VARIANCE;
            if (varianceH != variance) {
                if (!KotlinBuiltIns.n0(bVar.a()) || bVar.c().h() == variance) {
                    return KotlinBuiltIns.p0(bVar.b()) ? new TypeProjectionImpl(k(bVar, variance), bVar.a()) : new TypeProjectionImpl(k(bVar, Variance.OUT_VARIANCE), bVar.b());
                }
                return new TypeProjectionImpl(k(bVar, Variance.OUT_VARIANCE), bVar.b());
            }
        }
        return new TypeProjectionImpl(bVar.a());
    }

    private static final Variance k(b bVar, Variance variance) {
        return variance == bVar.c().h() ? Variance.INVARIANT : variance;
    }
}
