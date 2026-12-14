package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\ntypeEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/JavaTypeEnhancement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,262:1\n1#2:263\n3436#3,7:264\n1734#3,3:271\n3436#3,7:274\n*S KotlinDebug\n*F\n+ 1 typeEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/JavaTypeEnhancement\n*L\n117#1:264,7\n143#1:271,3\n155#1:274,7\n*E\n"})
public final class JavaTypeEnhancement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JavaResolverSettings f50545a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KotlinType f50546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f50547b;

        public a(KotlinType kotlinType, int i7) {
            this.f50546a = kotlinType;
            this.f50547b = i7;
        }

        public final int a() {
            return this.f50547b;
        }

        public final KotlinType b() {
            return this.f50546a;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SimpleType f50548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f50549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f50550c;

        public b(SimpleType simpleType, int i7, boolean z6) {
            this.f50548a = simpleType;
            this.f50549b = i7;
            this.f50550c = z6;
        }

        public final boolean a() {
            return this.f50550c;
        }

        public final int b() {
            return this.f50549b;
        }

        public final SimpleType c() {
            return this.f50548a;
        }
    }

    public JavaTypeEnhancement(JavaResolverSettings javaResolverSettings) {
        Intrinsics.j(javaResolverSettings, "javaResolverSettings");
        this.f50545a = javaResolverSettings;
    }

    private final b b(SimpleType simpleType, Function1 function1, int i7, TypeComponentPosition typeComponentPosition, boolean z6, boolean z7) {
        TypeConstructor typeConstructorH0;
        boolean z8;
        a aVar;
        TypeProjection typeProjectionS;
        Function1 function2 = function1;
        boolean zA = TypeComponentPositionKt.a(typeComponentPosition);
        boolean z9 = (z7 && z6) ? false : true;
        KotlinType kotlinType = null;
        if (!zA && simpleType.F0().isEmpty()) {
            return new b(null, 1, false);
        }
        ClassifierDescriptor classifierDescriptorC = simpleType.H0().c();
        if (classifierDescriptorC == null) {
            return new b(null, 1, false);
        }
        JavaTypeQualifiers javaTypeQualifiers = (JavaTypeQualifiers) function2.invoke(Integer.valueOf(i7));
        ClassifierDescriptor classifierDescriptorF = TypeEnhancementKt.f(classifierDescriptorC, javaTypeQualifiers, typeComponentPosition);
        Boolean boolH = TypeEnhancementKt.h(javaTypeQualifiers, typeComponentPosition);
        if (classifierDescriptorF == null || (typeConstructorH0 = classifierDescriptorF.k()) == null) {
            typeConstructorH0 = simpleType.H0();
        }
        TypeConstructor typeConstructor = typeConstructorH0;
        int iA = i7 + 1;
        List listF0 = simpleType.F0();
        List parameters = typeConstructor.getParameters();
        Intrinsics.i(parameters, "getParameters(...)");
        List list = parameters;
        Iterator it = listF0.iterator();
        Iterator it2 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(kotlin.collections.g.v(listF0, 10), kotlin.collections.g.v(list, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it2.next();
            TypeProjection typeProjection = (TypeProjection) next;
            if (z9) {
                z8 = z9;
                if (!typeProjection.b()) {
                    aVar = d(typeProjection.getType().K0(), function2, iA, z7);
                } else if (((JavaTypeQualifiers) function2.invoke(Integer.valueOf(iA))).d() == NullabilityQualifier.FORCE_FLEXIBILITY) {
                    UnwrappedType unwrappedTypeK0 = typeProjection.getType().K0();
                    aVar = new a(KotlinTypeFactory.e(FlexibleTypesKt.c(unwrappedTypeK0).L0(false), FlexibleTypesKt.d(unwrappedTypeK0).L0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                z8 = z9;
                aVar = new a(kotlinType, 0);
            }
            iA += aVar.a();
            if (aVar.b() != null) {
                KotlinType kotlinTypeB = aVar.b();
                Variance varianceC = typeProjection.c();
                Intrinsics.i(varianceC, "getProjectionKind(...)");
                typeProjectionS = TypeUtilsKt.k(kotlinTypeB, varianceC, typeParameterDescriptor);
            } else if (classifierDescriptorF == null || typeProjection.b()) {
                typeProjectionS = classifierDescriptorF != null ? TypeUtils.s(typeParameterDescriptor) : null;
            } else {
                KotlinType type = typeProjection.getType();
                Intrinsics.i(type, "getType(...)");
                Variance varianceC2 = typeProjection.c();
                Intrinsics.i(varianceC2, "getProjectionKind(...)");
                typeProjectionS = TypeUtilsKt.k(type, varianceC2, typeParameterDescriptor);
            }
            arrayList.add(typeProjectionS);
            function2 = function1;
            z9 = z8;
            kotlinType = null;
        }
        int i8 = iA - i7;
        if (classifierDescriptorF == null && boolH == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((TypeProjection) it3.next()) == null);
            }
            return new b(null, i8, false);
        }
        Annotations[] annotationsArr = new Annotations[3];
        annotationsArr[0] = simpleType.getAnnotations();
        e eVar = TypeEnhancementKt.f50576b;
        if (classifierDescriptorF == null) {
            eVar = null;
        }
        annotationsArr[1] = eVar;
        annotationsArr[2] = boolH != null ? TypeEnhancementKt.g() : null;
        TypeAttributes typeAttributesB = TypeAttributesKt.b(TypeEnhancementKt.e(kotlin.collections.f.p(annotationsArr)));
        List listF1 = simpleType.F0();
        Iterator it4 = arrayList.iterator();
        Iterator it5 = listF1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(kotlin.collections.g.v(arrayList, 10), kotlin.collections.g.v(listF1, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            TypeProjection typeProjection2 = (TypeProjection) it5.next();
            TypeProjection typeProjection3 = (TypeProjection) next2;
            if (typeProjection3 != null) {
                typeProjection2 = typeProjection3;
            }
            arrayList2.add(typeProjection2);
        }
        SimpleType simpleTypeK = KotlinTypeFactory.k(typeAttributesB, typeConstructor, arrayList2, boolH != null ? boolH.booleanValue() : simpleType.I0(), null, 16, null);
        if (javaTypeQualifiers.b()) {
            simpleTypeK = e(simpleTypeK);
        }
        return new b(simpleTypeK, i8, boolH != null && javaTypeQualifiers.e());
    }

    static /* synthetic */ b c(JavaTypeEnhancement javaTypeEnhancement, SimpleType simpleType, Function1 function1, int i7, TypeComponentPosition typeComponentPosition, boolean z6, boolean z7, int i8, Object obj) {
        return javaTypeEnhancement.b(simpleType, function1, i7, typeComponentPosition, (i8 & 8) != 0 ? false : z6, (i8 & 16) != 0 ? false : z7);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    private final a d(UnwrappedType unwrappedType, Function1 function1, int i7, boolean z6) {
        KotlinType kotlinTypeC;
        KotlinType kotlinTypeD = null;
        if (KotlinTypeKt.a(unwrappedType)) {
            return new a(null, 1);
        }
        if (!(unwrappedType instanceof FlexibleType)) {
            if (!(unwrappedType instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            b bVarC = c(this, (SimpleType) unwrappedType, function1, i7, TypeComponentPosition.INFLEXIBLE, false, z6, 8, null);
            return new a(bVarC.a() ? TypeWithEnhancementKt.d(unwrappedType, bVarC.c()) : bVarC.c(), bVarC.b());
        }
        boolean z7 = unwrappedType instanceof RawType;
        FlexibleType flexibleType = (FlexibleType) unwrappedType;
        b bVarB = b(flexibleType.P0(), function1, i7, TypeComponentPosition.FLEXIBLE_LOWER, z7, z6);
        b bVarB2 = b(flexibleType.Q0(), function1, i7, TypeComponentPosition.FLEXIBLE_UPPER, z7, z6);
        bVarB.b();
        bVarB2.b();
        if (bVarB.c() != null || bVarB2.c() != null) {
            if (bVarB.a() || bVarB2.a()) {
                SimpleType simpleTypeC = bVarB2.c();
                if (simpleTypeC == null) {
                    kotlinTypeC = bVarB.c();
                    Intrinsics.g(kotlinTypeC);
                } else {
                    SimpleType simpleTypeC2 = bVarB.c();
                    if (simpleTypeC2 == null) {
                        simpleTypeC2 = simpleTypeC;
                    }
                    kotlinTypeC = KotlinTypeFactory.e(simpleTypeC2, simpleTypeC);
                    if (kotlinTypeC == null) {
                        kotlinTypeC = bVarB.c();
                        Intrinsics.g(kotlinTypeC);
                    }
                }
                kotlinTypeD = TypeWithEnhancementKt.d(unwrappedType, kotlinTypeC);
            } else if (z7) {
                SimpleType simpleTypeC3 = bVarB.c();
                if (simpleTypeC3 == null) {
                    simpleTypeC3 = flexibleType.P0();
                }
                SimpleType simpleTypeC4 = bVarB2.c();
                if (simpleTypeC4 == null) {
                    simpleTypeC4 = flexibleType.Q0();
                }
                kotlinTypeD = new RawTypeImpl(simpleTypeC3, simpleTypeC4);
            } else {
                SimpleType simpleTypeC5 = bVarB.c();
                if (simpleTypeC5 == null) {
                    simpleTypeC5 = flexibleType.P0();
                }
                SimpleType simpleTypeC6 = bVarB2.c();
                if (simpleTypeC6 == null) {
                    simpleTypeC6 = flexibleType.Q0();
                }
                kotlinTypeD = KotlinTypeFactory.e(simpleTypeC5, simpleTypeC6);
            }
        }
        return new a(kotlinTypeD, bVarB.b());
    }

    private final SimpleType e(SimpleType simpleType) {
        return this.f50545a.a() ? SpecialTypesKt.h(simpleType, true) : new NotNullTypeParameterImpl(simpleType);
    }

    public final KotlinType a(KotlinType kotlinType, Function1 qualifiers, boolean z6) {
        Intrinsics.j(kotlinType, "<this>");
        Intrinsics.j(qualifiers, "qualifiers");
        return d(kotlinType.K0(), qualifiers, 0, z6).b();
    }
}
