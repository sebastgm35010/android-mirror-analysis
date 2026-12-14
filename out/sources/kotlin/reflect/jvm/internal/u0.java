package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class u0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KFunctionImpl f52569b;

    public u0(KFunctionImpl kFunctionImpl) {
        this.f52569b = kFunctionImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KFunctionImpl.c0(this.f52569b);
    }
}
