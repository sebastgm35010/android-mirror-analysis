package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberDeserializer f52118b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final MessageLite f52119f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final AnnotatedCallableKind f52120g0;

    public g(MemberDeserializer memberDeserializer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        this.f52118b = memberDeserializer;
        this.f52119f0 = messageLite;
        this.f52120g0 = annotatedCallableKind;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.k(this.f52118b, this.f52119f0, this.f52120g0);
    }
}
