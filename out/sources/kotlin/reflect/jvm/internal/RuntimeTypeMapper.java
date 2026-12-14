package kotlin.reflect.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import com.umeng.analytics.pro.bc;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.CloneableClassScope;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaField;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u001e\u0010!\u001a\u0004\u0018\u00010\u001e*\u0006\u0012\u0002\b\u00030\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "descriptor", "", "b", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "d", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "", "e", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/String;", "possiblySubstitutedFunction", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "g", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "possiblyOverriddenProperty", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "f", "(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "Ljava/lang/Class;", "klass", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", bc.aL, "(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "JAVA_LANG_VOID", "Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "primitiveType", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/RuntimeTypeMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
public final class RuntimeTypeMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RuntimeTypeMapper f49391a = new RuntimeTypeMapper();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final ClassId JAVA_LANG_VOID = ClassId.f51393d.c(new FqName("java.lang.Void"));

    private RuntimeTypeMapper() {
    }

    private final PrimitiveType a(Class cls) {
        if (cls.isPrimitive()) {
            return JvmPrimitiveType.b(cls.getSimpleName()).k();
        }
        return null;
    }

    private final boolean b(FunctionDescriptor descriptor) {
        if (DescriptorFactory.p(descriptor) || DescriptorFactory.q(descriptor)) {
            return true;
        }
        return Intrinsics.e(descriptor.getName(), CloneableClassScope.f49639e.a()) && descriptor.g().isEmpty();
    }

    private final JvmFunctionSignature.KotlinFunction d(FunctionDescriptor descriptor) {
        return new JvmFunctionSignature.KotlinFunction(new JvmMemberSignature.Method(e(descriptor), MethodSignatureMappingKt.c(descriptor, false, false, 1, null)));
    }

    private final String e(CallableMemberDescriptor descriptor) {
        String strE = SpecialBuiltinMembers.e(descriptor);
        if (strE != null) {
            return strE;
        }
        if (descriptor instanceof PropertyGetterDescriptor) {
            String strF = DescriptorUtilsKt.w(descriptor).getName().f();
            Intrinsics.i(strF, "asString(...)");
            return JvmAbi.b(strF);
        }
        if (descriptor instanceof PropertySetterDescriptor) {
            String strF2 = DescriptorUtilsKt.w(descriptor).getName().f();
            Intrinsics.i(strF2, "asString(...)");
            return JvmAbi.e(strF2);
        }
        String strF3 = descriptor.getName().f();
        Intrinsics.i(strF3, "asString(...)");
        return strF3;
    }

    public final ClassId c(Class klass) {
        ClassId classIdM;
        Intrinsics.j(klass, "klass");
        if (!klass.isArray()) {
            if (Intrinsics.e(klass, Void.TYPE)) {
                return JAVA_LANG_VOID;
            }
            PrimitiveType primitiveTypeA = a(klass);
            if (primitiveTypeA != null) {
                return new ClassId(StandardNames.A, primitiveTypeA.o());
            }
            ClassId classIdE = ReflectClassUtilKt.e(klass);
            return (classIdE.i() || (classIdM = JavaToKotlinClassMap.f49643a.m(classIdE.a())) == null) ? classIdE : classIdM;
        }
        Class<?> componentType = klass.getComponentType();
        Intrinsics.i(componentType, "getComponentType(...)");
        PrimitiveType primitiveTypeA2 = a(componentType);
        if (primitiveTypeA2 != null) {
            return new ClassId(StandardNames.A, primitiveTypeA2.l());
        }
        ClassId.Companion companion = ClassId.f51393d;
        FqName fqNameL = StandardNames.FqNames.f49562i.l();
        Intrinsics.i(fqNameL, "toSafe(...)");
        return companion.c(fqNameL);
    }

    public final JvmPropertySignature f(PropertyDescriptor possiblyOverriddenProperty) {
        Intrinsics.j(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        PropertyDescriptor propertyDescriptorA = ((PropertyDescriptor) DescriptorUtils.L(possiblyOverriddenProperty)).F0();
        Intrinsics.i(propertyDescriptorA, "getOriginal(...)");
        if (propertyDescriptorA instanceof DeserializedPropertyDescriptor) {
            DeserializedPropertyDescriptor deserializedPropertyDescriptor = (DeserializedPropertyDescriptor) propertyDescriptorA;
            ProtoBuf.Property propertyB1 = deserializedPropertyDescriptor.H();
            GeneratedMessageLite.GeneratedExtension propertySignature = JvmProtoBuf.f51275d;
            Intrinsics.i(propertySignature, "propertySignature");
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.a(propertyB1, propertySignature);
            if (jvmPropertySignature != null) {
                return new JvmPropertySignature.KotlinProperty(propertyDescriptorA, propertyB1, jvmPropertySignature, deserializedPropertyDescriptor.X(), deserializedPropertyDescriptor.x());
            }
        } else if (propertyDescriptorA instanceof JavaPropertyDescriptor) {
            JavaPropertyDescriptor javaPropertyDescriptor = (JavaPropertyDescriptor) propertyDescriptorA;
            SourceElement source = javaPropertyDescriptor.getSource();
            JavaSourceElement javaSourceElement = source instanceof JavaSourceElement ? (JavaSourceElement) source : null;
            JavaElement javaElementC = javaSourceElement != null ? javaSourceElement.c() : null;
            if (javaElementC instanceof ReflectJavaField) {
                return new JvmPropertySignature.JavaField(((ReflectJavaField) javaElementC).N());
            }
            if (javaElementC instanceof ReflectJavaMethod) {
                Method methodN = ((ReflectJavaMethod) javaElementC).N();
                PropertySetterDescriptor setter = javaPropertyDescriptor.getSetter();
                SourceElement source2 = setter != null ? setter.getSource() : null;
                JavaSourceElement javaSourceElement2 = source2 instanceof JavaSourceElement ? (JavaSourceElement) source2 : null;
                JavaElement javaElementC2 = javaSourceElement2 != null ? javaSourceElement2.c() : null;
                ReflectJavaMethod reflectJavaMethod = javaElementC2 instanceof ReflectJavaMethod ? (ReflectJavaMethod) javaElementC2 : null;
                return new JvmPropertySignature.JavaMethodProperty(methodN, reflectJavaMethod != null ? reflectJavaMethod.N() : null);
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + propertyDescriptorA + " (source = " + javaElementC + ')');
        }
        PropertyGetterDescriptor getter = propertyDescriptorA.getGetter();
        Intrinsics.g(getter);
        JvmFunctionSignature.KotlinFunction kotlinFunctionD = d(getter);
        PropertySetterDescriptor setter2 = propertyDescriptorA.getSetter();
        return new JvmPropertySignature.MappedKotlinProperty(kotlinFunctionD, setter2 != null ? d(setter2) : null);
    }

    public final JvmFunctionSignature g(FunctionDescriptor possiblySubstitutedFunction) {
        Method methodN;
        JvmMemberSignature.Method methodB;
        JvmMemberSignature.Method methodE;
        Intrinsics.j(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        FunctionDescriptor functionDescriptorA = ((FunctionDescriptor) DescriptorUtils.L(possiblySubstitutedFunction)).F0();
        Intrinsics.i(functionDescriptorA, "getOriginal(...)");
        if (!(functionDescriptorA instanceof DeserializedCallableMemberDescriptor)) {
            if (functionDescriptorA instanceof JavaMethodDescriptor) {
                SourceElement source = ((JavaMethodDescriptor) functionDescriptorA).getSource();
                JavaSourceElement javaSourceElement = source instanceof JavaSourceElement ? (JavaSourceElement) source : null;
                JavaElement javaElementC = javaSourceElement != null ? javaSourceElement.c() : null;
                ReflectJavaMethod reflectJavaMethod = javaElementC instanceof ReflectJavaMethod ? (ReflectJavaMethod) javaElementC : null;
                if (reflectJavaMethod != null && (methodN = reflectJavaMethod.N()) != null) {
                    return new JvmFunctionSignature.JavaMethod(methodN);
                }
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + functionDescriptorA);
            }
            if (!(functionDescriptorA instanceof JavaClassConstructorDescriptor)) {
                if (b(functionDescriptorA)) {
                    return d(functionDescriptorA);
                }
                throw new KotlinReflectionInternalError("Unknown origin of " + functionDescriptorA + " (" + functionDescriptorA.getClass() + ')');
            }
            SourceElement source2 = ((JavaClassConstructorDescriptor) functionDescriptorA).getSource();
            JavaSourceElement javaSourceElement2 = source2 instanceof JavaSourceElement ? (JavaSourceElement) source2 : null;
            JavaElement javaElementC2 = javaSourceElement2 != null ? javaSourceElement2.c() : null;
            if (javaElementC2 instanceof ReflectJavaConstructor) {
                return new JvmFunctionSignature.JavaConstructor(((ReflectJavaConstructor) javaElementC2).N());
            }
            if (javaElementC2 instanceof ReflectJavaClass) {
                ReflectJavaClass reflectJavaClass = (ReflectJavaClass) javaElementC2;
                if (reflectJavaClass.k()) {
                    return new JvmFunctionSignature.FakeJavaAnnotationConstructor(reflectJavaClass.getElement());
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + functionDescriptorA + " (" + javaElementC2 + ')');
        }
        DeserializedMemberDescriptor deserializedMemberDescriptor = (DeserializedMemberDescriptor) functionDescriptorA;
        MessageLite messageLiteH = deserializedMemberDescriptor.H();
        if ((messageLiteH instanceof ProtoBuf.Function) && (methodE = JvmProtoBufUtil.f51383a.e((ProtoBuf.Function) messageLiteH, deserializedMemberDescriptor.X(), deserializedMemberDescriptor.x())) != null) {
            return new JvmFunctionSignature.KotlinFunction(methodE);
        }
        if (!(messageLiteH instanceof ProtoBuf.Constructor) || (methodB = JvmProtoBufUtil.f51383a.b((ProtoBuf.Constructor) messageLiteH, deserializedMemberDescriptor.X(), deserializedMemberDescriptor.x())) == null) {
            return d(functionDescriptorA);
        }
        DeclarationDescriptor declarationDescriptorB = possiblySubstitutedFunction.b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        if (InlineClassesUtilsKt.b(declarationDescriptorB)) {
            return new JvmFunctionSignature.KotlinFunction(methodB);
        }
        DeclarationDescriptor declarationDescriptorB2 = possiblySubstitutedFunction.b();
        Intrinsics.i(declarationDescriptorB2, "getContainingDeclaration(...)");
        if (!InlineClassesUtilsKt.d(declarationDescriptorB2)) {
            return new JvmFunctionSignature.KotlinConstructor(methodB);
        }
        ConstructorDescriptor constructorDescriptor = (ConstructorDescriptor) possiblySubstitutedFunction;
        if (constructorDescriptor.j0()) {
            if (!Intrinsics.e(methodB.e(), "constructor-impl") || !kotlin.text.m.u(methodB.d(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + methodB).toString());
            }
        } else {
            if (!Intrinsics.e(methodB.e(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + methodB).toString());
            }
            ClassDescriptor classDescriptorG = constructorDescriptor.G();
            Intrinsics.i(classDescriptorG, "getConstructedClass(...)");
            String strU = ValueClassAwareCallerKt.u(classDescriptorG);
            if (kotlin.text.m.u(methodB.d(), ")V", false, 2, null)) {
                methodB = JvmMemberSignature.Method.c(methodB, null, StringsKt__StringsKt.v0(methodB.d(), ExifInterface.GPS_MEASUREMENT_INTERRUPTED) + strU, 1, null);
            } else if (!kotlin.text.m.u(methodB.d(), strU, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + methodB).toString());
            }
        }
        return new JvmFunctionSignature.KotlinFunction(methodB);
    }
}
