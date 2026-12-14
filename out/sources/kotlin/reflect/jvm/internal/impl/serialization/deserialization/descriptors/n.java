package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class n implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f52097b;

    public n(Function0 function0) {
        this.f52097b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedMemberScope.k(this.f52097b);
    }
}
