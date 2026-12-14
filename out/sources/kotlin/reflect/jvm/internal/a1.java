package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class a1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPackageImpl.a f49397b;

    public a1(KPackageImpl.a aVar) {
        this.f49397b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPackageImpl.a.q(this.f49397b);
    }
}
