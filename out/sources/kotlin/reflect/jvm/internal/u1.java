package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class u1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KTypeImpl f52570b;

    public u1(KTypeImpl kTypeImpl) {
        this.f52570b = kTypeImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KTypeImpl.h(this.f52570b);
    }
}
