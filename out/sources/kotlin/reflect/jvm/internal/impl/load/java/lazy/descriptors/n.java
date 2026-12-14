package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
class n implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaClassMemberScope f50493b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final LazyJavaResolverContext f50494f0;

    public n(LazyJavaClassMemberScope lazyJavaClassMemberScope, LazyJavaResolverContext lazyJavaResolverContext) {
        this.f50493b = lazyJavaClassMemberScope;
        this.f50494f0 = lazyJavaResolverContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaClassMemberScope.i1(this.f50493b, this.f50494f0, (Name) obj);
    }
}
