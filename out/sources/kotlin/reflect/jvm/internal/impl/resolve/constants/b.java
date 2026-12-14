package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntegerLiteralTypeConstructor f51753b;

    public b(IntegerLiteralTypeConstructor integerLiteralTypeConstructor) {
        this.f51753b = integerLiteralTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return IntegerLiteralTypeConstructor.n(this.f51753b);
    }
}
