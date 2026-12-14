package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f50173a = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(FunctionDescriptor functionDescriptor) {
            if (functionDescriptor.g().size() != 1) {
                return false;
            }
            DeclarationDescriptor declarationDescriptorB = functionDescriptor.b();
            ClassDescriptor classDescriptor = declarationDescriptorB instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorB : null;
            if (classDescriptor == null) {
                return false;
            }
            List listG = functionDescriptor.g();
            Intrinsics.i(listG, "getValueParameters(...)");
            ClassifierDescriptor classifierDescriptorC = ((ValueParameterDescriptor) CollectionsKt___CollectionsKt.E0(listG)).getType().H0().c();
            ClassDescriptor classDescriptor2 = classifierDescriptorC instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorC : null;
            return classDescriptor2 != null && KotlinBuiltIns.r0(classDescriptor) && Intrinsics.e(DescriptorUtilsKt.o(classDescriptor), DescriptorUtilsKt.o(classDescriptor2));
        }

        private final JvmType c(FunctionDescriptor functionDescriptor, ValueParameterDescriptor valueParameterDescriptor) {
            if (MethodSignatureMappingKt.e(functionDescriptor) || b(functionDescriptor)) {
                KotlinType type = valueParameterDescriptor.getType();
                Intrinsics.i(type, "getType(...)");
                return MethodSignatureMappingKt.g(TypeUtilsKt.B(type));
            }
            KotlinType type2 = valueParameterDescriptor.getType();
            Intrinsics.i(type2, "getType(...)");
            return MethodSignatureMappingKt.g(type2);
        }

        public final boolean a(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor) {
            Intrinsics.j(superDescriptor, "superDescriptor");
            Intrinsics.j(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof JavaMethodDescriptor) && (superDescriptor instanceof FunctionDescriptor)) {
                JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
                javaMethodDescriptor.g().size();
                FunctionDescriptor functionDescriptor = (FunctionDescriptor) superDescriptor;
                functionDescriptor.g().size();
                List listG = javaMethodDescriptor.a().g();
                Intrinsics.i(listG, "getValueParameters(...)");
                List listG2 = functionDescriptor.F0().g();
                Intrinsics.i(listG2, "getValueParameters(...)");
                for (Pair pair : CollectionsKt___CollectionsKt.Z0(listG, listG2)) {
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                    ValueParameterDescriptor valueParameterDescriptor2 = (ValueParameterDescriptor) pair.getSecond();
                    Intrinsics.g(valueParameterDescriptor);
                    boolean z6 = c((FunctionDescriptor) subDescriptor, valueParameterDescriptor) instanceof JvmType.Primitive;
                    Intrinsics.g(valueParameterDescriptor2);
                    if (z6 != (c(functionDescriptor, valueParameterDescriptor2) instanceof JvmType.Primitive)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    private final boolean c(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && !KotlinBuiltIns.g0(callableDescriptor2)) {
            BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f50149o;
            FunctionDescriptor functionDescriptor = (FunctionDescriptor) callableDescriptor2;
            Name name = functionDescriptor.getName();
            Intrinsics.i(name, "getName(...)");
            if (!builtinMethodsWithSpecialGenericSignature.n(name)) {
                SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.f50252a;
                Name name2 = functionDescriptor.getName();
                Intrinsics.i(name2, "getName(...)");
                if (!companion.k(name2)) {
                    return false;
                }
            }
            CallableMemberDescriptor callableMemberDescriptorJ = SpecialBuiltinMembers.j((CallableMemberDescriptor) callableDescriptor);
            boolean z6 = callableDescriptor instanceof FunctionDescriptor;
            FunctionDescriptor functionDescriptor2 = z6 ? (FunctionDescriptor) callableDescriptor : null;
            if ((!(functionDescriptor2 != null && functionDescriptor.B0() == functionDescriptor2.B0())) && (callableMemberDescriptorJ == null || !functionDescriptor.B0())) {
                return true;
            }
            if ((classDescriptor instanceof JavaClassDescriptor) && functionDescriptor.v0() == null && callableMemberDescriptorJ != null && !SpecialBuiltinMembers.l(classDescriptor, callableMemberDescriptorJ)) {
                if ((callableMemberDescriptorJ instanceof FunctionDescriptor) && z6 && BuiltinMethodsWithSpecialGenericSignature.l((FunctionDescriptor) callableMemberDescriptorJ) != null) {
                    String strC = MethodSignatureMappingKt.c(functionDescriptor, false, false, 2, null);
                    FunctionDescriptor functionDescriptorA = ((FunctionDescriptor) callableDescriptor).F0();
                    Intrinsics.i(functionDescriptorA, "getOriginal(...)");
                    if (Intrinsics.e(strC, MethodSignatureMappingKt.c(functionDescriptorA, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    public ExternalOverridabilityCondition.Contract a() {
        return ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    public ExternalOverridabilityCondition.Result b(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics.j(superDescriptor, "superDescriptor");
        Intrinsics.j(subDescriptor, "subDescriptor");
        if (c(superDescriptor, subDescriptor, classDescriptor)) {
            return ExternalOverridabilityCondition.Result.INCOMPATIBLE;
        }
        return f50173a.a(superDescriptor, subDescriptor) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}
