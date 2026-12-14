package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class f0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50592b;

    public f0(String str) {
        this.f50592b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.d(this.f50592b, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
