package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class l implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DescriptorRendererImpl f51677b;

    public l(DescriptorRendererImpl descriptorRendererImpl) {
        this.f51677b = descriptorRendererImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DescriptorRendererImpl.t0(this.f51677b);
    }
}
