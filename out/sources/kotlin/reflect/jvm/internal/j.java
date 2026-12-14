package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KCallableImpl f52529b;

    public j(KCallableImpl kCallableImpl) {
        this.f52529b = kCallableImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.d(this.f52529b);
    }
}
