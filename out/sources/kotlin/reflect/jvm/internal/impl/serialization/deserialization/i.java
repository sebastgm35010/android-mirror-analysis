package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberDeserializer f52124b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final MessageLite f52125f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final AnnotatedCallableKind f52126g0;

    public i(MemberDeserializer memberDeserializer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        this.f52124b = memberDeserializer;
        this.f52125f0 = messageLite;
        this.f52126g0 = annotatedCallableKind;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.p(this.f52124b, this.f52125f0, this.f52126g0);
    }
}
