package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NewCapturedTypeConstructor f52336b;

    public a(NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this.f52336b = newCapturedTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return NewCapturedTypeConstructor.g(this.f52336b);
    }
}
