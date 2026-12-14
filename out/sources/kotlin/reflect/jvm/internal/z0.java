package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class z0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPackageImpl f52586b;

    public z0(KPackageImpl kPackageImpl) {
        this.f52586b = kPackageImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPackageImpl.a.m(this.f52586b);
    }
}
