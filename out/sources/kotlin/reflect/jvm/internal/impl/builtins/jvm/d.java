package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModuleDescriptor f49707b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final boolean f49708f0;

    public d(ModuleDescriptor moduleDescriptor, boolean z6) {
        this.f49707b = moduleDescriptor;
        this.f49708f0 = z6;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltIns.N0(this.f49707b, this.f49708f0);
    }
}
