package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedPackageFragmentImpl f51995b;

    public c(DeserializedPackageFragmentImpl deserializedPackageFragmentImpl) {
        this.f51995b = deserializedPackageFragmentImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DeserializedPackageFragmentImpl.J0(this.f51995b, (ClassId) obj);
    }
}
