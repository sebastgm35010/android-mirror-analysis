package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class b1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPackageImpl.a f49400b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KPackageImpl f49401f0;

    public b1(KPackageImpl.a aVar, KPackageImpl kPackageImpl) {
        this.f49400b = aVar;
        this.f49401f0 = kPackageImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPackageImpl.a.p(this.f49400b, this.f49401f0);
    }
}
