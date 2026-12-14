package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class e1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KParameterImpl f49466b;

    public e1(KParameterImpl kParameterImpl) {
        this.f49466b = kParameterImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KParameterImpl.d(this.f49466b);
    }
}
