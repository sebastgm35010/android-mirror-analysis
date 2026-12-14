package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class f implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyPackageViewDescriptorImpl f50040b;

    public f(LazyPackageViewDescriptorImpl lazyPackageViewDescriptorImpl) {
        this.f50040b = lazyPackageViewDescriptorImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyPackageViewDescriptorImpl.L0(this.f50040b);
    }
}
