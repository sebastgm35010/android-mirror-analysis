package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmBuiltInClassDescriptorFactory f49702b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final StorageManager f49703f0;

    public a(JvmBuiltInClassDescriptorFactory jvmBuiltInClassDescriptorFactory, StorageManager storageManager) {
        this.f49702b = jvmBuiltInClassDescriptorFactory;
        this.f49703f0 = storageManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltInClassDescriptorFactory.h(this.f49702b, this.f49703f0);
    }
}
