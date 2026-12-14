package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class y0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPackageImpl f52583b;

    public y0(KPackageImpl kPackageImpl) {
        this.f52583b = kPackageImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPackageImpl.N(this.f52583b);
    }
}
