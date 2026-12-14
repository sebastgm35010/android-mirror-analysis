package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrimitiveType f49609b;

    public d(PrimitiveType primitiveType) {
        this.f49609b = primitiveType;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return PrimitiveType.j(this.f49609b);
    }
}
