package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class k1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KProperty2Impl f52536b;

    public k1(KProperty2Impl kProperty2Impl) {
        this.f52536b = kProperty2Impl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KProperty2Impl.f0(this.f52536b);
    }
}
