package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractTypeConstructor f52377b;

    public h(AbstractTypeConstructor abstractTypeConstructor) {
        this.f52377b = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeConstructor.F(this.f52377b, (TypeConstructor) obj);
    }
}
