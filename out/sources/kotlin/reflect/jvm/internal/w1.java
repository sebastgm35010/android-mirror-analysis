package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class w1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KTypeParameterImpl f52578b;

    public w1(KTypeParameterImpl kTypeParameterImpl) {
        this.f52578b = kTypeParameterImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KTypeParameterImpl.f(this.f52578b);
    }
}
