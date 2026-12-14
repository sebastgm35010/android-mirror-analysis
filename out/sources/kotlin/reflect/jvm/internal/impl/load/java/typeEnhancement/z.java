package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class z implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50629b;

    public z(String str) {
        this.f50629b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.y(this.f50629b, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
