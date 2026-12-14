package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class g1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KProperty0Impl f49474b;

    public g1(KProperty0Impl kProperty0Impl) {
        this.f49474b = kProperty0Impl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KProperty0Impl.f0(this.f49474b);
    }
}
