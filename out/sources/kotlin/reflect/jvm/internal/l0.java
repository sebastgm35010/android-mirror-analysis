package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class l0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClassImpl.Data f52538b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KClassImpl f52539f0;

    public l0(KClassImpl.Data data, KClassImpl kClassImpl) {
        this.f52538b = data;
        this.f52539f0 = kClassImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.X(this.f52538b, this.f52539f0);
    }
}
