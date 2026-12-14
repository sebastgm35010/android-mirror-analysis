package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractSignatureParts f50578b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final AbstractSignatureParts.a f50579f0;

    public a(AbstractSignatureParts abstractSignatureParts, AbstractSignatureParts.a aVar) {
        this.f50578b = abstractSignatureParts;
        this.f50579f0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(AbstractSignatureParts.i(this.f50578b, this.f50579f0, obj));
    }
}
