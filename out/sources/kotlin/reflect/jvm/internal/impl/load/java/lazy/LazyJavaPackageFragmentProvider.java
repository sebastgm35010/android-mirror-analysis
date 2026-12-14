package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Collection;
import java.util.List;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder$$Util;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class LazyJavaPackageFragmentProvider implements PackageFragmentProviderOptimized {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LazyJavaResolverContext f50351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CacheWithNotNullValues f50352b;

    public LazyJavaPackageFragmentProvider(JavaResolverComponents components) {
        Intrinsics.j(components, "components");
        LazyJavaResolverContext lazyJavaResolverContext = new LazyJavaResolverContext(components, TypeParameterResolver.EMPTY.f50364a, kotlin.d.c(null));
        this.f50351a = lazyJavaResolverContext;
        this.f50352b = lazyJavaResolverContext.e().d();
    }

    private final LazyJavaPackageFragment e(FqName fqName) {
        JavaPackage javaPackageA = JavaClassFinder$$Util.a(this.f50351a.a().d(), fqName, false, 2, null);
        if (javaPackageA == null) {
            return null;
        }
        return (LazyJavaPackageFragment) this.f50352b.a(fqName, new d(this, javaPackageA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyJavaPackageFragment f(LazyJavaPackageFragmentProvider this$0, JavaPackage jPackage) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(jPackage, "$jPackage");
        return new LazyJavaPackageFragment(this$0.f50351a, jPackage);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    public List a(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        return f.o(e(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    public void b(FqName fqName, Collection packageFragments) {
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(packageFragments, "packageFragments");
        CollectionsKt.a(packageFragments, e(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    public boolean c(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        return JavaClassFinder$$Util.a(this.f50351a.a().d(), fqName, false, 2, null) == null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public List n(FqName fqName, Function1 nameFilter) {
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(nameFilter, "nameFilter");
        LazyJavaPackageFragment lazyJavaPackageFragmentE = e(fqName);
        List listL0 = lazyJavaPackageFragmentE != null ? lazyJavaPackageFragmentE.L0() : null;
        return listL0 == null ? f.k() : listL0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f50351a.a().m();
    }
}
