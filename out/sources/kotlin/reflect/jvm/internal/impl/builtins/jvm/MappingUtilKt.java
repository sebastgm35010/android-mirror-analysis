package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nmappingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 mappingUtil.kt\norg/jetbrains/kotlin/builtins/jvm/MappingUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1557#2:25\n1628#2,3:26\n1557#2:29\n1628#2,3:30\n*S KotlinDebug\n*F\n+ 1 mappingUtil.kt\norg/jetbrains/kotlin/builtins/jvm/MappingUtilKt\n*L\n20#1:25\n20#1:26,3\n21#1:29\n21#1:30,3\n*E\n"})
public final class MappingUtilKt {
    public static final TypeConstructorSubstitution a(ClassDescriptor from, ClassDescriptor to) {
        Intrinsics.j(from, "from");
        Intrinsics.j(to, "to");
        from.q().size();
        to.q().size();
        TypeConstructorSubstitution.Companion companion = TypeConstructorSubstitution.f52271c;
        List listQ = from.q();
        Intrinsics.i(listQ, "getDeclaredTypeParameters(...)");
        List list = listQ;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeParameterDescriptor) it.next()).k());
        }
        List listQ2 = to.q();
        Intrinsics.i(listQ2, "getDeclaredTypeParameters(...)");
        List list2 = listQ2;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            SimpleType simpleTypeP = ((TypeParameterDescriptor) it2.next()).p();
            Intrinsics.i(simpleTypeP, "getDefaultType(...)");
            arrayList2.add(TypeUtilsKt.d(simpleTypeP));
        }
        return TypeConstructorSubstitution.Companion.e(companion, t.s(CollectionsKt___CollectionsKt.Z0(arrayList, arrayList2)), false, 2, null);
    }
}
