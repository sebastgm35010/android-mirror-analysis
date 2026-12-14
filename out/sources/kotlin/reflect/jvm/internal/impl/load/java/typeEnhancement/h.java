package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50595b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f50596f0;

    public h(String str, String str2) {
        this.f50595b = str;
        this.f50596f0 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.g(this.f50595b, this.f50596f0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
