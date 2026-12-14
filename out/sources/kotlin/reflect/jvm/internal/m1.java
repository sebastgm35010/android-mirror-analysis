package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class m1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPropertyImpl f52543b;

    public m1(KPropertyImpl kPropertyImpl) {
        this.f52543b = kPropertyImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPropertyImpl.V(this.f52543b);
    }
}
