package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class f0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClassImpl f49469b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KClassImpl.Data f49470f0;

    public f0(KClassImpl kClassImpl, KClassImpl.Data data) {
        this.f49469b = kClassImpl;
        this.f49470f0 = data;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.W(this.f49469b, this.f49470f0);
    }
}
