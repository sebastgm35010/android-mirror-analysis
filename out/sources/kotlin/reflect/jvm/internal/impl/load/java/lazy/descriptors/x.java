package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;

/* JADX INFO: loaded from: classes7.dex */
class x implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaPackageScope f50508b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final LazyJavaResolverContext f50509f0;

    public x(LazyJavaPackageScope lazyJavaPackageScope, LazyJavaResolverContext lazyJavaResolverContext) {
        this.f50508b = lazyJavaPackageScope;
        this.f50509f0 = lazyJavaResolverContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaPackageScope.i0(this.f50508b, this.f50509f0, (LazyJavaPackageScope.a) obj);
    }
}
