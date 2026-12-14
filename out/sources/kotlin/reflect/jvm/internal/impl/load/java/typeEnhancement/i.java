package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50598b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f50599f0;

    public i(String str, String str2) {
        this.f50598b = str;
        this.f50599f0 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.h(this.f50598b, this.f50599f0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
