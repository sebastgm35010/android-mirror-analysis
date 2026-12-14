package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class k implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50604b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f50605f0;

    public k(String str, String str2) {
        this.f50604b = str;
        this.f50605f0 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.j(this.f50604b, this.f50605f0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
