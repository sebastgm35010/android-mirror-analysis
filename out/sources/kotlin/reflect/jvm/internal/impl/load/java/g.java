package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Jsr305Settings f50316b;

    public g(Jsr305Settings jsr305Settings) {
        this.f50316b = jsr305Settings;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return Jsr305Settings.b(this.f50316b);
    }
}
