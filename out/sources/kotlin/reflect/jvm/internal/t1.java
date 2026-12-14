package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class t1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KTypeImpl f52566b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Function0 f52567f0;

    public t1(KTypeImpl kTypeImpl, Function0 function0) {
        this.f52566b = kTypeImpl;
        this.f52567f0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KTypeImpl.e(this.f52566b, this.f52567f0);
    }
}
