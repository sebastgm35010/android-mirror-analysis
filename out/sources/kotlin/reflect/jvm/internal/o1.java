package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class o1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPropertyImpl.Getter f52549b;

    public o1(KPropertyImpl.Getter getter) {
        this.f52549b = getter;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPropertyImpl.Getter.Z(this.f52549b);
    }
}
