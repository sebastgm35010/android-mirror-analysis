package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
class k implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedClassDescriptor.b f52092b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final DeserializedClassDescriptor f52093f0;

    public k(DeserializedClassDescriptor.b bVar, DeserializedClassDescriptor deserializedClassDescriptor) {
        this.f52092b = bVar;
        this.f52093f0 = deserializedClassDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DeserializedClassDescriptor.b.f(this.f52092b, this.f52093f0, (Name) obj);
    }
}
