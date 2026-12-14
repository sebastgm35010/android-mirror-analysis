package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

/* JADX INFO: loaded from: classes7.dex */
class n implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DescriptorRendererImpl f51679b;

    public n(DescriptorRendererImpl descriptorRendererImpl) {
        this.f51679b = descriptorRendererImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DescriptorRendererImpl.q0(this.f51679b, (TypeProjection) obj);
    }
}
