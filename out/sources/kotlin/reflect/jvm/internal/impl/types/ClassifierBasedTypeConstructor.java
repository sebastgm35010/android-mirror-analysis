package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nClassifierBasedTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassifierBasedTypeConstructor.kt\norg/jetbrains/kotlin/types/ClassifierBasedTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
public abstract class ClassifierBasedTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f52200a;

    private final boolean g(ClassifierDescriptor classifierDescriptor) {
        return (ErrorUtils.m(classifierDescriptor) || DescriptorUtils.E(classifierDescriptor)) ? false : true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public abstract ClassifierDescriptor c();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeConstructor) || obj.hashCode() != hashCode()) {
            return false;
        }
        TypeConstructor typeConstructor = (TypeConstructor) obj;
        if (typeConstructor.getParameters().size() != getParameters().size()) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorC = c();
        ClassifierDescriptor classifierDescriptorC2 = typeConstructor.c();
        if (classifierDescriptorC2 != null && g(classifierDescriptorC) && g(classifierDescriptorC2)) {
            return h(classifierDescriptorC2);
        }
        return false;
    }

    protected final boolean f(ClassifierDescriptor first, ClassifierDescriptor second) {
        Intrinsics.j(first, "first");
        Intrinsics.j(second, "second");
        if (!Intrinsics.e(first.getName(), second.getName())) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorB = first.b();
        for (DeclarationDescriptor declarationDescriptorB2 = second.b(); declarationDescriptorB != null && declarationDescriptorB2 != null; declarationDescriptorB2 = declarationDescriptorB2.b()) {
            if (declarationDescriptorB instanceof ModuleDescriptor) {
                return declarationDescriptorB2 instanceof ModuleDescriptor;
            }
            if (declarationDescriptorB2 instanceof ModuleDescriptor) {
                return false;
            }
            if (declarationDescriptorB instanceof PackageFragmentDescriptor) {
                return (declarationDescriptorB2 instanceof PackageFragmentDescriptor) && Intrinsics.e(((PackageFragmentDescriptor) declarationDescriptorB).d(), ((PackageFragmentDescriptor) declarationDescriptorB2).d());
            }
            if ((declarationDescriptorB2 instanceof PackageFragmentDescriptor) || !Intrinsics.e(declarationDescriptorB.getName(), declarationDescriptorB2.getName())) {
                return false;
            }
            declarationDescriptorB = declarationDescriptorB.b();
        }
        return true;
    }

    protected abstract boolean h(ClassifierDescriptor classifierDescriptor);

    public int hashCode() {
        int i7 = this.f52200a;
        if (i7 != 0) {
            return i7;
        }
        ClassifierDescriptor classifierDescriptorC = c();
        int iHashCode = g(classifierDescriptorC) ? DescriptorUtils.m(classifierDescriptorC).hashCode() : System.identityHashCode(this);
        this.f52200a = iHashCode;
        return iHashCode;
    }
}
