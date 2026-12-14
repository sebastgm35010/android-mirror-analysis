package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractTypeConstructor f52378b;

    public i(AbstractTypeConstructor abstractTypeConstructor) {
        this.f52378b = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeConstructor.G(this.f52378b, (KotlinType) obj);
    }
}
