package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ExpandedTypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\ndescriptorBasedTypeSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorBasedTypeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/DescriptorBasedTypeSignatureMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
public final class DescriptorBasedTypeSignatureMappingKt {
    public static final String a(ClassDescriptor klass, TypeMappingConfiguration typeMappingConfiguration) {
        Intrinsics.j(klass, "klass");
        Intrinsics.j(typeMappingConfiguration, "typeMappingConfiguration");
        String strD = typeMappingConfiguration.d(klass);
        if (strD != null) {
            return strD;
        }
        DeclarationDescriptor declarationDescriptorB = klass.b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        String strK = SpecialNames.b(klass.getName()).k();
        Intrinsics.i(strK, "getIdentifier(...)");
        if (declarationDescriptorB instanceof PackageFragmentDescriptor) {
            FqName fqNameD = ((PackageFragmentDescriptor) declarationDescriptorB).d();
            if (fqNameD.d()) {
                return strK;
            }
            StringBuilder sb = new StringBuilder();
            String strB = fqNameD.b();
            Intrinsics.i(strB, "asString(...)");
            sb.append(m.D(strB, '.', '/', false, 4, null));
            sb.append('/');
            sb.append(strK);
            return sb.toString();
        }
        ClassDescriptor classDescriptor = declarationDescriptorB instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorB : null;
        if (classDescriptor == null) {
            throw new IllegalArgumentException("Unexpected container: " + declarationDescriptorB + " for " + klass);
        }
        String strB2 = typeMappingConfiguration.b(classDescriptor);
        if (strB2 == null) {
            strB2 = a(classDescriptor, typeMappingConfiguration);
        }
        return strB2 + '$' + strK;
    }

