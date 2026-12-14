package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes7.dex */
public interface AnnotationLoader<A> {
    List a(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind, int i7, ProtoBuf.ValueParameter valueParameter);

    List b(ProtoContainer.Class r6);

    List c(ProtoContainer protoContainer, ProtoBuf.EnumEntry enumEntry);

    List d(ProtoBuf.TypeParameter typeParameter, NameResolver nameResolver);

    List f(ProtoContainer protoContainer, ProtoBuf.Property property);

    List g(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind);

    List h(ProtoBuf.Type type, NameResolver nameResolver);

    List i(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind);

    Object k(ProtoBuf.Annotation annotation, NameResolver nameResolver);

    List l(ProtoContainer protoContainer, ProtoBuf.Property property);
}
