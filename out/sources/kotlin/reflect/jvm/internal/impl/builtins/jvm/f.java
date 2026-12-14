package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
class f implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmBuiltInsCustomizer f49710b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final StorageManager f49711f0;

    public f(JvmBuiltInsCustomizer jvmBuiltInsCustomizer, StorageManager storageManager) {
        this.f49710b = jvmBuiltInsCustomizer;
        this.f49711f0 = storageManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltInsCustomizer.o(this.f49710b, this.f49711f0);
    }
}
