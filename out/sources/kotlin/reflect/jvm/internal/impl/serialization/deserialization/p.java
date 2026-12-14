package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
class p implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeDeserializer f52143b;

    public p(TypeDeserializer typeDeserializer) {
        this.f52143b = typeDeserializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeDeserializer.z(this.f52143b, (ProtoBuf.Type) obj);
    }
}
