package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class k implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaClassMemberScope f50486b;

    public k(LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        this.f50486b = lazyJavaClassMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaClassMemberScope.h1(this.f50486b);
    }
}
