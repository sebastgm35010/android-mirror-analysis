package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nfindClassInModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 findClassInModule.kt\norg/jetbrains/kotlin/descriptors/FindClassInModuleKt\n*L\n1#1,66:1\n43#1,2:67\n*S KotlinDebug\n*F\n+ 1 findClassInModule.kt\norg/jetbrains/kotlin/descriptors/FindClassInModuleKt\n*L\n23#1:67,2\n*E\n"})
public final class FindClassInModuleKt {
    public static final ClassDescriptor b(ModuleDescriptor moduleDescriptor, ClassId classId) {
        Intrinsics.j(moduleDescriptor, "<this>");
        Intrinsics.j(classId, "classId");
        ClassifierDescriptor classifierDescriptorC = c(moduleDescriptor, classId);
        if (classifierDescriptorC instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorC;
        }
        return null;
    }

    public static final ClassifierDescriptor c(ModuleDescriptor moduleDescriptor, ClassId classId) {
        ClassifierDescriptor classifierDescriptorF;
        Intrinsics.j(moduleDescriptor, "<this>");
        Intrinsics.j(classId, "classId");
        ModuleDescriptor moduleDescriptorA = ResolutionAnchorProviderKt.a(moduleDescriptor);
        if (moduleDescriptorA == null) {
            PackageViewDescriptor packageViewDescriptorJ = moduleDescriptor.J(classId.f());
            List listF = classId.g().f();
            Intrinsics.i(listF, "pathSegments(...)");
            MemberScope memberScopeO = packageViewDescriptorJ.o();
            Object objG0 = CollectionsKt___CollectionsKt.g0(listF);
            Intrinsics.i(objG0, "first(...)");
            classifierDescriptorF = memberScopeO.f((Name) objG0, NoLookupLocation.FROM_DESERIALIZATION);
            if (classifierDescriptorF == null) {
                return null;
            }
            for (Name name : listF.subList(1, listF.size())) {
                if (!(classifierDescriptorF instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope memberScopeD = ((ClassDescriptor) classifierDescriptorF).D();
                Intrinsics.g(name);
                ClassifierDescriptor classifierDescriptorF2 = memberScopeD.f(name, NoLookupLocation.FROM_DESERIALIZATION);
                classifierDescriptorF = classifierDescriptorF2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorF2 : null;
                if (classifierDescriptorF == null) {
                    return null;
                }
            }
        } else {
            PackageViewDescriptor packageViewDescriptorJ2 = moduleDescriptorA.J(classId.f());
            List listF2 = classId.g().f();
            Intrinsics.i(listF2, "pathSegments(...)");
            MemberScope memberScopeO2 = packageViewDescriptorJ2.o();
            Object objG1 = CollectionsKt___CollectionsKt.g0(listF2);
            Intrinsics.i(objG1, "first(...)");
            ClassifierDescriptor classifierDescriptorF3 = memberScopeO2.f((Name) objG1, NoLookupLocation.FROM_DESERIALIZATION);
            if (classifierDescriptorF3 == null) {
                classifierDescriptorF3 = null;
                break;
            }
            for (Name name2 : listF2.subList(1, listF2.size())) {
                if (classifierDescriptorF3 instanceof ClassDescriptor) {
                    MemberScope memberScopeD2 = ((ClassDescriptor) classifierDescriptorF3).D();
                    Intrinsics.g(name2);
                    ClassifierDescriptor classifierDescriptorF4 = memberScopeD2.f(name2, NoLookupLocation.FROM_DESERIALIZATION);
                    classifierDescriptorF3 = classifierDescriptorF4 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorF4 : null;
                    if (classifierDescriptorF3 == null) {
                    }
                }
                classifierDescriptorF3 = null;
            }
            if (classifierDescriptorF3 != null) {
                return classifierDescriptorF3;
            }
            PackageViewDescriptor packageViewDescriptorJ3 = moduleDescriptor.J(classId.f());
            List listF3 = classId.g().f();
            Intrinsics.i(listF3, "pathSegments(...)");
            MemberScope memberScopeO3 = packageViewDescriptorJ3.o();
            Object objG2 = CollectionsKt___CollectionsKt.g0(listF3);
            Intrinsics.i(objG2, "first(...)");
            classifierDescriptorF = memberScopeO3.f((Name) objG2, NoLookupLocation.FROM_DESERIALIZATION);
            if (classifierDescriptorF == null) {
                return null;
            }
            for (Name name3 : listF3.subList(1, listF3.size())) {
                if (!(classifierDescriptorF instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope memberScopeD3 = ((ClassDescriptor) classifierDescriptorF).D();
                Intrinsics.g(name3);
                ClassifierDescriptor classifierDescriptorF5 = memberScopeD3.f(name3, NoLookupLocation.FROM_DESERIALIZATION);
                classifierDescriptorF = classifierDescriptorF5 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorF5 : null;
                if (classifierDescriptorF == null) {
                    return null;
                }
            }
        }
        return classifierDescriptorF;
    }

    public static final ClassDescriptor d(ModuleDescriptor moduleDescriptor, ClassId classId, NotFoundClasses notFoundClasses) {
        Intrinsics.j(moduleDescriptor, "<this>");
        Intrinsics.j(classId, "classId");
        Intrinsics.j(notFoundClasses, "notFoundClasses");
        ClassDescriptor classDescriptorB = b(moduleDescriptor, classId);
        return classDescriptorB != null ? classDescriptorB : notFoundClasses.d(classId, SequencesKt___SequencesKt.H(SequencesKt___SequencesKt.z(SequencesKt__SequencesKt.h(classId, new PropertyReference1() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.a
            @Override // kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassId) obj).e();
            }

            @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
            public String getName() {
                return "outerClassId";
            }

            @Override // kotlin.jvm.internal.CallableReference
            public KDeclarationContainer getOwner() {
                return Reflection.b(ClassId.class);
            }

            @Override // kotlin.jvm.internal.CallableReference
            public String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }
        }), b.f49813b)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(ClassId it) {
        Intrinsics.j(it, "it");
        return 0;
    }

    public static final TypeAliasDescriptor f(ModuleDescriptor moduleDescriptor, ClassId classId) {
        Intrinsics.j(moduleDescriptor, "<this>");
        Intrinsics.j(classId, "classId");
        ClassifierDescriptor classifierDescriptorC = c(moduleDescriptor, classId);
        if (classifierDescriptorC instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorC;
        }
        return null;
    }
}
