package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJvmProtoBufUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmProtoBufUtil.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmProtoBufUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1557#2:142\n1628#2,3:143\n1557#2:146\n1628#2,3:147\n1557#2:150\n1628#2,3:151\n1#3:154\n*S KotlinDebug\n*F\n+ 1 JvmProtoBufUtil.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmProtoBufUtil\n*L\n79#1:142\n79#1:143,3\n81#1:146\n81#1:147,3\n103#1:150\n103#1:151,3\n*E\n"})
public final class JvmProtoBufUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JvmProtoBufUtil f51383a = new JvmProtoBufUtil();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExtensionRegistryLite f51384b;

    static {
        ExtensionRegistryLite extensionRegistryLiteD = ExtensionRegistryLite.d();
        JvmProtoBuf.a(extensionRegistryLiteD);
        Intrinsics.i(extensionRegistryLiteD, "apply(...)");
        f51384b = extensionRegistryLiteD;
    }

    private JvmProtoBufUtil() {
    }

    public static /* synthetic */ JvmMemberSignature.Field d(JvmProtoBufUtil jvmProtoBufUtil, ProtoBuf.Property property, NameResolver nameResolver, TypeTable typeTable, boolean z6, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            z6 = true;
        }
        return jvmProtoBufUtil.c(property, nameResolver, typeTable, z6);
    }

    public static final boolean f(ProtoBuf.Property proto) {
        Intrinsics.j(proto, "proto");
        Flags.BooleanFlagField booleanFlagFieldA = JvmFlags.f51361a.a();
        Object objS = proto.s(JvmProtoBuf.f51276e);
        Intrinsics.i(objS, "getExtension(...)");
        Boolean boolD = booleanFlagFieldA.d(((Number) objS).intValue());
        Intrinsics.i(boolD, "get(...)");
        return boolD.booleanValue();
    }

    private final String g(ProtoBuf.Type type, NameResolver nameResolver) {
        if (type.j0()) {
            return ClassMapperLite.b(nameResolver.a(type.U()));
        }
        return null;
    }

    public static final Pair h(byte[] bytes, String[] strings) {
        Intrinsics.j(bytes, "bytes");
        Intrinsics.j(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair(f51383a.k(byteArrayInputStream, strings), ProtoBuf.Class.u1(byteArrayInputStream, f51384b));
    }

    public static final Pair i(String[] data, String[] strings) {
        Intrinsics.j(data, "data");
        Intrinsics.j(strings, "strings");
        byte[] bArrE = BitEncoding.e(data);
        Intrinsics.i(bArrE, "decodeBytes(...)");
        return h(bArrE, strings);
    }

    public static final Pair j(String[] data, String[] strings) {
        Intrinsics.j(data, "data");
        Intrinsics.j(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(BitEncoding.e(data));
        return new Pair(f51383a.k(byteArrayInputStream, strings), ProtoBuf.Function.C0(byteArrayInputStream, f51384b));
    }

    private final JvmNameResolver k(InputStream inputStream, String[] strArr) {
        JvmProtoBuf.StringTableTypes stringTableTypesB = JvmProtoBuf.StringTableTypes.B(inputStream, f51384b);
        Intrinsics.i(stringTableTypesB, "parseDelimitedFrom(...)");
        return new JvmNameResolver(stringTableTypesB, strArr);
    }

    public static final Pair l(byte[] bytes, String[] strings) {
        Intrinsics.j(bytes, "bytes");
        Intrinsics.j(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair(f51383a.k(byteArrayInputStream, strings), ProtoBuf.Package.b0(byteArrayInputStream, f51384b));
    }

    public static final Pair m(String[] data, String[] strings) {
        Intrinsics.j(data, "data");
        Intrinsics.j(strings, "strings");
        byte[] bArrE = BitEncoding.e(data);
        Intrinsics.i(bArrE, "decodeBytes(...)");
        return l(bArrE, strings);
    }

    public final ExtensionRegistryLite a() {
        return f51384b;
    }

    public final JvmMemberSignature.Method b(ProtoBuf.Constructor proto, NameResolver nameResolver, TypeTable typeTable) {
        String strP0;
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension constructorSignature = JvmProtoBuf.f51272a;
        Intrinsics.i(constructorSignature, "constructorSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) ProtoBufUtilKt.a(proto, constructorSignature);
        String string = (jvmMethodSignature == null || !jvmMethodSignature.x()) ? "<init>" : nameResolver.getString(jvmMethodSignature.v());
        if (jvmMethodSignature == null || !jvmMethodSignature.w()) {
            List listK = proto.K();
            Intrinsics.i(listK, "getValueParameterList(...)");
            List<ProtoBuf.ValueParameter> list = listK;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            for (ProtoBuf.ValueParameter valueParameter : list) {
                JvmProtoBufUtil jvmProtoBufUtil = f51383a;
                Intrinsics.g(valueParameter);
                String strG = jvmProtoBufUtil.g(ProtoTypeTableUtilKt.q(valueParameter, typeTable), nameResolver);
                if (strG == null) {
                    return null;
                }
                arrayList.add(strG);
            }
            strP0 = CollectionsKt___CollectionsKt.p0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strP0 = nameResolver.getString(jvmMethodSignature.u());
        }
        return new JvmMemberSignature.Method(string, strP0);
    }

    public final JvmMemberSignature.Field c(ProtoBuf.Property proto, NameResolver nameResolver, TypeTable typeTable, boolean z6) {
        String strG;
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension propertySignature = JvmProtoBuf.f51275d;
        Intrinsics.i(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        JvmProtoBuf.JvmFieldSignature jvmFieldSignatureY = jvmPropertySignature.D() ? jvmPropertySignature.y() : null;
        if (jvmFieldSignatureY == null && z6) {
            return null;
        }
        int iA0 = (jvmFieldSignatureY == null || !jvmFieldSignatureY.x()) ? proto.a0() : jvmFieldSignatureY.v();
        if (jvmFieldSignatureY == null || !jvmFieldSignatureY.w()) {
            strG = g(ProtoTypeTableUtilKt.n(proto, typeTable), nameResolver);
            if (strG == null) {
                return null;
            }
        } else {
            strG = nameResolver.getString(jvmFieldSignatureY.u());
        }
        return new JvmMemberSignature.Field(nameResolver.getString(iA0), strG);
    }

    public final JvmMemberSignature.Method e(ProtoBuf.Function proto, NameResolver nameResolver, TypeTable typeTable) {
        String string;
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension methodSignature = JvmProtoBuf.f51273b;
        Intrinsics.i(methodSignature, "methodSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) ProtoBufUtilKt.a(proto, methodSignature);
        int iB0 = (jvmMethodSignature == null || !jvmMethodSignature.x()) ? proto.b0() : jvmMethodSignature.v();
        if (jvmMethodSignature == null || !jvmMethodSignature.w()) {
            List listO = f.o(ProtoTypeTableUtilKt.k(proto, typeTable));
            List listN0 = proto.n0();
            Intrinsics.i(listN0, "getValueParameterList(...)");
            List<ProtoBuf.ValueParameter> list = listN0;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            for (ProtoBuf.ValueParameter valueParameter : list) {
                Intrinsics.g(valueParameter);
                arrayList.add(ProtoTypeTableUtilKt.q(valueParameter, typeTable));
            }
            List listA0 = CollectionsKt___CollectionsKt.A0(listO, arrayList);
            ArrayList arrayList2 = new ArrayList(g.v(listA0, 10));
            Iterator it = listA0.iterator();
            while (it.hasNext()) {
                String strG = f51383a.g((ProtoBuf.Type) it.next(), nameResolver);
                if (strG == null) {
                    return null;
                }
                arrayList2.add(strG);
            }
            String strG2 = g(ProtoTypeTableUtilKt.m(proto, typeTable), nameResolver);
            if (strG2 == null) {
                return null;
            }
            string = CollectionsKt___CollectionsKt.p0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strG2;
        } else {
            string = nameResolver.getString(jvmMethodSignature.u());
        }
        return new JvmMemberSignature.Method(nameResolver.getString(iB0), string);
    }
}
