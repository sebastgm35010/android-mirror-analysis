package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class p1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPropertyImpl.Getter f52552b;

    public p1(KPropertyImpl.Getter getter) {
        this.f52552b = getter;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPropertyImpl.Getter.Y(this.f52552b);
    }
}
