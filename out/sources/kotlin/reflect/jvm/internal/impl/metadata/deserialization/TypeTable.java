package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nTypeTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeTable.kt\norg/jetbrains/kotlin/metadata/deserialization/TypeTable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1567#2:37\n1598#2,4:38\n*S KotlinDebug\n*F\n+ 1 TypeTable.kt\norg/jetbrains/kotlin/metadata/deserialization/TypeTable\n*L\n26#1:37\n26#1:38,4\n*E\n"})
public final class TypeTable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f51268a;

    public TypeTable(ProtoBuf.TypeTable typeTable) {
        Intrinsics.j(typeTable, "typeTable");
        List listY = typeTable.y();
        if (typeTable.z()) {
            int iV = typeTable.v();
            List listY2 = typeTable.y();
            Intrinsics.i(listY2, "getTypeList(...)");
            List list = listY2;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            int i7 = 0;
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                ProtoBuf.Type typeBuild = (ProtoBuf.Type) obj;
                if (i7 >= iV) {
                    typeBuild = typeBuild.toBuilder().F(true).build();
                }
                arrayList.add(typeBuild);
                i7 = i8;
            }
            listY = arrayList;
        }
        Intrinsics.i(listY, "run(...)");
        this.f51268a = listY;
    }

    public final ProtoBuf.Type a(int i7) {
        return (ProtoBuf.Type) this.f51268a.get(i7);
    }
}
