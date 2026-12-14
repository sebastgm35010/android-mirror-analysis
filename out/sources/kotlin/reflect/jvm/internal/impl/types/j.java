package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractTypeConstructor.a f52379b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final AbstractTypeConstructor f52380f0;

    public j(AbstractTypeConstructor.a aVar, AbstractTypeConstructor abstractTypeConstructor) {
        this.f52379b = aVar;
        this.f52380f0 = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return AbstractTypeConstructor.a.i(this.f52379b, this.f52380f0);
    }
}
