package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class m implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50609b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f50610f0;

    public m(String str, String str2) {
        this.f50609b = str;
        this.f50610f0 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.l(this.f50609b, this.f50610f0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
