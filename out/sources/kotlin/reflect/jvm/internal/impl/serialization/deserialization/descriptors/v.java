package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class v implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedMemberScope.b f52105b;

    public v(DeserializedMemberScope.b bVar) {
        this.f52105b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedMemberScope.b.E(this.f52105b);
    }
}
