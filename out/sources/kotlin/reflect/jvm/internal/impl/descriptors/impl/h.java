package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModuleDescriptorImpl f50042b;

    public h(ModuleDescriptorImpl moduleDescriptorImpl) {
        this.f50042b = moduleDescriptorImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ModuleDescriptorImpl.M0(this.f50042b);
    }
}
