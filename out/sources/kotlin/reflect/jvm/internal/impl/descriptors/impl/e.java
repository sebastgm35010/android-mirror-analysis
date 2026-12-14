package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyPackageViewDescriptorImpl f50039b;

    public e(LazyPackageViewDescriptorImpl lazyPackageViewDescriptorImpl) {
        this.f50039b = lazyPackageViewDescriptorImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return Boolean.valueOf(LazyPackageViewDescriptorImpl.G0(this.f50039b));
    }
}
