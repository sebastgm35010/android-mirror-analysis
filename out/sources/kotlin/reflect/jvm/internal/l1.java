package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class l1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KProperty2Impl f52540b;

    public l1(KProperty2Impl kProperty2Impl) {
        this.f52540b = kProperty2Impl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KProperty2Impl.i0(this.f52540b);
    }
}
