package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractSignatureParts f50584b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TypeSystemContext f50585f0;

    public c(AbstractSignatureParts abstractSignatureParts, TypeSystemContext typeSystemContext) {
        this.f50584b = abstractSignatureParts;
        this.f50585f0 = typeSystemContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractSignatureParts.I(this.f50584b, this.f50585f0, (AbstractSignatureParts.a) obj);
    }
}
