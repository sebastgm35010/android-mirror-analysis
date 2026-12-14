package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;

/* JADX INFO: loaded from: classes7.dex */
class q implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SignatureBuildingComponents f50620b;

    public q(SignatureBuildingComponents signatureBuildingComponents) {
        this.f50620b = signatureBuildingComponents;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.r(this.f50620b, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
