package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nprotoTypeTableUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 protoTypeTableUtil.kt\norg/jetbrains/kotlin/metadata/deserialization/ProtoTypeTableUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1#2:126\n1557#3:127\n1628#3,3:128\n1557#3:131\n1628#3,3:132\n1557#3:135\n1628#3,3:136\n1557#3:139\n1628#3,3:140\n1557#3:143\n1628#3,3:144\n*S KotlinDebug\n*F\n+ 1 protoTypeTableUtil.kt\norg/jetbrains/kotlin/metadata/deserialization/ProtoTypeTableUtilKt\n*L\n24#1:127\n24#1:128,3\n45#1:131\n45#1:132,3\n118#1:135\n118#1:136,3\n121#1:139\n121#1:140,3\n124#1:143\n124#1:144,3\n*E\n"})
public final class ProtoTypeTableUtilKt {
    public static final ProtoBuf.Type a(ProtoBuf.Type type, TypeTable typeTable) {
        Intrinsics.j(type, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (type.h0()) {
            return type.P();
        }
        if (type.i0()) {
            return typeTable.a(type.Q());
        }
        return null;
    }

    public static final List b(ProtoBuf.Class r6, TypeTable typeTable) {
        Intrinsics.j(r6, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        List listV0 = r6.v0();
        if (!(!listV0.isEmpty())) {
            listV0 = null;
        }
        if (listV0 == null) {
            List listU0 = r6.u0();
            Intrinsics.i(listU0, "getContextReceiverTypeIdList(...)");
            List<Integer> list = listU0;
            listV0 = new ArrayList(g.v(list, 10));
            for (Integer num : list) {
                Intrinsics.g(num);
                listV0.add(typeTable.a(num.intValue()));
            }
        }
        return listV0;
    }

    public static final List c(ProtoBuf.Function function, TypeTable typeTable) {
        Intrinsics.j(function, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        List listW = function.W();
        if (!(!listW.isEmpty())) {
            listW = null;
        }
        if (listW == null) {
            List listV = function.V();
            Intrinsics.i(listV, "getContextReceiverTypeIdList(...)");
            List<Integer> list = listV;
            listW = new ArrayList(g.v(list, 10));
            for (Integer num : list) {
                Intrinsics.g(num);
                listW.add(typeTable.a(num.intValue()));
            }
        }
        return listW;
    }

    public static final List d(ProtoBuf.Property property, TypeTable typeTable) {
        Intrinsics.j(property, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        List listV = property.V();
        if (!(!listV.isEmpty())) {
            listV = null;
        }
        if (listV == null) {
            List listU = property.U();
            Intrinsics.i(listU, "getContextReceiverTypeIdList(...)");
            List<Integer> list = listU;
            listV = new ArrayList(g.v(list, 10));
            for (Integer num : list) {
                Intrinsics.g(num);
                listV.add(typeTable.a(num.intValue()));
            }
        }
        return listV;
    }

    public static final ProtoBuf.Type e(ProtoBuf.TypeAlias typeAlias, TypeTable typeTable) {
        Intrinsics.j(typeAlias, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (typeAlias.b0()) {
            ProtoBuf.Type typeR = typeAlias.R();
            Intrinsics.i(typeR, "getExpandedType(...)");
            return typeR;
        }
        if (typeAlias.c0()) {
            return typeTable.a(typeAlias.S());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
    }

    public static final ProtoBuf.Type f(ProtoBuf.Type type, TypeTable typeTable) {
        Intrinsics.j(type, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (type.m0()) {
            return type.Z();
        }
        if (type.n0()) {
            return typeTable.a(type.a0());
        }
        return null;
    }

    public static final boolean g(ProtoBuf.Function function) {
        Intrinsics.j(function, "<this>");
        return function.t0() || function.u0();
    }

    public static final boolean h(ProtoBuf.Property property) {
        Intrinsics.j(property, "<this>");
        return property.q0() || property.r0();
    }

    public static final ProtoBuf.Type i(ProtoBuf.Class r6, TypeTable typeTable) {
        Intrinsics.j(r6, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (r6.m1()) {
            return r6.H0();
        }
        if (r6.n1()) {
            return typeTable.a(r6.I0());
        }
        return null;
    }

    public static final ProtoBuf.Type j(ProtoBuf.Type type, TypeTable typeTable) {
        Intrinsics.j(type, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (type.p0()) {
            return type.c0();
        }
        if (type.q0()) {
            return typeTable.a(type.d0());
        }
        return null;
    }

    public static final ProtoBuf.Type k(ProtoBuf.Function function, TypeTable typeTable) {
        Intrinsics.j(function, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (function.t0()) {
            return function.d0();
        }
        if (function.u0()) {
            return typeTable.a(function.e0());
        }
        return null;
    }

    public static final ProtoBuf.Type l(ProtoBuf.Property property, TypeTable typeTable) {
        Intrinsics.j(property, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (property.q0()) {
            return property.c0();
        }
        if (property.r0()) {
            return typeTable.a(property.d0());
        }
        return null;
    }

    public static final ProtoBuf.Type m(ProtoBuf.Function function, TypeTable typeTable) {
        Intrinsics.j(function, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (function.v0()) {
            ProtoBuf.Type typeF0 = function.f0();
            Intrinsics.i(typeF0, "getReturnType(...)");
            return typeF0;
        }
        if (function.w0()) {
            return typeTable.a(function.g0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
    }

    public static final ProtoBuf.Type n(ProtoBuf.Property property, TypeTable typeTable) {
        Intrinsics.j(property, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (property.s0()) {
            ProtoBuf.Type typeE0 = property.e0();
            Intrinsics.i(typeE0, "getReturnType(...)");
            return typeE0;
        }
        if (property.t0()) {
            return typeTable.a(property.f0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
    }

    public static final List o(ProtoBuf.Class r6, TypeTable typeTable) {
        Intrinsics.j(r6, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        List listY0 = r6.Y0();
        if (!(!listY0.isEmpty())) {
            listY0 = null;
        }
        if (listY0 == null) {
            List listX0 = r6.X0();
            Intrinsics.i(listX0, "getSupertypeIdList(...)");
            List<Integer> list = listX0;
            listY0 = new ArrayList(g.v(list, 10));
            for (Integer num : list) {
                Intrinsics.g(num);
                listY0.add(typeTable.a(num.intValue()));
            }
        }
        return listY0;
    }

    public static final ProtoBuf.Type p(ProtoBuf.Type.Argument argument, TypeTable typeTable) {
        Intrinsics.j(argument, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (argument.z()) {
            return argument.w();
        }
        if (argument.A()) {
            return typeTable.a(argument.x());
        }
        return null;
    }

    public static final ProtoBuf.Type q(ProtoBuf.ValueParameter valueParameter, TypeTable typeTable) {
        Intrinsics.j(valueParameter, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (valueParameter.Q()) {
            ProtoBuf.Type typeK = valueParameter.K();
            Intrinsics.i(typeK, "getType(...)");
            return typeK;
        }
        if (valueParameter.R()) {
            return typeTable.a(valueParameter.L());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
    }

    public static final ProtoBuf.Type r(ProtoBuf.TypeAlias typeAlias, TypeTable typeTable) {
        Intrinsics.j(typeAlias, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (typeAlias.f0()) {
            ProtoBuf.Type typeY = typeAlias.Y();
            Intrinsics.i(typeY, "getUnderlyingType(...)");
            return typeY;
        }
        if (typeAlias.g0()) {
            return typeTable.a(typeAlias.Z());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
    }

    public static final List s(ProtoBuf.TypeParameter typeParameter, TypeTable typeTable) {
        Intrinsics.j(typeParameter, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        List listQ = typeParameter.Q();
        if (!(!listQ.isEmpty())) {
            listQ = null;
        }
        if (listQ == null) {
            List listP = typeParameter.P();
            Intrinsics.i(listP, "getUpperBoundIdList(...)");
            List<Integer> list = listP;
            listQ = new ArrayList(g.v(list, 10));
            for (Integer num : list) {
                Intrinsics.g(num);
                listQ.add(typeTable.a(num.intValue()));
            }
        }
        return listQ;
    }

    public static final ProtoBuf.Type t(ProtoBuf.ValueParameter valueParameter, TypeTable typeTable) {
        Intrinsics.j(valueParameter, "<this>");
        Intrinsics.j(typeTable, "typeTable");
        if (valueParameter.S()) {
            return valueParameter.M();
        }
        if (valueParameter.T()) {
            return typeTable.a(valueParameter.N());
        }
        return null;
    }
}
