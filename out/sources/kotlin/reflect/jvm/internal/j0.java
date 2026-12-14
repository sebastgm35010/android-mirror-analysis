package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class j0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClassImpl.Data f52530b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KClassImpl f52531f0;

    public j0(KClassImpl.Data data, KClassImpl kClassImpl) {
        this.f52530b = data;
        this.f52531f0 = kClassImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.T(this.f52530b, this.f52531f0);
    }
}
