package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public final class DescriptorEquivalenceForOverrides {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DescriptorEquivalenceForOverrides f51686a = new DescriptorEquivalenceForOverrides();

    private DescriptorEquivalenceForOverrides() {
    }

    public static /* synthetic */ boolean f(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z6, boolean z7, boolean z8, KotlinTypeRefiner kotlinTypeRefiner, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            z7 = true;
        }
        boolean z9 = z7;
        if ((i7 & 16) != 0) {
            z8 = false;
        }
        return descriptorEquivalenceForOverrides.e(callableDescriptor, callableDescriptor2, z6, z9, z8, kotlinTypeRefiner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(boolean z6, CallableDescriptor a7, CallableDescriptor b7, TypeConstructor c7, TypeConstructor c8) {
        Intrinsics.j(a7, "$a");
        Intrinsics.j(b7, "$b");
        Intrinsics.j(c7, "c1");
        Intrinsics.j(c8, "c2");
        if (Intrinsics.e(c7, c8)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorC = c7.c();
        ClassifierDescriptor classifierDescriptorC2 = c8.c();
        if ((classifierDescriptorC instanceof TypeParameterDescriptor) && (classifierDescriptorC2 instanceof TypeParameterDescriptor)) {
            return f51686a.n((TypeParameterDescriptor) classifierDescriptorC, (TypeParameterDescriptor) classifierDescriptorC2, z6, new e(a7, b7));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(CallableDescriptor a7, CallableDescriptor b7, DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        Intrinsics.j(a7, "$a");
        Intrinsics.j(b7, "$b");
        return Intrinsics.e(declarationDescriptor, a7) && Intrinsics.e(declarationDescriptor2, b7);
    }

    private final boolean j(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        return Intrinsics.e(classDescriptor.k(), classDescriptor2.k());
    }

    public static /* synthetic */ boolean l(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z6, boolean z7, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            z7 = true;
        }
        return descriptorEquivalenceForOverrides.k(declarationDescriptor, declarationDescriptor2, z6, z7);
    }

    public static /* synthetic */ boolean o(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, TypeParameterDescriptor typeParameterDescriptor, TypeParameterDescriptor typeParameterDescriptor2, boolean z6, Function2 function2, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            function2 = b.f51719b;
        }
        return descriptorEquivalenceForOverrides.n(typeParameterDescriptor, typeParameterDescriptor2, z6, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        return false;
    }

    private final boolean q(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, Function2 function2, boolean z6) {
        DeclarationDescriptor declarationDescriptorB = declarationDescriptor.b();
        DeclarationDescriptor declarationDescriptorB2 = declarationDescriptor2.b();
        return ((declarationDescriptorB instanceof CallableMemberDescriptor) || (declarationDescriptorB2 instanceof CallableMemberDescriptor)) ? ((Boolean) function2.invoke(declarationDescriptorB, declarationDescriptorB2)).booleanValue() : l(this, declarationDescriptorB, declarationDescriptorB2, z6, false, 8, null);
    }

    private final SourceElement r(CallableDescriptor callableDescriptor) {
        while (callableDescriptor instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) callableDescriptor;
            if (callableMemberDescriptor.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                break;
            }
            Collection collectionE = callableMemberDescriptor.e();
            Intrinsics.i(collectionE, "getOverriddenDescriptors(...)");
            callableDescriptor = (CallableMemberDescriptor) CollectionsKt___CollectionsKt.F0(collectionE);
            if (callableDescriptor == null) {
                return null;
            }
        }
        return callableDescriptor.getSource();
    }

    public final boolean e(CallableDescriptor a7, CallableDescriptor b7, boolean z6, boolean z7, boolean z8, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (Intrinsics.e(a7, b7)) {
            return true;
        }
        if (!Intrinsics.e(a7.getName(), b7.getName())) {
            return false;
        }
        if (z7 && (a7 instanceof MemberDescriptor) && (b7 instanceof MemberDescriptor) && ((MemberDescriptor) a7).o0() != ((MemberDescriptor) b7).o0()) {
            return false;
        }
        if ((Intrinsics.e(a7.b(), b7.b()) && (!z6 || !Intrinsics.e(r(a7), r(b7)))) || DescriptorUtils.E(a7) || DescriptorUtils.E(b7) || !q(a7, b7, c.f51720b, z6)) {
            return false;
        }
        OverridingUtil overridingUtilI = OverridingUtil.i(kotlinTypeRefiner, new d(z6, a7, b7));
        Intrinsics.i(overridingUtilI, "create(...)");
        OverridingUtil.OverrideCompatibilityInfo.Result resultC = overridingUtilI.E(a7, b7, null, !z8).c();
        OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
        return resultC == result && overridingUtilI.E(b7, a7, null, z8 ^ true).c() == result;
    }

    public final boolean k(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z6, boolean z7) {
        if ((declarationDescriptor instanceof ClassDescriptor) && (declarationDescriptor2 instanceof ClassDescriptor)) {
            return j((ClassDescriptor) declarationDescriptor, (ClassDescriptor) declarationDescriptor2);
        }
        if ((declarationDescriptor instanceof TypeParameterDescriptor) && (declarationDescriptor2 instanceof TypeParameterDescriptor)) {
            return o(this, (TypeParameterDescriptor) declarationDescriptor, (TypeParameterDescriptor) declarationDescriptor2, z6, null, 8, null);
        }
        if ((declarationDescriptor instanceof CallableDescriptor) && (declarationDescriptor2 instanceof CallableDescriptor)) {
            return f(this, (CallableDescriptor) declarationDescriptor, (CallableDescriptor) declarationDescriptor2, z6, z7, false, KotlinTypeRefiner.Default.f52310a, 16, null);
        }
        return ((declarationDescriptor instanceof PackageFragmentDescriptor) && (declarationDescriptor2 instanceof PackageFragmentDescriptor)) ? Intrinsics.e(((PackageFragmentDescriptor) declarationDescriptor).d(), ((PackageFragmentDescriptor) declarationDescriptor2).d()) : Intrinsics.e(declarationDescriptor, declarationDescriptor2);
    }

    public final boolean m(TypeParameterDescriptor a7, TypeParameterDescriptor b7, boolean z6) {
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        return o(this, a7, b7, z6, null, 8, null);
    }

    public final boolean n(TypeParameterDescriptor a7, TypeParameterDescriptor b7, boolean z6, Function2 equivalentCallables) {
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        Intrinsics.j(equivalentCallables, "equivalentCallables");
        if (Intrinsics.e(a7, b7)) {
            return true;
        }
        return !Intrinsics.e(a7.b(), b7.b()) && q(a7, b7, equivalentCallables, z6) && a7.getIndex() == b7.getIndex();
    }
}
