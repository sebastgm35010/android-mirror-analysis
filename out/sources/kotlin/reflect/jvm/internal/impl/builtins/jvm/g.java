package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmBuiltInsCustomizer f49712b;

    public g(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f49712b = jvmBuiltInsCustomizer;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltInsCustomizer.I(this.f49712b);
    }
}
