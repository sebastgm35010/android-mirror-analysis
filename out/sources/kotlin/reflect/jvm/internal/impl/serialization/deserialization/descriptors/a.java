package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedClassDescriptor f52075b;

    public a(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.f52075b = deserializedClassDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedClassDescriptor.g1(this.f52075b);
    }
}
