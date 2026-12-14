package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class BuiltinMethodsWithDifferentJvmName extends SpecialGenericSignatures {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final BuiltinMethodsWithDifferentJvmName f50148o = new BuiltinMethodsWithDifferentJvmName();

    private BuiltinMethodsWithDifferentJvmName() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(SimpleFunctionDescriptor functionDescriptor, CallableMemberDescriptor it) {
        Intrinsics.j(functionDescriptor, "$functionDescriptor");
        Intrinsics.j(it, "it");
        return SpecialGenericSignatures.f50252a.j().containsKey(MethodSignatureMappingKt.d(functionDescriptor));
    }

    public final Name j(SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.j(functionDescriptor, "functionDescriptor");
        Map mapJ = SpecialGenericSignatures.f50252a.j();
        String strD = MethodSignatureMappingKt.d(functionDescriptor);
        if (strD == null) {
            return null;
        }
        return (Name) mapJ.get(strD);
    }

    public final boolean k(SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.j(functionDescriptor, "functionDescriptor");
        return KotlinBuiltIns.g0(functionDescriptor) && DescriptorUtilsKt.i(functionDescriptor, false, new b(functionDescriptor), 1, null) != null;
    }

    public final boolean m(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics.j(simpleFunctionDescriptor, "<this>");
        return Intrinsics.e(simpleFunctionDescriptor.getName().f(), "removeAt") && Intrinsics.e(MethodSignatureMappingKt.d(simpleFunctionDescriptor), SpecialGenericSignatures.f50252a.h().d());
    }
}
