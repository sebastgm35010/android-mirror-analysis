package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class d0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedMemberScope.OptimizedImplementation f52083b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final DeserializedMemberScope f52084f0;

    public d0(DeserializedMemberScope.OptimizedImplementation optimizedImplementation, DeserializedMemberScope deserializedMemberScope) {
        this.f52083b = optimizedImplementation;
        this.f52084f0 = deserializedMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedMemberScope.OptimizedImplementation.u(this.f52083b, this.f52084f0);
    }
}
