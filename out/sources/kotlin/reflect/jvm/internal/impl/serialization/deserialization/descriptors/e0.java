package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class e0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedTypeParameterDescriptor f52086b;

    public e0(DeserializedTypeParameterDescriptor deserializedTypeParameterDescriptor) {
        this.f52086b = deserializedTypeParameterDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedTypeParameterDescriptor.I0(this.f52086b);
    }
}
