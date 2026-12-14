package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractTypeConstructor f52345b;

    public e(AbstractTypeConstructor abstractTypeConstructor) {
        this.f52345b = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeConstructor.C(this.f52345b, (AbstractTypeConstructor.b) obj);
    }
}
