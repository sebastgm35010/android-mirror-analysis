package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class w0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KMutableProperty1Impl f52577b;

    public w0(KMutableProperty1Impl kMutableProperty1Impl) {
        this.f52577b = kMutableProperty1Impl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KMutableProperty1Impl.k0(this.f52577b);
    }
}
