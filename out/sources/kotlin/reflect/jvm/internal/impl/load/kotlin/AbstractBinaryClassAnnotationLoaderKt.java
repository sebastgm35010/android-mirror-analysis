package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes7.dex */
public final class AbstractBinaryClassAnnotationLoaderKt {
    public static final MemberSignature a(ProtoBuf.Property proto, NameResolver nameResolver, TypeTable typeTable, boolean z6, boolean z7, boolean z8) {
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension propertySignature = JvmProtoBuf.f51275d;
        Intrinsics.i(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        if (z6) {
            JvmMemberSignature.Field fieldC = JvmProtoBufUtil.f51383a.c(proto, nameResolver, typeTable, z8);
            if (fieldC == null) {
                return null;
            }
            return MemberSignature.f50718b.b(fieldC);
        }
        if (!z7 || !jvmPropertySignature.G()) {
            return null;
        }
        MemberSignature.Companion companion = MemberSignature.f50718b;
        JvmProtoBuf.JvmMethodSignature jvmMethodSignatureB = jvmPropertySignature.B();
        Intrinsics.i(jvmMethodSignatureB, "getSyntheticMethod(...)");
        return companion.c(nameResolver, jvmMethodSignatureB);
    }

    public static /* synthetic */ MemberSignature b(ProtoBuf.Property property, NameResolver nameResolver, TypeTable typeTable, boolean z6, boolean z7, boolean z8, int i7, Object obj) {
        boolean z9 = (i7 & 8) != 0 ? false : z6;
        boolean z10 = (i7 & 16) != 0 ? false : z7;
        if ((i7 & 32) != 0) {
            z8 = true;
        }
        return a(property, nameResolver, typeTable, z9, z10, z8);
    }
}
