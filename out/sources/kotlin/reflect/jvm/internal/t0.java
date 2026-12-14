package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class t0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KFunctionImpl f52565b;

    public t0(KFunctionImpl kFunctionImpl) {
        this.f52565b = kFunctionImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KFunctionImpl.X(this.f52565b);
    }
}
