package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50593b;

    public g(String str) {
        this.f50593b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.f(this.f50593b, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
