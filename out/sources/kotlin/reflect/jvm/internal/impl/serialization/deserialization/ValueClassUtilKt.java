package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nValueClassUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassUtil.kt\norg/jetbrains/kotlin/serialization/deserialization/ValueClassUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1557#2:47\n1628#2,3:48\n1557#2:51\n1628#2,3:52\n1557#2:55\n1628#2,3:56\n*S KotlinDebug\n*F\n+ 1 ValueClassUtil.kt\norg/jetbrains/kotlin/serialization/deserialization/ValueClassUtilKt\n*L\n25#1:47\n25#1:48,3\n29#1:51\n29#1:52,3\n32#1:55\n32#1:56,3\n*E\n"})
public final class ValueClassUtilKt {
    public static final ValueClassRepresentation a(ProtoBuf.Class r6, NameResolver nameResolver, TypeTable typeTable, Function1 typeDeserializer, Function1 typeOfPublicProperty) {
        SimpleTypeMarker simpleTypeMarker;
        List listP0;
        Intrinsics.j(r6, "<this>");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        Intrinsics.j(typeDeserializer, "typeDeserializer");
        Intrinsics.j(typeOfPublicProperty, "typeOfPublicProperty");
        if (r6.J0() <= 0) {
            if (!r6.l1()) {
                return null;
            }
            Name nameB = NameResolverUtilKt.b(nameResolver, r6.G0());
            ProtoBuf.Type typeI = ProtoTypeTableUtilKt.i(r6, typeTable);
            if ((typeI != null && (simpleTypeMarker = (SimpleTypeMarker) typeDeserializer.invoke(typeI)) != null) || (simpleTypeMarker = (SimpleTypeMarker) typeOfPublicProperty.invoke(nameB)) != null) {
                return new InlineClassRepresentation(nameB, simpleTypeMarker);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + NameResolverUtilKt.b(nameResolver, r6.C0()) + " with property " + nameB).toString());
        }
        List listK0 = r6.K0();
        Intrinsics.i(listK0, "getMultiFieldValueClassUnderlyingNameList(...)");
        List<Integer> list = listK0;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (Integer num : list) {
            Intrinsics.g(num);
            arrayList.add(NameResolverUtilKt.b(nameResolver, num.intValue()));
        }
        Pair pairA = TuplesKt.a(Integer.valueOf(r6.N0()), Integer.valueOf(r6.M0()));
        if (Intrinsics.e(pairA, TuplesKt.a(Integer.valueOf(arrayList.size()), 0))) {
            List listO0 = r6.O0();
            Intrinsics.i(listO0, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            List<Integer> list2 = listO0;
            listP0 = new ArrayList(kotlin.collections.g.v(list2, 10));
            for (Integer num2 : list2) {
                Intrinsics.g(num2);
                listP0.add(typeTable.a(num2.intValue()));
            }
        } else {
            if (!Intrinsics.e(pairA, TuplesKt.a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + NameResolverUtilKt.b(nameResolver, r6.C0()) + " has illegal multi-field value class representation").toString());
            }
            listP0 = r6.P0();
        }
        Intrinsics.g(listP0);
        List list3 = listP0;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add(typeDeserializer.invoke(it.next()));
        }
        return new MultiFieldValueClassRepresentation(CollectionsKt___CollectionsKt.Z0(arrayList, arrayList2));
    }
}
