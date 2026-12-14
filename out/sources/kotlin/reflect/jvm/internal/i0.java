package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class i0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClassImpl.Data f49479b;

    public i0(KClassImpl.Data data) {
        this.f49479b = data;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.S(this.f49479b);
    }
}
