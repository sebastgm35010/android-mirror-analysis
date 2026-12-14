package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmBuiltIns f49705b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final StorageManager f49706f0;

    public c(JvmBuiltIns jvmBuiltIns, StorageManager storageManager) {
        this.f49705b = jvmBuiltIns;
        this.f49706f0 = storageManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltIns.I0(this.f49705b, this.f49706f0);
    }
}
