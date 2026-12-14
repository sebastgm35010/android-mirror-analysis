package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberDeserializer f52112b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ProtoBuf.Property f52113f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final DeserializedPropertyDescriptor f52114g0;

    public e(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        this.f52112b = memberDeserializer;
        this.f52113f0 = property;
        this.f52114g0 = deserializedPropertyDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.v(this.f52112b, this.f52113f0, this.f52114g0);
    }
}
