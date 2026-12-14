package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class l implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberDeserializer f52136b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ProtoBuf.Property f52137f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final DeserializedPropertyDescriptor f52138g0;

    public l(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        this.f52136b = memberDeserializer;
        this.f52137f0 = property;
        this.f52138g0 = deserializedPropertyDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.y(this.f52136b, this.f52137f0, this.f52138g0);
    }
}
