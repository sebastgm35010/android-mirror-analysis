package kotlin.reflect.jvm.internal;

import com.umeng.analytics.pro.bc;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010(¢\u0006\u0004\b)\u0010*J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001dR!\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010#R\u0016\u0010'\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006,²\u0006\u0012\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170\u001f8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/reflect/jvm/internal/KTypeImpl;", "Lkotlin/jvm/internal/KTypeBase;", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "type", "Lkotlin/reflect/KClassifier;", "n", "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/KClassifier;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "Ljava/lang/reflect/Type;", "f0", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "computeJavaType", "g0", bc.aI, "()Lkotlin/reflect/KClassifier;", "classifier", "", "Lkotlin/reflect/KTypeProjection;", "h0", "getArguments", "()Ljava/util/List;", "arguments", "g", "()Ljava/lang/reflect/Type;", "javaType", "Lkotlin/Function0;", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/jvm/functions/Function0;)V", "parameterizedTypeArguments", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nKTypeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1#2:137\n1567#3:138\n1598#3,4:139\n*S KotlinDebug\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl\n*L\n81#1:138\n81#1:139,4\n*E\n"})
public final class KTypeImpl implements KTypeBase {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49373i0 = {Reflection.j(new PropertyReference1Impl(Reflection.b(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), Reflection.j(new PropertyReference1Impl(Reflection.b(KTypeImpl.class), "arguments", "getArguments()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final KotlinType type;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal computeJavaType;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal classifier;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private final ReflectProperties.LazySoftVal arguments;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49378a;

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
            f49378a = iArr;
        }
    }

    public KTypeImpl(KotlinType type, Function0 function0) {
        Intrinsics.j(type, "type");
        this.type = type;
        ReflectProperties.LazySoftVal lazySoftValC = null;
        ReflectProperties.LazySoftVal lazySoftVal = function0 instanceof ReflectProperties.LazySoftVal ? (ReflectProperties.LazySoftVal) function0 : null;
        if (lazySoftVal != null) {
            lazySoftValC = lazySoftVal;
        } else if (function0 != null) {
            lazySoftValC = ReflectProperties.c(function0);
        }
        this.computeJavaType = lazySoftValC;
        this.classifier = ReflectProperties.c(new s1(this));
        this.arguments = ReflectProperties.c(new t1(this, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(KTypeImpl this$0, Function0 function0) {
        KTypeProjection kTypeProjectionD;
        Intrinsics.j(this$0, "this$0");
        List listF0 = this$0.type.F0();
        if (listF0.isEmpty()) {
            return kotlin.collections.f.k();
        }
        Lazy lazyA = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new u1(this$0));
        List list = listF0;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        int i7 = 0;
        for (Object obj : list) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (typeProjection.b()) {
                kTypeProjectionD = KTypeProjection.INSTANCE.c();
            } else {
                KotlinType type = typeProjection.getType();
                Intrinsics.i(type, "getType(...)");
                KTypeImpl kTypeImpl = new KTypeImpl(type, function0 == null ? null : new v1(this$0, i7, lazyA));
                int i9 = WhenMappings.f49378a[typeProjection.c().ordinal()];
                if (i9 == 1) {
                    kTypeProjectionD = KTypeProjection.INSTANCE.d(kTypeImpl);
                } else if (i9 == 2) {
                    kTypeProjectionD = KTypeProjection.INSTANCE.a(kTypeImpl);
                } else {
                    if (i9 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    kTypeProjectionD = KTypeProjection.INSTANCE.b(kTypeImpl);
                }
            }
            arrayList.add(kTypeProjectionD);
            i7 = i8;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h(KTypeImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        Type typeG = this$0.g();
        Intrinsics.g(typeG);
        return ReflectClassUtilKt.h(typeG);
    }

    private static final List j(Lazy lazy) {
        return (List) lazy.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type k(KTypeImpl kTypeImpl, int i7, Lazy lazy) {
        Type type;
        Type typeG = kTypeImpl.g();
        if (typeG instanceof Class) {
            Class cls = (Class) typeG;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            Intrinsics.g(componentType);
            return componentType;
        }
        if (typeG instanceof GenericArrayType) {
            if (i7 == 0) {
                Type genericComponentType = ((GenericArrayType) typeG).getGenericComponentType();
                Intrinsics.g(genericComponentType);
                return genericComponentType;
            }
            throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + kTypeImpl);
        }
        if (!(typeG instanceof ParameterizedType)) {
            throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + kTypeImpl);
        }
        Type type2 = (Type) j(lazy).get(i7);
        if (!(type2 instanceof WildcardType)) {
            return type2;
        }
        WildcardType wildcardType = (WildcardType) type2;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Intrinsics.i(lowerBounds, "getLowerBounds(...)");
        Type type3 = (Type) ArraysKt___ArraysKt.K(lowerBounds);
        if (type3 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            Intrinsics.i(upperBounds, "getUpperBounds(...)");
            type = (Type) ArraysKt___ArraysKt.J(upperBounds);
        } else {
            type = type3;
        }
        Intrinsics.g(type);
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClassifier m(KTypeImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.n(this$0.type);
    }

    private final KClassifier n(KotlinType type) {
        KotlinType type2;
        ClassifierDescriptor classifierDescriptorC = type.H0().c();
        if (!(classifierDescriptorC instanceof ClassDescriptor)) {
            if (classifierDescriptorC instanceof TypeParameterDescriptor) {
                return new KTypeParameterImpl(null, (TypeParameterDescriptor) classifierDescriptorC);
            }
            if (!(classifierDescriptorC instanceof TypeAliasDescriptor)) {
                return null;
            }
            throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class clsQ = UtilKt.q((ClassDescriptor) classifierDescriptorC);
        if (clsQ == null) {
            return null;
        }
        if (!clsQ.isArray()) {
            if (TypeUtils.l(type)) {
                return new KClassImpl(clsQ);
            }
            Class clsI = ReflectClassUtilKt.i(clsQ);
            if (clsI != null) {
                clsQ = clsI;
            }
            return new KClassImpl(clsQ);
        }
        TypeProjection typeProjection = (TypeProjection) CollectionsKt___CollectionsKt.G0(type.F0());
        if (typeProjection == null || (type2 = typeProjection.getType()) == null) {
            return new KClassImpl(clsQ);
        }
        KClassifier kClassifierN = n(type2);
        if (kClassifierN != null) {
            return new KClassImpl(UtilKt.f(JvmClassMappingKt.b(KTypesJvm.a(kClassifierN))));
        }
        throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
    }

    public boolean equals(Object other) {
        if (other instanceof KTypeImpl) {
            KTypeImpl kTypeImpl = (KTypeImpl) other;
            if (Intrinsics.e(this.type, kTypeImpl.type) && Intrinsics.e(i(), kTypeImpl.i()) && Intrinsics.e(getArguments(), kTypeImpl.getArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.jvm.internal.KTypeBase
    public Type g() {
        ReflectProperties.LazySoftVal lazySoftVal = this.computeJavaType;
        if (lazySoftVal != null) {
            return (Type) lazySoftVal.invoke();
        }
        return null;
    }

    @Override // kotlin.reflect.KType
    public List getArguments() {
        Object objB = this.arguments.b(this, f49373i0[1]);
        Intrinsics.i(objB, "getValue(...)");
        return (List) objB;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        KClassifier kClassifierI = i();
        return ((iHashCode + (kClassifierI != null ? kClassifierI.hashCode() : 0)) * 31) + getArguments().hashCode();
    }

    @Override // kotlin.reflect.KType
    public KClassifier i() {
        return (KClassifier) this.classifier.b(this, f49373i0[0]);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final KotlinType getType() {
        return this.type;
    }

    public String toString() {
        return ReflectionObjectRenderer.f49388a.l(this.type);
    }

    public /* synthetic */ KTypeImpl(KotlinType kotlinType, Function0 function0, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinType, (i7 & 2) != 0 ? null : function0);
    }
}
