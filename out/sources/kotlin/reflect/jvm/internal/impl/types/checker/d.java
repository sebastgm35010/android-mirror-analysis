package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NewCapturedTypeConstructor f52339b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KotlinTypeRefiner f52340f0;

    public d(NewCapturedTypeConstructor newCapturedTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f52339b = newCapturedTypeConstructor;
        this.f52340f0 = kotlinTypeRefiner;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return NewCapturedTypeConstructor.r(this.f52339b, this.f52340f0);
    }
}
