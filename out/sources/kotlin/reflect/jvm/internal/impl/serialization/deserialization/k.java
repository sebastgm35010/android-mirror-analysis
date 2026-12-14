package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class k implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberDeserializer f52133b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ProtoBuf.Property f52134f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final DeserializedPropertyDescriptor f52135g0;

    public k(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        this.f52133b = memberDeserializer;
        this.f52134f0 = property;
        this.f52135g0 = deserializedPropertyDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.w(this.f52133b, this.f52134f0, this.f52135g0);
    }
}
