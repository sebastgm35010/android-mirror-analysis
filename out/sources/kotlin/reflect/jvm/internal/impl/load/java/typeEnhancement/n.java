package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class n implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50616b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f50617f0;

    public n(String str, String str2) {
        this.f50616b = str;
        this.f50617f0 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.m(this.f50616b, this.f50617f0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
