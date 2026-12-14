package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class f implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberDeserializer f52115b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ProtoBuf.Property f52116f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final DeserializedPropertyDescriptor f52117g0;

    public f(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        this.f52115b = memberDeserializer;
        this.f52116f0 = property;
        this.f52117g0 = deserializedPropertyDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.x(this.f52115b, this.f52116f0, this.f52117g0);
    }
}
