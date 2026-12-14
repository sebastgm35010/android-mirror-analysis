package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedClassDescriptor.DeserializedClassMemberScope f52090b;

    public i(DeserializedClassDescriptor.DeserializedClassMemberScope deserializedClassMemberScope) {
        this.f52090b = deserializedClassMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedClassDescriptor.DeserializedClassMemberScope.J(this.f52090b);
    }
}
