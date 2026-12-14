package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class m implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KCallableImpl f52541b;

    public m(KCallableImpl kCallableImpl) {
        this.f52541b = kCallableImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.b(this.f52541b);
    }
}
