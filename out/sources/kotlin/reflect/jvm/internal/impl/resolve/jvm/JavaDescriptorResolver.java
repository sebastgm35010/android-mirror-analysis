package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaDescriptorResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LazyJavaPackageFragmentProvider f51772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JavaResolverCache f51773b;

    public JavaDescriptorResolver(LazyJavaPackageFragmentProvider packageFragmentProvider, JavaResolverCache javaResolverCache) {
        Intrinsics.j(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.j(javaResolverCache, "javaResolverCache");
        this.f51772a = packageFragmentProvider;
        this.f51773b = javaResolverCache;
    }

    public final LazyJavaPackageFragmentProvider a() {
        return this.f51772a;
    }

    public final ClassDescriptor b(JavaClass javaClass) {
        Intrinsics.j(javaClass, "javaClass");
        FqName fqNameD = javaClass.d();
        if (fqNameD != null && javaClass.x() == LightClassOriginKind.SOURCE) {
            return this.f51773b.e(fqNameD);
        }
        JavaClass javaClassH = javaClass.h();
        if (javaClassH != null) {
            ClassDescriptor classDescriptorB = b(javaClassH);
            MemberScope memberScopeD = classDescriptorB != null ? classDescriptorB.D() : null;
            ClassifierDescriptor classifierDescriptorF = memberScopeD != null ? memberScopeD.f(javaClass.getName(), NoLookupLocation.FROM_JAVA_LOADER) : null;
            if (classifierDescriptorF instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorF;
            }
            return null;
        }
        if (fqNameD == null) {
            return null;
        }
        LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider = this.f51772a;
        FqName fqNameE = fqNameD.e();
        Intrinsics.i(fqNameE, "parent(...)");
        LazyJavaPackageFragment lazyJavaPackageFragment = (LazyJavaPackageFragment) CollectionsKt___CollectionsKt.i0(lazyJavaPackageFragmentProvider.a(fqNameE));
        if (lazyJavaPackageFragment != null) {
            return lazyJavaPackageFragment.I0(javaClass);
        }
        return null;
    }
}
