package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\ndescriptorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorUtil.kt\norg/jetbrains/kotlin/descriptors/DescriptorUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n*L\n1#1,115:1\n1#2:116\n19#3:117\n*S KotlinDebug\n*F\n+ 1 descriptorUtil.kt\norg/jetbrains/kotlin/descriptors/DescriptorUtilKt\n*L\n38#1:117\n*E\n"})
public final class DescriptorUtilKt {
    public static final ClassifierDescriptor a(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.j(declarationDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorB = declarationDescriptor.b();
        if (declarationDescriptorB == null || (declarationDescriptor instanceof PackageFragmentDescriptor)) {
            return null;
        }
        if (!b(declarationDescriptorB)) {
            return a(declarationDescriptorB);
        }
        if (declarationDescriptorB instanceof ClassifierDescriptor) {
            return (ClassifierDescriptor) declarationDescriptorB;
        }
        return null;
    }

    public static final boolean b(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.j(declarationDescriptor, "<this>");
        return declarationDescriptor.b() instanceof PackageFragmentDescriptor;
    }

    public static final boolean c(FunctionDescriptor functionDescriptor) {
        SimpleType simpleTypeP;
        KotlinType kotlinTypeD;
        KotlinType returnType;
        Intrinsics.j(functionDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorB = functionDescriptor.b();
        ClassDescriptor classDescriptor = declarationDescriptorB instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorB : null;
        if (classDescriptor == null) {
            return false;
        }
        ClassDescriptor classDescriptor2 = InlineClassesUtilsKt.g(classDescriptor) ? classDescriptor : null;
        if (classDescriptor2 == null || (simpleTypeP = classDescriptor2.p()) == null || (kotlinTypeD = TypeUtilsKt.D(simpleTypeP)) == null || (returnType = functionDescriptor.getReturnType()) == null || !Intrinsics.e(functionDescriptor.getName(), OperatorNameConventions.f52451e)) {
            return false;
        }
        if ((!TypeUtilsKt.s(returnType) && !TypeUtilsKt.t(returnType)) || functionDescriptor.g().size() != 1) {
            return false;
        }
        KotlinType type = ((ValueParameterDescriptor) functionDescriptor.g().get(0)).getType();
        Intrinsics.i(type, "getType(...)");
        return Intrinsics.e(TypeUtilsKt.D(type), kotlinTypeD) && functionDescriptor.y0().isEmpty() && functionDescriptor.c0() == null;
    }

    public static final ClassDescriptor d(ModuleDescriptor moduleDescriptor, FqName fqName, LookupLocation lookupLocation) {
        ClassifierDescriptor classifierDescriptorF;
        MemberScope memberScopeD;
        Intrinsics.j(moduleDescriptor, "<this>");
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(lookupLocation, "lookupLocation");
        if (fqName.d()) {
            return null;
        }
        FqName fqNameE = fqName.e();
        Intrinsics.i(fqNameE, "parent(...)");
        MemberScope memberScopeO = moduleDescriptor.J(fqNameE).o();
        Name nameG = fqName.g();
        Intrinsics.i(nameG, "shortName(...)");
        ClassifierDescriptor classifierDescriptorF2 = memberScopeO.f(nameG, lookupLocation);
        ClassDescriptor classDescriptor = classifierDescriptorF2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorF2 : null;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        FqName fqNameE2 = fqName.e();
        Intrinsics.i(fqNameE2, "parent(...)");
        ClassDescriptor classDescriptorD = d(moduleDescriptor, fqNameE2, lookupLocation);
        if (classDescriptorD == null || (memberScopeD = classDescriptorD.D()) == null) {
            classifierDescriptorF = null;
        } else {
            Name nameG2 = fqName.g();
            Intrinsics.i(nameG2, "shortName(...)");
            classifierDescriptorF = memberScopeD.f(nameG2, lookupLocation);
        }
        if (classifierDescriptorF instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorF;
        }
        return null;
    }
}
