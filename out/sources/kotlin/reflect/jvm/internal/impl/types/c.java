package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractTypeConstructor f52305b;

    public c(AbstractTypeConstructor abstractTypeConstructor) {
        this.f52305b = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return AbstractTypeConstructor.A(this.f52305b);
    }
}
