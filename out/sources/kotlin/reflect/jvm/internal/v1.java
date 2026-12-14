package kotlin.reflect.jvm.internal;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class v1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KTypeImpl f52573b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f52574f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Lazy f52575g0;

    public v1(KTypeImpl kTypeImpl, int i7, Lazy lazy) {
        this.f52573b = kTypeImpl;
        this.f52574f0 = i7;
        this.f52575g0 = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KTypeImpl.k(this.f52573b, this.f52574f0, this.f52575g0);
    }
}
