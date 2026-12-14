package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class t extends s {
    public static Map i() {
        n nVar = n.f48922b;
        Intrinsics.h(nVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return nVar;
    }

    public static Object j(Map map, Object obj) {
        Intrinsics.j(map, "<this>");
        return r.a(map, obj);
    }

    public static HashMap k(Pair... pairs) {
        Intrinsics.j(pairs, "pairs");
        HashMap map = new HashMap(s.e(pairs.length));
        r(map, pairs);
        return map;
    }

    public static Map l(Pair... pairs) {
        Intrinsics.j(pairs, "pairs");
        return pairs.length > 0 ? x(pairs, new LinkedHashMap(s.e(pairs.length))) : i();
    }

    public static Map m(Pair... pairs) {
        Intrinsics.j(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(s.e(pairs.length));
        r(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static final Map n(Map map) {
        Intrinsics.j(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : s.g(map);
        }
        return i();
    }

    public static Map o(Map map, Map map2) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static void p(Map map, Iterable pairs) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), pair.getSecond());
        }
    }

    public static final void q(Map map, Sequence pairs) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(pairs, "pairs");
        Iterator it = pairs.getF52632a();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), pair.getSecond());
        }
    }

    public static final void r(Map map, Pair[] pairs) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(pairs, "pairs");
        for (Pair pair : pairs) {
            map.put(pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), pair.getSecond());
        }
    }

    public static Map s(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return n(t(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return i();
        }
        if (size != 1) {
            return t(iterable, new LinkedHashMap(s.e(collection.size())));
        }
        return s.f((Pair) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
    }

    public static final Map t(Iterable iterable, Map destination) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(destination, "destination");
        p(destination, iterable);
        return destination;
    }

    public static Map u(Map map) {
        Intrinsics.j(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? y(map) : s.g(map);
        }
        return i();
    }

    public static Map v(Sequence sequence) {
        Intrinsics.j(sequence, "<this>");
        return n(w(sequence, new LinkedHashMap()));
    }

    public static final Map w(Sequence sequence, Map destination) {
        Intrinsics.j(sequence, "<this>");
        Intrinsics.j(destination, "destination");
        q(destination, sequence);
        return destination;
    }

    public static final Map x(Pair[] pairArr, Map destination) {
        Intrinsics.j(pairArr, "<this>");
        Intrinsics.j(destination, "destination");
        r(destination, pairArr);
        return destination;
    }

    public static Map y(Map map) {
        Intrinsics.j(map, "<this>");
        return new LinkedHashMap(map);
    }
}
