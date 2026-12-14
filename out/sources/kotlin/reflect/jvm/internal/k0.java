package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class k0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClassImpl.Data f52534b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KClassImpl f52535f0;

    public k0(KClassImpl.Data data, KClassImpl kClassImpl) {
        this.f52534b = data;
        this.f52535f0 = kClassImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.a0(this.f52534b, this.f52535f0);
    }
}
