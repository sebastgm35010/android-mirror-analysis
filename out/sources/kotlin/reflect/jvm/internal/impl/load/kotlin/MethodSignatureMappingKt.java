package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nmethodSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/MethodSignatureMappingKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n*L\n1#1,200:1\n13#2:201\n*S KotlinDebug\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/MethodSignatureMappingKt\n*L\n81#1:201\n*E\n"})
public final class MethodSignatureMappingKt {
    private static final void a(StringBuilder sb, KotlinType kotlinType) {
        sb.append(g(kotlinType));
    }

    public static final String b(FunctionDescriptor functionDescriptor, boolean z6, boolean z7) {
        String strF;
        Intrinsics.j(functionDescriptor, "<this>");
        StringBuilder sb = new StringBuilder();
        if (z7) {
            if (functionDescriptor instanceof ConstructorDescriptor) {
                strF = "<init>";
            } else {
                strF = functionDescriptor.getName().f();
                Intrinsics.i(strF, "asString(...)");
            }
            sb.append(strF);
        }
        sb.append("(");
        ReceiverParameterDescriptor receiverParameterDescriptorC0 = functionDescriptor.c0();
        if (receiverParameterDescriptorC0 != null) {
            KotlinType type = receiverParameterDescriptorC0.getType();
            Intrinsics.i(type, "getType(...)");
            a(sb, type);
        }
        Iterator it = functionDescriptor.g().iterator();
        while (it.hasNext()) {
            KotlinType type2 = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics.i(type2, "getType(...)");
            a(sb, type2);
        }
        sb.append(")");
        if (z6) {
            if (DescriptorBasedTypeSignatureMappingKt.c(functionDescriptor)) {
                sb.append(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
            } else {
                KotlinType returnType = functionDescriptor.getReturnType();
                Intrinsics.g(returnType);
                a(sb, returnType);
            }
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String c(FunctionDescriptor functionDescriptor, boolean z6, boolean z7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        if ((i7 & 2) != 0) {
            z7 = true;
        }
        return b(functionDescriptor, z6, z7);
    }

    public static final String d(CallableDescriptor callableDescriptor) {
        Intrinsics.j(callableDescriptor, "<this>");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f50721a;
        if (DescriptorUtils.E(callableDescriptor)) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorB = callableDescriptor.b();
        ClassDescriptor classDescriptor = declarationDescriptorB instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorB : null;
        if (classDescriptor == null || classDescriptor.getName().n()) {
            return null;
        }
        CallableDescriptor callableDescriptorA = callableDescriptor.a();
        SimpleFunctionDescriptor simpleFunctionDescriptor = callableDescriptorA instanceof SimpleFunctionDescriptor ? (SimpleFunctionDescriptor) callableDescriptorA : null;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        return MethodSignatureBuildingUtilsKt.a(signatureBuildingComponents, classDescriptor, c(simpleFunctionDescriptor, false, false, 3, null));
    }

    public static final boolean e(CallableDescriptor f7) {
        FunctionDescriptor functionDescriptorL;
        Intrinsics.j(f7, "f");
        if (!(f7 instanceof FunctionDescriptor)) {
            return false;
        }
        FunctionDescriptor functionDescriptor = (FunctionDescriptor) f7;
        if (!Intrinsics.e(functionDescriptor.getName().f(), "remove") || functionDescriptor.g().size() != 1 || SpecialBuiltinMembers.n((CallableMemberDescriptor) f7)) {
            return false;
        }
        List listG = functionDescriptor.a().g();
        Intrinsics.i(listG, "getValueParameters(...)");
        KotlinType type = ((ValueParameterDescriptor) CollectionsKt___CollectionsKt.E0(listG)).getType();
        Intrinsics.i(type, "getType(...)");
        JvmType jvmTypeG = g(type);
        JvmType.Primitive primitive = jvmTypeG instanceof JvmType.Primitive ? (JvmType.Primitive) jvmTypeG : null;
        if ((primitive != null ? primitive.i() : null) != JvmPrimitiveType.INT || (functionDescriptorL = BuiltinMethodsWithSpecialGenericSignature.l(functionDescriptor)) == null) {
            return false;
        }
        List listG2 = functionDescriptorL.a().g();
        Intrinsics.i(listG2, "getValueParameters(...)");
        KotlinType type2 = ((ValueParameterDescriptor) CollectionsKt___CollectionsKt.E0(listG2)).getType();
        Intrinsics.i(type2, "getType(...)");
        JvmType jvmTypeG2 = g(type2);
        DeclarationDescriptor declarationDescriptorB = functionDescriptorL.b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        return Intrinsics.e(DescriptorUtilsKt.p(declarationDescriptorB), StandardNames.FqNames.f49557f0.j()) && (jvmTypeG2 instanceof JvmType.Object) && Intrinsics.e(((JvmType.Object) jvmTypeG2).i(), "java/lang/Object");
    }

    public static final String f(ClassDescriptor classDescriptor) {
        Intrinsics.j(classDescriptor, "<this>");
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f49643a;
        FqNameUnsafe fqNameUnsafeJ = DescriptorUtilsKt.o(classDescriptor).j();
        Intrinsics.i(fqNameUnsafeJ, "toUnsafe(...)");
        ClassId classIdN = javaToKotlinClassMap.n(fqNameUnsafeJ);
        if (classIdN == null) {
            return DescriptorBasedTypeSignatureMappingKt.b(classDescriptor, null, 2, null);
        }
        String strH = JvmClassName.h(classIdN);
        Intrinsics.i(strH, "internalNameByClassId(...)");
        return strH;
    }

    public static final JvmType g(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return (JvmType) DescriptorBasedTypeSignatureMappingKt.e(kotlinType, JvmTypeFactoryImpl.f50708a, TypeMappingMode.f50727o, TypeMappingConfigurationImpl.f50722a, null, null, 32, null);
    }
}
