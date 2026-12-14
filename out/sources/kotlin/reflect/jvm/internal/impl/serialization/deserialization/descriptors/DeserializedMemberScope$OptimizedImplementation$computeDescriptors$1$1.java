package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

/* JADX INFO: loaded from: classes7.dex */
public final class DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Parser f52042b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    final /* synthetic */ ByteArrayInputStream f52043f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    final /* synthetic */ DeserializedMemberScope f52044g0;

    public DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1(Parser parser, ByteArrayInputStream byteArrayInputStream, DeserializedMemberScope deserializedMemberScope) {
        this.f52042b = parser;
        this.f52043f0 = byteArrayInputStream;
        this.f52044g0 = deserializedMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MessageLite invoke() {
        return (MessageLite) this.f52042b.a(this.f52043f0, this.f52044g0.s().c().k());
    }
}
