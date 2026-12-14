package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class r1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KPropertyImpl.Setter f52559b;

    public r1(KPropertyImpl.Setter setter) {
        this.f52559b = setter;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KPropertyImpl.Setter.Y(this.f52559b);
    }
}
