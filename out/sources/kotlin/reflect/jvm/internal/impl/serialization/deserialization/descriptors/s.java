package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class s implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedMemberScope.b f52102b;

    public s(DeserializedMemberScope.b bVar) {
        this.f52102b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedMemberScope.b.r(this.f52102b);
    }
}
