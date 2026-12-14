package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
class q implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f52144b = new q();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Integer.valueOf(TypeDeserializer.A((ProtoBuf.Type) obj));
    }
}
