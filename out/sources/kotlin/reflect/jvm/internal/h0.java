package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class h0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClassImpl f49476b;

    public h0(KClassImpl kClassImpl) {
        this.f49476b = kClassImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.C(this.f49476b);
    }
}
