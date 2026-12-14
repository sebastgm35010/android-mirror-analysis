package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class y implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KClassImpl.Data f52582b;

    public y(KClassImpl.Data data) {
        this.f52582b = data;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.y(this.f52582b);
    }
}
