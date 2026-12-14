package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class c0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedMemberScope.OptimizedImplementation f52080b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final DeserializedMemberScope f52081f0;

    public c0(DeserializedMemberScope.OptimizedImplementation optimizedImplementation, DeserializedMemberScope deserializedMemberScope) {
        this.f52080b = optimizedImplementation;
        this.f52081f0 = deserializedMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedMemberScope.OptimizedImplementation.p(this.f52080b, this.f52081f0);
    }
}
