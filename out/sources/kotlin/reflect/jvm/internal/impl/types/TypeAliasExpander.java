package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nTypeAliasExpander.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasExpander.kt\norg/jetbrains/kotlin/types/TypeAliasExpander\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1#2:279\n1628#3,3:280\n1567#3:283\n1598#3,4:284\n1567#3:288\n1598#3,4:289\n1872#3,3:293\n*S KotlinDebug\n*F\n+ 1 TypeAliasExpander.kt\norg/jetbrains/kotlin/types/TypeAliasExpander\n*L\n148#1:280,3\n197#1:283\n197#1:284,4\n232#1:288\n232#1:289,4\n249#1:293,3\n*E\n"})
public final class TypeAliasExpander {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f52245c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final TypeAliasExpander f52246d = new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.f52254a, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeAliasExpansionReportStrategy f52247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f52248b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i7, TypeAliasDescriptor typeAliasDescriptor) {
            if (i7 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + typeAliasDescriptor.getName());
        }

        private Companion() {
        }
    }

    public TypeAliasExpander(TypeAliasExpansionReportStrategy reportStrategy, boolean z6) {
        Intrinsics.j(reportStrategy, "reportStrategy");
        this.f52247a = reportStrategy;
        this.f52248b = z6;
    }

    private final void a(Annotations annotations, Annotations annotations2) {
        HashSet hashSet = new HashSet();
        Iterator<AnnotationDescriptor> it = annotations.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().d());
        }
        for (AnnotationDescriptor annotationDescriptor : annotations2) {
            if (hashSet.contains(annotationDescriptor.d())) {
                this.f52247a.c(annotationDescriptor);
            }
        }
    }

    private final void b(KotlinType kotlinType, KotlinType kotlinType2) {
        TypeSubstitutor typeSubstitutorF = TypeSubstitutor.f(kotlinType2);
        Intrinsics.i(typeSubstitutorF, "create(...)");
        int i7 = 0;
        for (Object obj : kotlinType2.F0()) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (!typeProjection.b()) {
                KotlinType type = typeProjection.getType();
                Intrinsics.i(type, "getType(...)");
                if (!TypeUtilsKt.g(type)) {
                    TypeProjection typeProjection2 = (TypeProjection) kotlinType.F0().get(i7);
                    TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) kotlinType.H0().getParameters().get(i7);
                    if (this.f52248b) {
                        TypeAliasExpansionReportStrategy typeAliasExpansionReportStrategy = this.f52247a;
                        KotlinType type2 = typeProjection2.getType();
                        Intrinsics.i(type2, "getType(...)");
                        KotlinType type3 = typeProjection.getType();
                        Intrinsics.i(type3, "getType(...)");
                        Intrinsics.g(typeParameterDescriptor);
                        typeAliasExpansionReportStrategy.a(typeSubstitutorF, type2, type3, typeParameterDescriptor);
                    }
                }
            }
            i7 = i8;
        }
    }

    private final DynamicType c(DynamicType dynamicType, TypeAttributes typeAttributes) {
        return dynamicType.N0(h(dynamicType, typeAttributes));
    }

    private final SimpleType d(SimpleType simpleType, TypeAttributes typeAttributes) {
        return KotlinTypeKt.a(simpleType) ? simpleType : TypeSubstitutionKt.f(simpleType, null, h(simpleType, typeAttributes), 1, null);
    }

    private final SimpleType e(SimpleType simpleType, KotlinType kotlinType) {
        SimpleType simpleTypeR = TypeUtils.r(simpleType, kotlinType.I0());
        Intrinsics.i(simpleTypeR, "makeNullableIfNeeded(...)");
        return simpleTypeR;
    }

    private final SimpleType f(SimpleType simpleType, KotlinType kotlinType) {
        return d(e(simpleType, kotlinType), kotlinType.G0());
    }

    private final SimpleType g(TypeAliasExpansion typeAliasExpansion, TypeAttributes typeAttributes, boolean z6) {
        TypeConstructor typeConstructorK = typeAliasExpansion.b().k();
        Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
        return KotlinTypeFactory.m(typeAttributes, typeConstructorK, typeAliasExpansion.a(), z6, MemberScope.Empty.f51825b);
    }

    private final TypeAttributes h(KotlinType kotlinType, TypeAttributes typeAttributes) {
        return KotlinTypeKt.a(kotlinType) ? kotlinType.G0() : typeAttributes.o(kotlinType.G0());
    }

    private final TypeProjection j(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, int i7) {
        UnwrappedType unwrappedTypeK0 = typeProjection.getType().K0();
        if (DynamicTypesKt.a(unwrappedTypeK0)) {
            return typeProjection;
        }
        SimpleType simpleTypeA = TypeSubstitutionKt.a(unwrappedTypeK0);
        if (KotlinTypeKt.a(simpleTypeA) || !TypeUtilsKt.E(simpleTypeA)) {
            return typeProjection;
        }
        TypeConstructor typeConstructorH0 = simpleTypeA.H0();
        ClassifierDescriptor classifierDescriptorC = typeConstructorH0.c();
        typeConstructorH0.getParameters().size();
        simpleTypeA.F0().size();
        if (classifierDescriptorC instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        if (!(classifierDescriptorC instanceof TypeAliasDescriptor)) {
            SimpleType simpleTypeM = m(simpleTypeA, typeAliasExpansion, i7);
            b(simpleTypeA, simpleTypeM);
            return new TypeProjectionImpl(typeProjection.c(), simpleTypeM);
        }
        TypeAliasDescriptor typeAliasDescriptor = (TypeAliasDescriptor) classifierDescriptorC;
        if (typeAliasExpansion.d(typeAliasDescriptor)) {
            this.f52247a.b(typeAliasDescriptor);
            return new TypeProjectionImpl(Variance.INVARIANT, ErrorUtils.d(ErrorTypeKind.RECURSIVE_TYPE_ALIAS, typeAliasDescriptor.getName().toString()));
        }
        List listF0 = simpleTypeA.F0();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listF0, 10));
        int i8 = 0;
        for (Object obj : listF0) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.f.u();
            }
            arrayList.add(l((TypeProjection) obj, typeAliasExpansion, (TypeParameterDescriptor) typeConstructorH0.getParameters().get(i8), i7 + 1));
            i8 = i9;
        }
        SimpleType simpleTypeK = k(TypeAliasExpansion.f52249e.a(typeAliasExpansion, typeAliasDescriptor, arrayList), simpleTypeA.G0(), simpleTypeA.I0(), i7 + 1, false);
        SimpleType simpleTypeM2 = m(simpleTypeA, typeAliasExpansion, i7);
        if (!DynamicTypesKt.a(simpleTypeK)) {
            simpleTypeK = SpecialTypesKt.j(simpleTypeK, simpleTypeM2);
        }
        return new TypeProjectionImpl(typeProjection.c(), simpleTypeK);
    }

    private final SimpleType k(TypeAliasExpansion typeAliasExpansion, TypeAttributes typeAttributes, boolean z6, int i7, boolean z7) {
        TypeProjection typeProjectionL = l(new TypeProjectionImpl(Variance.INVARIANT, typeAliasExpansion.b().w0()), typeAliasExpansion, null, i7);
        KotlinType type = typeProjectionL.getType();
        Intrinsics.i(type, "getType(...)");
        SimpleType simpleTypeA = TypeSubstitutionKt.a(type);
        if (KotlinTypeKt.a(simpleTypeA)) {
            return simpleTypeA;
        }
        typeProjectionL.c();
        a(simpleTypeA.getAnnotations(), AnnotationsTypeAttributeKt.a(typeAttributes));
        SimpleType simpleTypeR = TypeUtils.r(d(simpleTypeA, typeAttributes), z6);
        Intrinsics.i(simpleTypeR, "let(...)");
        return z7 ? SpecialTypesKt.j(simpleTypeR, g(typeAliasExpansion, typeAttributes, z6)) : simpleTypeR;
    }

    private final TypeProjection l(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, TypeParameterDescriptor typeParameterDescriptor, int i7) {
        Variance varianceH;
        Variance variance;
        Variance variance2;
        f52245c.b(i7, typeAliasExpansion.b());
        if (typeProjection.b()) {
            Intrinsics.g(typeParameterDescriptor);
            TypeProjection typeProjectionS = TypeUtils.s(typeParameterDescriptor);
            Intrinsics.i(typeProjectionS, "makeStarProjection(...)");
            return typeProjectionS;
        }
        KotlinType type = typeProjection.getType();
        Intrinsics.i(type, "getType(...)");
        TypeProjection typeProjectionC = typeAliasExpansion.c(type.H0());
        if (typeProjectionC == null) {
            return j(typeProjection, typeAliasExpansion, i7);
        }
        if (typeProjectionC.b()) {
            Intrinsics.g(typeParameterDescriptor);
            TypeProjection typeProjectionS2 = TypeUtils.s(typeParameterDescriptor);
            Intrinsics.i(typeProjectionS2, "makeStarProjection(...)");
            return typeProjectionS2;
        }
        UnwrappedType unwrappedTypeK0 = typeProjectionC.getType().K0();
        Variance varianceC = typeProjectionC.c();
        Intrinsics.i(varianceC, "getProjectionKind(...)");
        Variance varianceC2 = typeProjection.c();
        Intrinsics.i(varianceC2, "getProjectionKind(...)");
        if (varianceC2 != varianceC && varianceC2 != (variance2 = Variance.INVARIANT)) {
            if (varianceC == variance2) {
                varianceC = varianceC2;
            } else {
                this.f52247a.d(typeAliasExpansion.b(), typeParameterDescriptor, unwrappedTypeK0);
            }
        }
        if (typeParameterDescriptor == null || (varianceH = typeParameterDescriptor.h()) == null) {
            varianceH = Variance.INVARIANT;
        }
        if (varianceH != varianceC && varianceH != (variance = Variance.INVARIANT)) {
            if (varianceC == variance) {
                varianceC = variance;
            } else {
                this.f52247a.d(typeAliasExpansion.b(), typeParameterDescriptor, unwrappedTypeK0);
            }
        }
        a(type.getAnnotations(), unwrappedTypeK0.getAnnotations());
        return new TypeProjectionImpl(varianceC, unwrappedTypeK0 instanceof DynamicType ? c((DynamicType) unwrappedTypeK0, type.G0()) : f(TypeSubstitutionKt.a(unwrappedTypeK0), type));
    }

    private final SimpleType m(SimpleType simpleType, TypeAliasExpansion typeAliasExpansion, int i7) {
        TypeConstructor typeConstructorH0 = simpleType.H0();
        List listF0 = simpleType.F0();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listF0, 10));
        int i8 = 0;
        for (Object obj : listF0) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.f.u();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            TypeProjection typeProjectionL = l(typeProjection, typeAliasExpansion, (TypeParameterDescriptor) typeConstructorH0.getParameters().get(i8), i7 + 1);
            if (!typeProjectionL.b()) {
                typeProjectionL = new TypeProjectionImpl(typeProjectionL.c(), TypeUtils.q(typeProjectionL.getType(), typeProjection.getType().I0()));
            }
            arrayList.add(typeProjectionL);
            i8 = i9;
        }
        return TypeSubstitutionKt.f(simpleType, arrayList, null, 2, null);
    }

    public final SimpleType i(TypeAliasExpansion typeAliasExpansion, TypeAttributes attributes) {
        Intrinsics.j(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics.j(attributes, "attributes");
        return k(typeAliasExpansion, attributes, false, 0, true);
    }
}
