package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmBuiltInsCustomizer f49714b;

    public i(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f49714b = jvmBuiltInsCustomizer;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltInsCustomizer.r(this.f49714b);
    }
}
