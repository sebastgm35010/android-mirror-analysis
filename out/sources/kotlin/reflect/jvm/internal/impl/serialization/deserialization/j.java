package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberDeserializer f52127b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ProtoContainer f52128f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final MessageLite f52129g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final AnnotatedCallableKind f52130h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f52131i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final ProtoBuf.ValueParameter f52132j0;

    public j(MemberDeserializer memberDeserializer, ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind, int i7, ProtoBuf.ValueParameter valueParameter) {
        this.f52127b = memberDeserializer;
        this.f52128f0 = protoContainer;
        this.f52129g0 = messageLite;
        this.f52130h0 = annotatedCallableKind;
        this.f52131i0 = i7;
        this.f52132j0 = valueParameter;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.C(this.f52127b, this.f52128f0, this.f52129g0, this.f52130h0, this.f52131i0, this.f52132j0);
    }
}
