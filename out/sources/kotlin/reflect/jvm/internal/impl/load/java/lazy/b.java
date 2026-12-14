package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaResolverContext f50367b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Annotations f50368f0;

    public b(LazyJavaResolverContext lazyJavaResolverContext, Annotations annotations) {
        this.f50367b = lazyJavaResolverContext;
        this.f50368f0 = annotations;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ContextKt.l(this.f50367b, this.f50368f0);
    }
}
