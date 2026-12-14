package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaClassDescriptor f50479b;

    public h(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
        this.f50479b = lazyJavaClassDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaClassDescriptor.L0(this.f50479b);
    }
}
