package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class r implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50621b;

    public r(String str) {
        this.f50621b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.p(this.f50621b, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
