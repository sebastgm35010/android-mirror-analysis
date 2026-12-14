package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSealedClassInheritorsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n183#2,2:87\n1053#3:89\n*S KotlinDebug\n*F\n+ 1 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n*L\n73#1:87,2\n82#1:89\n*E\n"})
public final class CliSealedClassInheritorsProvider extends SealedClassInheritorsProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CliSealedClassInheritorsProvider f51685a = new CliSealedClassInheritorsProvider();

    private CliSealedClassInheritorsProvider() {
    }

    private static final void b(ClassDescriptor classDescriptor, LinkedHashSet linkedHashSet, MemberScope memberScope, boolean z6) {
        for (DeclarationDescriptor declarationDescriptor : ResolutionScope.DefaultImpls.a(memberScope, DescriptorKindFilter.f51804t, null, 2, null)) {
            if (declarationDescriptor instanceof ClassDescriptor) {
                ClassDescriptor classDescriptorI = (ClassDescriptor) declarationDescriptor;
                if (classDescriptorI.o0()) {
                    Name name = classDescriptorI.getName();
                    Intrinsics.i(name, "getName(...)");
                    ClassifierDescriptor classifierDescriptorF = memberScope.f(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    classDescriptorI = classifierDescriptorF instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorF : classifierDescriptorF instanceof TypeAliasDescriptor ? ((TypeAliasDescriptor) classifierDescriptorF).i() : null;
                }
                if (classDescriptorI != null) {
                    if (DescriptorUtils.z(classDescriptorI, classDescriptor)) {
                        linkedHashSet.add(classDescriptorI);
                    }
                    if (z6) {
                        MemberScope memberScopeD = classDescriptorI.D();
                        Intrinsics.i(memberScopeD, "getUnsubstitutedInnerClassesScope(...)");
                        b(classDescriptor, linkedHashSet, memberScopeD, z6);
                    }
                }
            }
        }
    }

    public Collection a(ClassDescriptor sealedClass, boolean z6) {
        Object next;
        DeclarationDescriptor declarationDescriptorB;
        Intrinsics.j(sealedClass, "sealedClass");
        if (sealedClass.f() != Modality.SEALED) {
            return kotlin.collections.f.k();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z6) {
            Iterator f52632a = DescriptorUtilsKt.u(sealedClass).getF52632a();
            do {
                if (!f52632a.hasNext()) {
                    next = null;
                    break;
                }
                next = f52632a.next();
            } while (!(((DeclarationDescriptor) next) instanceof PackageFragmentDescriptor));
            declarationDescriptorB = (DeclarationDescriptor) next;
        } else {
            declarationDescriptorB = sealedClass.b();
        }
        if (declarationDescriptorB instanceof PackageFragmentDescriptor) {
            b(sealedClass, linkedHashSet, ((PackageFragmentDescriptor) declarationDescriptorB).o(), z6);
        }
        MemberScope memberScopeD = sealedClass.D();
        Intrinsics.i(memberScopeD, "getUnsubstitutedInnerClassesScope(...)");
        b(sealedClass, linkedHashSet, memberScopeD, true);
        return CollectionsKt___CollectionsKt.J0(linkedHashSet, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider$computeSealedSubclasses$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return kotlin.comparisons.b.d(DescriptorUtilsKt.o((ClassDescriptor) obj).b(), DescriptorUtilsKt.o((ClassDescriptor) obj2).b());
            }
        });
    }
}
