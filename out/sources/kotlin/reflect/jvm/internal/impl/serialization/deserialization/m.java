package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class m implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeDeserializer f52139b;

    public m(TypeDeserializer typeDeserializer) {
        this.f52139b = typeDeserializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeDeserializer.f(this.f52139b, ((Number) obj).intValue());
    }
}