    public static /* synthetic */ String b(ClassDescriptor classDescriptor, TypeMappingConfiguration typeMappingConfiguration, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            typeMappingConfiguration = TypeMappingConfigurationImpl.f50722a;
        }
        return a(classDescriptor, typeMappingConfiguration);
    }

    public static final boolean c(CallableDescriptor descriptor) {
        Intrinsics.j(descriptor, "descriptor");
        if (descriptor instanceof ConstructorDescriptor) {
            return true;
        }
        KotlinType returnType = descriptor.getReturnType();
        Intrinsics.g(returnType);
        if (KotlinBuiltIns.C0(returnType)) {
            KotlinType returnType2 = descriptor.getReturnType();
            Intrinsics.g(returnType2);
            if (!TypeUtils.l(returnType2) && !(descriptor instanceof PropertyGetterDescriptor)) {
                return true;
            }
        }
        return false;
    }

    public static final Object d(KotlinType kotlinType, JvmTypeFactory factory, TypeMappingMode mode, TypeMappingConfiguration typeMappingConfiguration, JvmDescriptorTypeWriter jvmDescriptorTypeWriter, Function3 writeGenericType) {
        Object objF;
        KotlinType kotlinType2;
        Object objD;
        Intrinsics.j(kotlinType, "kotlinType");
        Intrinsics.j(factory, "factory");
        Intrinsics.j(mode, "mode");
        Intrinsics.j(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.j(writeGenericType, "writeGenericType");
        KotlinType kotlinTypeC = typeMappingConfiguration.c(kotlinType);
        if (kotlinTypeC != null) {
            return d(kotlinTypeC, factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        if (FunctionTypesKt.r(kotlinType)) {
            return d(SuspendFunctionTypesKt.a(kotlinType), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        SimpleClassicTypeSystemContext simpleClassicTypeSystemContext = SimpleClassicTypeSystemContext.f52331a;
        Object objB = TypeSignatureMappingKt.b(simpleClassicTypeSystemContext, kotlinType, factory, mode);
        if (objB != null) {
            Object objA = TypeSignatureMappingKt.a(factory, objB, mode.d());
            writeGenericType.invoke(kotlinType, objA, mode);
            return objA;
        }
        TypeConstructor typeConstructorH0 = kotlinType.H0();
        if (typeConstructorH0 instanceof IntersectionTypeConstructor) {
            IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorH0;
            KotlinType kotlinTypeL = intersectionTypeConstructor.l();
            if (kotlinTypeL == null) {
                kotlinTypeL = typeMappingConfiguration.f(intersectionTypeConstructor.e());
            }
            return d(TypeUtilsKt.D(kotlinTypeL), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        ClassifierDescriptor classifierDescriptorC = typeConstructorH0.c();
        if (classifierDescriptorC == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (ErrorUtils.m(classifierDescriptorC)) {
            Object objF2 = factory.f("error/NonExistentClass");
            typeMappingConfiguration.e(kotlinType, (ClassDescriptor) classifierDescriptorC);
            if (jvmDescriptorTypeWriter != null) {
                jvmDescriptorTypeWriter.c(objF2);
            }
            return objF2;
        }
        boolean z6 = classifierDescriptorC instanceof ClassDescriptor;
        if (z6 && KotlinBuiltIns.c0(kotlinType)) {
            if (kotlinType.F0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            TypeProjection typeProjection = (TypeProjection) kotlinType.F0().get(0);
            KotlinType type = typeProjection.getType();
            Intrinsics.i(type, "getType(...)");
            if (typeProjection.c() == Variance.IN_VARIANCE) {
                objD = factory.f("java/lang/Object");
                if (jvmDescriptorTypeWriter != null) {
                    jvmDescriptorTypeWriter.b();
                    jvmDescriptorTypeWriter.c(objD);
                    jvmDescriptorTypeWriter.a();
                }
            } else {
                if (jvmDescriptorTypeWriter != null) {
                    jvmDescriptorTypeWriter.b();
                }
                Variance varianceC = typeProjection.c();
                Intrinsics.i(varianceC, "getProjectionKind(...)");
                objD = d(type, factory, mode.f(varianceC, true), typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
                if (jvmDescriptorTypeWriter != null) {
                    jvmDescriptorTypeWriter.a();
                }
            }
            return factory.a('[' + factory.e(objD));
        }
        if (!z6) {
            if (!(classifierDescriptorC instanceof TypeParameterDescriptor)) {
                if ((classifierDescriptorC instanceof TypeAliasDescriptor) && mode.b()) {
                    return d(((TypeAliasDescriptor) classifierDescriptorC).W(), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
                }
                throw new UnsupportedOperationException("Unknown type " + kotlinType);
            }
            KotlinType kotlinTypeO = TypeUtilsKt.o((TypeParameterDescriptor) classifierDescriptorC);
            if (kotlinType.I0()) {
                kotlinTypeO = TypeUtilsKt.B(kotlinTypeO);
            }
            Object objD2 = d(kotlinTypeO, factory, mode, typeMappingConfiguration, null, FunctionsKt.l());
            if (jvmDescriptorTypeWriter != null) {
                Name name = classifierDescriptorC.getName();
                Intrinsics.i(name, "getName(...)");
                jvmDescriptorTypeWriter.e(name, objD2);
            }
            return objD2;
        }
        if (InlineClassesUtilsKt.b(classifierDescriptorC) && !mode.c() && (kotlinType2 = (KotlinType) ExpandedTypeUtilsKt.a(simpleClassicTypeSystemContext, kotlinType)) != null) {
            return d(kotlinType2, factory, mode.g(), typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        if (mode.e() && KotlinBuiltIns.l0((ClassDescriptor) classifierDescriptorC)) {
            objF = factory.b();
        } else {
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorC;
            ClassDescriptor classDescriptorA = classDescriptor.F0();
            Intrinsics.i(classDescriptorA, "getOriginal(...)");
            Object objA2 = typeMappingConfiguration.a(classDescriptorA);
            if (objA2 == null) {
                if (classDescriptor.getKind() == ClassKind.ENUM_ENTRY) {
                    DeclarationDescriptor declarationDescriptorB = classDescriptor.b();
                    Intrinsics.h(declarationDescriptorB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    classDescriptor = (ClassDescriptor) declarationDescriptorB;
                }
                ClassDescriptor classDescriptorA2 = classDescriptor.F0();
                Intrinsics.i(classDescriptorA2, "getOriginal(...)");
                objF = factory.f(a(classDescriptorA2, typeMappingConfiguration));
            } else {
                objF = objA2;
            }
        }
        writeGenericType.invoke(kotlinType, objF, mode);
        return objF;
    }

    public static /* synthetic */ Object e(KotlinType kotlinType, JvmTypeFactory jvmTypeFactory, TypeMappingMode typeMappingMode, TypeMappingConfiguration typeMappingConfiguration, JvmDescriptorTypeWriter jvmDescriptorTypeWriter, Function3 function3, int i7, Object obj) {
        if ((i7 & 32) != 0) {
            function3 = FunctionsKt.l();
        }
        return d(kotlinType, jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
    }
}
