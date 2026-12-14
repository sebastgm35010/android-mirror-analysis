package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class k implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KCallableImpl f52533b;

    public k(KCallableImpl kCallableImpl) {
        this.f52533b = kCallableImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.q(this.f52533b);
    }
}
