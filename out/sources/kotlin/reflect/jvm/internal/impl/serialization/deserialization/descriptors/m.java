package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
class m implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedClassDescriptor f52095b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ProtoBuf.EnumEntry f52096f0;

    public m(DeserializedClassDescriptor deserializedClassDescriptor, ProtoBuf.EnumEntry enumEntry) {
        this.f52095b = deserializedClassDescriptor;
        this.f52096f0 = enumEntry;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedClassDescriptor.b.g(this.f52095b, this.f52096f0);
    }
}
