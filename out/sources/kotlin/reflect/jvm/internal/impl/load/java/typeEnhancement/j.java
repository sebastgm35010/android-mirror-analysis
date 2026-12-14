package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50601b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f50602f0;

    public j(String str, String str2) {
        this.f50601b = str;
        this.f50602f0 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.i(this.f50601b, this.f50602f0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
