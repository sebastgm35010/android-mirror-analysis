package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class u implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClassImpl f52568b;

    public u(KClassImpl kClassImpl) {
        this.f52568b = kClassImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.E(this.f52568b);
    }
}
