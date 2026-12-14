package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class l implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KCallableImpl f52537b;

    public l(KCallableImpl kCallableImpl) {
        this.f52537b = kCallableImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.w(this.f52537b);
    }
}
