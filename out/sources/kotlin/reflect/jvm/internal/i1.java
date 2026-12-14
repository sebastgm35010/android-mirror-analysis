package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class i1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KProperty1Impl f49480b;

    public i1(KProperty1Impl kProperty1Impl) {
        this.f49480b = kProperty1Impl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KProperty1Impl.f0(this.f49480b);
    }
}
