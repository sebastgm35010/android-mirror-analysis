package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class s0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KFunctionImpl f52561b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f52562f0;

    public s0(KFunctionImpl kFunctionImpl, String str) {
        this.f52561b = kFunctionImpl;
        this.f52562f0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KFunctionImpl.d0(this.f52561b, this.f52562f0);
    }
}
