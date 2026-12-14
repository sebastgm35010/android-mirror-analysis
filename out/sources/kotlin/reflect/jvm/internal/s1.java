package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class s1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KTypeImpl f52563b;

    public s1(KTypeImpl kTypeImpl) {
        this.f52563b = kTypeImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KTypeImpl.m(this.f52563b);
    }
}
