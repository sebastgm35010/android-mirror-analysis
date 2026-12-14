package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaResolverContext f50307b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final JavaAnnotationDescriptor f50308f0;

    public a(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotationDescriptor javaAnnotationDescriptor) {
        this.f50307b = lazyJavaResolverContext;
        this.f50308f0 = javaAnnotationDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JavaAnnotationDescriptor.g(this.f50307b, this.f50308f0);
    }
}
