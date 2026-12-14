package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassDeserializer f51990b;

    public b(ClassDeserializer classDeserializer) {
        this.f51990b = classDeserializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ClassDeserializer.c(this.f51990b, (ClassDeserializer.a) obj);
    }
}
