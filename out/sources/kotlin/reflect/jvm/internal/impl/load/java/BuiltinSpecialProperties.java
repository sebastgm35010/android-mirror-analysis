package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nBuiltinSpecialProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/BuiltinSpecialProperties\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,47:1\n1557#2:48\n1628#2,3:49\n1498#2:52\n1528#2,3:53\n1531#2,3:63\n1246#2,4:68\n1557#2:75\n1628#2,3:76\n381#3,7:56\n462#3:66\n412#3:67\n153#4,3:72\n*S KotlinDebug\n*F\n+ 1 BuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/BuiltinSpecialProperties\n*L\n28#1:48\n28#1:49,3\n29#1:52\n29#1:53,3\n29#1:63,3\n30#1:68,4\n39#1:75\n39#1:76,3\n29#1:56,7\n30#1:66\n30#1:67\n34#1:72,3\n*E\n"})
public final class BuiltinSpecialProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BuiltinSpecialProperties f50150a = new BuiltinSpecialProperties();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f50151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f50152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f50153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f50154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f50155f;

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.FqNames.f49582s;
        Pair pairA = TuplesKt.a(BuiltinSpecialPropertiesKt.d(fqNameUnsafe, "name"), StandardNames.f49532m);
        Pair pairA2 = TuplesKt.a(BuiltinSpecialPropertiesKt.d(fqNameUnsafe, "ordinal"), Name.m("ordinal"));
        Pair pairA3 = TuplesKt.a(BuiltinSpecialPropertiesKt.c(StandardNames.FqNames.X, "size"), Name.m("size"));
        FqName fqName = StandardNames.FqNames.f49549b0;
        Map mapL = t.l(pairA, pairA2, pairA3, TuplesKt.a(BuiltinSpecialPropertiesKt.c(fqName, "size"), Name.m("size")), TuplesKt.a(BuiltinSpecialPropertiesKt.d(StandardNames.FqNames.f49558g, "length"), Name.m("length")), TuplesKt.a(BuiltinSpecialPropertiesKt.c(fqName, "keys"), Name.m("keySet")), TuplesKt.a(BuiltinSpecialPropertiesKt.c(fqName, "values"), Name.m("values")), TuplesKt.a(BuiltinSpecialPropertiesKt.c(fqName, "entries"), Name.m("entrySet")));
        f50151b = mapL;
        Set<Map.Entry> setEntrySet = mapL.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(kotlin.collections.g.v(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((FqName) entry.getKey()).g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            Name name = (Name) pair.i();
            Object arrayList2 = linkedHashMap.get(name);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(name, arrayList2);
            }
            ((List) arrayList2).add((Name) pair.h());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(s.e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), CollectionsKt___CollectionsKt.Z((Iterable) entry2.getValue()));
        }
        f50152c = linkedHashMap2;
        Map map = f50151b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f49643a;
            FqNameUnsafe fqNameUnsafeJ = ((FqName) entry3.getKey()).e().j();
            Intrinsics.i(fqNameUnsafeJ, "toUnsafe(...)");
            ClassId classIdN = javaToKotlinClassMap.n(fqNameUnsafeJ);
            Intrinsics.g(classIdN);
            linkedHashSet.add(classIdN.a().c((Name) entry3.getValue()));
        }
        f50153d = linkedHashSet;
        Set setKeySet = f50151b.keySet();
        f50154e = setKeySet;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((FqName) it.next()).g());
        }
        f50155f = CollectionsKt___CollectionsKt.W0(arrayList3);
    }

    private BuiltinSpecialProperties() {
    }

    public final Map a() {
        return f50151b;
    }

    public final List b(Name name1) {
        Intrinsics.j(name1, "name1");
        List list = (List) f50152c.get(name1);
        return list == null ? kotlin.collections.f.k() : list;
    }

    public final Set c() {
        return f50154e;
    }

    public final Set d() {
        return f50155f;
    }
}
