package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class n implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeDeserializer f52140b;

    public n(TypeDeserializer typeDeserializer) {
        this.f52140b = typeDeserializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeDeserializer.v(this.f52140b, ((Number) obj).intValue());
    }
}
