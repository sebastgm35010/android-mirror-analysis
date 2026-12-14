package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedClassDescriptor f52079b;

    public c(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.f52079b = deserializedClassDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedClassDescriptor.Q0(this.f52079b);
    }
}
