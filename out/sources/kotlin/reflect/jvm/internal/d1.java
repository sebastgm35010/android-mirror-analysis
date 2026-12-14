package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class d1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPackageImpl f49462b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KPackageImpl.a f49463f0;

    public d1(KPackageImpl kPackageImpl, KPackageImpl.a aVar) {
        this.f49462b = kPackageImpl;
        this.f49463f0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPackageImpl.a.n(this.f49462b, this.f49463f0);
    }
}
