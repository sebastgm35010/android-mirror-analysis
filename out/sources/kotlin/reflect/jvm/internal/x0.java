package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class x0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KMutableProperty2Impl f52580b;

    public x0(KMutableProperty2Impl kMutableProperty2Impl) {
        this.f52580b = kMutableProperty2Impl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KMutableProperty2Impl.k0(this.f52580b);
    }
}
