package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public final class DeserializationHelpersKt {
    public static final JvmMetadataVersion a(DeserializationConfiguration deserializationConfiguration) {
        Intrinsics.j(deserializationConfiguration, "<this>");
        BinaryVersion binaryVersionA = deserializationConfiguration.a();
        JvmMetadataVersion jvmMetadataVersion = binaryVersionA instanceof JvmMetadataVersion ? (JvmMetadataVersion) binaryVersionA : null;
        return jvmMetadataVersion == null ? JvmMetadataVersion.f51370i : jvmMetadataVersion;
    }
}
