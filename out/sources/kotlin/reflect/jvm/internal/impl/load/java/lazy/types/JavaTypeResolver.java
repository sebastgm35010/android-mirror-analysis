package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.e;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJavaTypeResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaTypeResolver.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,321:1\n1#2:322\n19#3:323\n1557#4:324\n1628#4,3:325\n1557#4:328\n1628#4,3:329\n1557#4:332\n1628#4,3:333\n*S KotlinDebug\n*F\n+ 1 JavaTypeResolver.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeResolver\n*L\n144#1:323\n205#1:324\n205#1:325,3\n263#1:328\n263#1:329,3\n267#1:332\n267#1:333,3\n*E\n"})
public final class JavaTypeResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LazyJavaResolverContext f50521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeParameterResolver f50522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RawProjectionComputer f50523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TypeParameterUpperBoundEraser f50524d;

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeResolver(LazyJavaResolverContext c7, TypeParameterResolver typeParameterResolver) {
        Intrinsics.j(c7, "c");
        Intrinsics.j(typeParameterResolver, "typeParameterResolver");
        this.f50521a = c7;
        this.f50522b = typeParameterResolver;
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f50523c = rawProjectionComputer;
        this.f50524d = new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, 0 == true ? 1 : 0);
    }

    private final boolean b(JavaClassifierType javaClassifierType, ClassDescriptor classDescriptor) {
        Variance varianceH;
        if (!JavaTypesKt.a((JavaType) CollectionsKt___CollectionsKt.t0(javaClassifierType.p()))) {
            return false;
        }
        List parameters = JavaToKotlinClassMapper.f49663a.b(classDescriptor).k().getParameters();
        Intrinsics.i(parameters, "getParameters(...)");
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) CollectionsKt___CollectionsKt.t0(parameters);
        return (typeParameterDescriptor == null || (varianceH = typeParameterDescriptor.h()) == null || varianceH == Variance.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    private final List c(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor) {
        boolean z6 = true;
        if (!javaClassifierType.D()) {
            if (javaClassifierType.p().isEmpty()) {
                List parameters = typeConstructor.getParameters();
                Intrinsics.i(parameters, "getParameters(...)");
                if (!(!parameters.isEmpty())) {
                    z6 = false;
                }
            } else {
                z6 = false;
            }
        }
        List parameters2 = typeConstructor.getParameters();
        Intrinsics.i(parameters2, "getParameters(...)");
        if (z6) {
            return d(javaClassifierType, parameters2, typeConstructor, javaTypeAttributes);
        }
        if (parameters2.size() != javaClassifierType.p().size()) {
            List list = parameters2;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new TypeProjectionImpl(ErrorUtils.d(ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, ((TypeParameterDescriptor) it.next()).getName().f())));
            }
            return CollectionsKt___CollectionsKt.S0(arrayList);
        }
        Iterable<IndexedValue> iterableY0 = CollectionsKt___CollectionsKt.Y0(javaClassifierType.p());
        ArrayList arrayList2 = new ArrayList(g.v(iterableY0, 10));
        for (IndexedValue indexedValue : iterableY0) {
            int index = indexedValue.getIndex();
            JavaType javaType = (JavaType) indexedValue.getValue();
            parameters2.size();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) parameters2.get(index);
            JavaTypeAttributes javaTypeAttributesB = JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, null, 7, null);
            Intrinsics.g(typeParameterDescriptor);
            arrayList2.add(q(javaType, javaTypeAttributesB, typeParameterDescriptor));
        }
        return CollectionsKt___CollectionsKt.S0(arrayList2);
    }

    private final List d(JavaClassifierType javaClassifierType, List list, TypeConstructor typeConstructor, JavaTypeAttributes javaTypeAttributes) {
        List<TypeParameterDescriptor> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : list2) {
            arrayList.add(TypeUtilsKt.q(typeParameterDescriptor, null, javaTypeAttributes.c()) ? TypeUtils.t(typeParameterDescriptor, javaTypeAttributes) : this.f50523c.a(typeParameterDescriptor, javaTypeAttributes.j(javaClassifierType.D()), this.f50524d, new LazyWrappedType(this.f50521a.e(), new a(this, typeParameterDescriptor, javaTypeAttributes, typeConstructor, javaClassifierType))));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType e(JavaTypeResolver this$0, TypeParameterDescriptor parameter, JavaTypeAttributes attr, TypeConstructor constructor, JavaClassifierType javaType) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(parameter, "$parameter");
        Intrinsics.j(attr, "$attr");
        Intrinsics.j(constructor, "$constructor");
        Intrinsics.j(javaType, "$javaType");
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = this$0.f50524d;
        ClassifierDescriptor classifierDescriptorC = constructor.c();
        return typeParameterUpperBoundEraser.e(parameter, attr.k(classifierDescriptorC != null ? classifierDescriptorC.p() : null).j(javaType.D()));
    }

    private final SimpleType f(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, SimpleType simpleType) {
        TypeAttributes typeAttributesB;
        if (simpleType == null || (typeAttributesB = simpleType.G0()) == null) {
            typeAttributesB = TypeAttributesKt.b(new LazyJavaAnnotations(this.f50521a, javaClassifierType, false, 4, null));
        }
        TypeAttributes typeAttributes = typeAttributesB;
        TypeConstructor typeConstructorG = g(javaClassifierType, javaTypeAttributes);
        if (typeConstructorG == null) {
            return null;
        }
        boolean zJ = j(javaTypeAttributes);
        return (Intrinsics.e(simpleType != null ? simpleType.H0() : null, typeConstructorG) && !javaClassifierType.D() && zJ) ? simpleType.L0(true) : KotlinTypeFactory.k(typeAttributes, typeConstructorG, c(javaClassifierType, javaTypeAttributes, typeConstructorG), zJ, null, 16, null);
    }

    private final TypeConstructor g(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes) {
        TypeConstructor typeConstructorK;
        JavaClassifier javaClassifierI = javaClassifierType.i();
        if (javaClassifierI == null) {
            return h(javaClassifierType);
        }
        if (!(javaClassifierI instanceof JavaClass)) {
            if (javaClassifierI instanceof JavaTypeParameter) {
                TypeParameterDescriptor typeParameterDescriptorA = this.f50522b.a((JavaTypeParameter) javaClassifierI);
                if (typeParameterDescriptorA != null) {
                    return typeParameterDescriptorA.k();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + javaClassifierI);
        }
        JavaClass javaClass = (JavaClass) javaClassifierI;
        FqName fqNameD = javaClass.d();
        if (fqNameD != null) {
            ClassDescriptor classDescriptorK = k(javaClassifierType, javaTypeAttributes, fqNameD);
            if (classDescriptorK == null) {
                classDescriptorK = this.f50521a.a().n().a(javaClass);
            }
            return (classDescriptorK == null || (typeConstructorK = classDescriptorK.k()) == null) ? h(javaClassifierType) : typeConstructorK;
        }
        throw new AssertionError("Class type should have a FQ name: " + javaClassifierI);
    }

    private final TypeConstructor h(JavaClassifierType javaClassifierType) {
        TypeConstructor typeConstructorK = this.f50521a.a().b().f().r().d(ClassId.f51393d.c(new FqName(javaClassifierType.w())), e.e(0)).k();
        Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
        return typeConstructorK;
    }

    private final boolean i(Variance variance, TypeParameterDescriptor typeParameterDescriptor) {
        return (typeParameterDescriptor.h() == Variance.INVARIANT || variance == typeParameterDescriptor.h()) ? false : true;
    }

    private final boolean j(JavaTypeAttributes javaTypeAttributes) {
        return (javaTypeAttributes.g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.h() || javaTypeAttributes.b() == TypeUsage.SUPERTYPE) ? false : true;
    }

    private final ClassDescriptor k(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, FqName fqName) {
        if (javaTypeAttributes.h() && Intrinsics.e(fqName, JavaTypeResolverKt.f50525a)) {
            return this.f50521a.a().p().d();
        }
        JavaToKotlinClassMapper javaToKotlinClassMapper = JavaToKotlinClassMapper.f49663a;
        ClassDescriptor classDescriptorF = JavaToKotlinClassMapper.f(javaToKotlinClassMapper, fqName, this.f50521a.d().m(), null, 4, null);
        if (classDescriptorF == null) {
            return null;
        }
        return (javaToKotlinClassMapper.d(classDescriptorF) && (javaTypeAttributes.g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.b() == TypeUsage.SUPERTYPE || b(javaClassifierType, classDescriptorF))) ? javaToKotlinClassMapper.b(classDescriptorF) : classDescriptorF;
    }

    public static /* synthetic */ KotlinType m(JavaTypeResolver javaTypeResolver, JavaArrayType javaArrayType, JavaTypeAttributes javaTypeAttributes, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return javaTypeResolver.l(javaArrayType, javaTypeAttributes, z6);
    }

    private final KotlinType n(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes) {
        boolean z6 = (javaTypeAttributes.h() || javaTypeAttributes.b() == TypeUsage.SUPERTYPE) ? false : true;
        boolean zD = javaClassifierType.D();
        if (!zD && !z6) {
            SimpleType simpleTypeF = f(javaClassifierType, javaTypeAttributes, null);
            return simpleTypeF != null ? simpleTypeF : o(javaClassifierType);
        }
        SimpleType simpleTypeF2 = f(javaClassifierType, javaTypeAttributes.l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (simpleTypeF2 == null) {
            return o(javaClassifierType);
        }
        SimpleType simpleTypeF3 = f(javaClassifierType, javaTypeAttributes.l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), simpleTypeF2);
        if (simpleTypeF3 == null) {
            return o(javaClassifierType);
        }
        return zD ? new RawTypeImpl(simpleTypeF2, simpleTypeF3) : KotlinTypeFactory.e(simpleTypeF2, simpleTypeF3);
    }

    private static final ErrorType o(JavaClassifierType javaClassifierType) {
        return ErrorUtils.d(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, javaClassifierType.u());
    }

    private final TypeProjection q(JavaType javaType, JavaTypeAttributes javaTypeAttributes, TypeParameterDescriptor typeParameterDescriptor) {
        if (!(javaType instanceof JavaWildcardType)) {
            return new TypeProjectionImpl(Variance.INVARIANT, p(javaType, javaTypeAttributes));
        }
        JavaWildcardType javaWildcardType = (JavaWildcardType) javaType;
        JavaType javaTypeO = javaWildcardType.o();
        Variance variance = javaWildcardType.K() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
        if (javaTypeO == null || i(variance, typeParameterDescriptor)) {
            TypeProjection typeProjectionT = TypeUtils.t(typeParameterDescriptor, javaTypeAttributes);
            Intrinsics.i(typeProjectionT, "makeStarProjection(...)");
            return typeProjectionT;
        }
        AnnotationDescriptor annotationDescriptorA = UtilsKt.a(this.f50521a, javaWildcardType);
        KotlinType kotlinTypeP = p(javaTypeO, JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, null, 7, null));
        if (annotationDescriptorA != null) {
            kotlinTypeP = TypeUtilsKt.C(kotlinTypeP, Annotations.f49796c0.a(CollectionsKt___CollectionsKt.z0(kotlinTypeP.getAnnotations(), annotationDescriptorA)));
        }
        return TypeUtilsKt.k(kotlinTypeP, variance, typeParameterDescriptor);
    }

    public final KotlinType l(JavaArrayType arrayType, JavaTypeAttributes attr, boolean z6) {
        Intrinsics.j(arrayType, "arrayType");
        Intrinsics.j(attr, "attr");
        JavaType javaTypeJ = arrayType.j();
        JavaPrimitiveType javaPrimitiveType = javaTypeJ instanceof JavaPrimitiveType ? (JavaPrimitiveType) javaTypeJ : null;
        PrimitiveType type = javaPrimitiveType != null ? javaPrimitiveType.getType() : null;
        LazyJavaAnnotations lazyJavaAnnotations = new LazyJavaAnnotations(this.f50521a, arrayType, true);
        if (type != null) {
            SimpleType simpleTypeO = this.f50521a.d().m().O(type);
            Intrinsics.g(simpleTypeO);
            KotlinType kotlinTypeC = TypeUtilsKt.C(simpleTypeO, new CompositeAnnotations(simpleTypeO.getAnnotations(), lazyJavaAnnotations));
            Intrinsics.h(kotlinTypeC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            SimpleType simpleType = (SimpleType) kotlinTypeC;
            return attr.h() ? simpleType : KotlinTypeFactory.e(simpleType, simpleType.L0(true));
        }
        KotlinType kotlinTypeP = p(javaTypeJ, JavaTypeAttributesKt.b(TypeUsage.COMMON, attr.h(), false, null, 6, null));
        if (attr.h()) {
            SimpleType simpleTypeM = this.f50521a.d().m().m(z6 ? Variance.OUT_VARIANCE : Variance.INVARIANT, kotlinTypeP, lazyJavaAnnotations);
            Intrinsics.i(simpleTypeM, "getArrayType(...)");
            return simpleTypeM;
        }
        SimpleType simpleTypeM2 = this.f50521a.d().m().m(Variance.INVARIANT, kotlinTypeP, lazyJavaAnnotations);
        Intrinsics.i(simpleTypeM2, "getArrayType(...)");
        return KotlinTypeFactory.e(simpleTypeM2, this.f50521a.d().m().m(Variance.OUT_VARIANCE, kotlinTypeP, lazyJavaAnnotations).L0(true));
    }

    public final KotlinType p(JavaType javaType, JavaTypeAttributes attr) {
        KotlinType kotlinTypeP;
        Intrinsics.j(attr, "attr");
        if (javaType instanceof JavaPrimitiveType) {
            PrimitiveType type = ((JavaPrimitiveType) javaType).getType();
            SimpleType simpleTypeR = type != null ? this.f50521a.d().m().R(type) : this.f50521a.d().m().Z();
            Intrinsics.g(simpleTypeR);
            return simpleTypeR;
        }
        if (javaType instanceof JavaClassifierType) {
            return n((JavaClassifierType) javaType, attr);
        }
        if (javaType instanceof JavaArrayType) {
            return m(this, (JavaArrayType) javaType, attr, false, 4, null);
        }
        if (javaType instanceof JavaWildcardType) {
            JavaType javaTypeO = ((JavaWildcardType) javaType).o();
            if (javaTypeO != null && (kotlinTypeP = p(javaTypeO, attr)) != null) {
                return kotlinTypeP;
            }
            SimpleType simpleTypeY = this.f50521a.d().m().y();
            Intrinsics.i(simpleTypeY, "getDefaultBound(...)");
            return simpleTypeY;
        }
        if (javaType == null) {
            SimpleType simpleTypeY2 = this.f50521a.d().m().y();
            Intrinsics.i(simpleTypeY2, "getDefaultBound(...)");
            return simpleTypeY2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + javaType);
    }
}
