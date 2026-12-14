package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaResolverContext f50365b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ClassOrPackageFragmentDescriptor f50366f0;

    public a(LazyJavaResolverContext lazyJavaResolverContext, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor) {
        this.f50365b = lazyJavaResolverContext;
        this.f50366f0 = classOrPackageFragmentDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ContextKt.g(this.f50365b, this.f50366f0);
    }
}
