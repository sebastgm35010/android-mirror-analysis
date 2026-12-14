package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedPackageFragmentImpl f51996b;

    public d(DeserializedPackageFragmentImpl deserializedPackageFragmentImpl) {
        this.f51996b = deserializedPackageFragmentImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedPackageFragmentImpl.L0(this.f51996b);
    }
}
