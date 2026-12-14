package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
class o implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeDeserializer f52141b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ProtoBuf.Type f52142f0;

    public o(TypeDeserializer typeDeserializer, ProtoBuf.Type type) {
        this.f52141b = typeDeserializer;
        this.f52142f0 = type;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return TypeDeserializer.r(this.f52141b, this.f52142f0);
    }
}
