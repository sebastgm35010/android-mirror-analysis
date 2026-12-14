package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class x implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedMemberScope.b f52107b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final DeserializedMemberScope f52108f0;

    public x(DeserializedMemberScope.b bVar, DeserializedMemberScope deserializedMemberScope) {
        this.f52107b = bVar;
        this.f52108f0 = deserializedMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedMemberScope.b.D(this.f52107b, this.f52108f0);
    }
}
