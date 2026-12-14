package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class f1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KParameterImpl f49471b;

    public f1(KParameterImpl kParameterImpl) {
        this.f49471b = kParameterImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KParameterImpl.a(this.f49471b);
    }
}
