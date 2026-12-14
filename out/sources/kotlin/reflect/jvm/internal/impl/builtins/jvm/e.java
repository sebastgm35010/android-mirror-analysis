package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmBuiltIns f49709b;

    public e(JvmBuiltIns jvmBuiltIns) {
        this.f49709b = jvmBuiltIns;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltIns.J0(this.f49709b);
    }
}
