package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
class p implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DescriptorRendererImpl f51681b;

    public p(DescriptorRendererImpl descriptorRendererImpl) {
        this.f51681b = descriptorRendererImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DescriptorRendererImpl.m2(this.f51681b, (KotlinType) obj);
    }
}
