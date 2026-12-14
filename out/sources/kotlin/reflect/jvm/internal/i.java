package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KCallableImpl f49478b;

    public i(KCallableImpl kCallableImpl) {
        this.f49478b = kCallableImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.c(this.f49478b);
    }
}
