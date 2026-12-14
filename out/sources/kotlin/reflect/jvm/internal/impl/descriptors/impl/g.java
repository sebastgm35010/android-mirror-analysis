package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModuleDescriptorImpl f50041b;

    public g(ModuleDescriptorImpl moduleDescriptorImpl) {
        this.f50041b = moduleDescriptorImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ModuleDescriptorImpl.N0(this.f50041b, (FqName) obj);
    }
}
