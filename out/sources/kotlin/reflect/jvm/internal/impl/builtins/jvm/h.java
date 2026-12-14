package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmBuiltInsCustomizer f49713b;

    public h(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f49713b = jvmBuiltInsCustomizer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JvmBuiltInsCustomizer.s(this.f49713b, (Pair) obj);
    }
}
