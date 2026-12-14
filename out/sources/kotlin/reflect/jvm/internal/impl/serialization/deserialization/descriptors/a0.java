package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
class a0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializedMemberScope.OptimizedImplementation f52076b;

    public a0(DeserializedMemberScope.OptimizedImplementation optimizedImplementation) {
        this.f52076b = optimizedImplementation;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DeserializedMemberScope.OptimizedImplementation.s(this.f52076b, (Name) obj);
    }
}
