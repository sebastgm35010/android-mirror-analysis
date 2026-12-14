package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;

/* JADX INFO: loaded from: classes7.dex */
class l implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaResolverContext f50488b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final LazyJavaClassMemberScope f50489f0;

    public l(LazyJavaResolverContext lazyJavaResolverContext, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        this.f50488b = lazyJavaResolverContext;
        this.f50489f0 = lazyJavaClassMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaClassMemberScope.Y0(this.f50488b, this.f50489f0);
    }
}
