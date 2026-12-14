package com.google.android.libraries.navigation.internal.yc;

import com.mapbox.search.result.SearchAddress;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class jy {
    public static int a(int i7) {
        if (i7 < 3) {
            bo.d(i7, "expectedSize");
            return i7 + 1;
        }
        if (i7 < 1073741824) {
            return (int) Math.ceil(((double) i7) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static ez b(Map map) {
        if (map instanceof ej) {
            return (ej) map;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return lw.f40155b;
        }
        Map.Entry entry = (Map.Entry) it.next();
        Enum r6 = (Enum) entry.getKey();
        Object value = entry.getValue();
        bo.a(r6, value);
        EnumMap enumMap = new EnumMap(Collections.singletonMap(r6, value));
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            Enum r7 = (Enum) entry2.getKey();
            Object value2 = entry2.getValue();
            bo.a(r7, value2);
            enumMap.put(r7, value2);
        }
        int size = enumMap.size();
        if (size == 0) {
            return lw.f40155b;
        }
        if (size != 1) {
            return new ej(enumMap);
        }
        Map.Entry entry3 = (Map.Entry) go.e(enumMap.entrySet());
        return ez.k((Enum) entry3.getKey(), entry3.getValue());
    }

    public static ez c(Iterator it, com.google.android.libraries.navigation.internal.ya.aa aaVar, ev evVar) {
        while (it.hasNext()) {
            Object next = it.next();
            evVar.e(aaVar.a(next), next);
        }
        try {
            return evVar.d();
        } catch (IllegalArgumentException e7) {
            throw new IllegalArgumentException(String.valueOf(e7.getMessage()).concat(". To index multiple values under a key, use Multimaps.index."));
        }
    }

    static Object d(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    public static Object e(Map map, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static Object f(Map map, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static String g(Map map) {
        StringBuilder sbA = bp.a(map.size());
        sbA.append('{');
        boolean z6 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z6) {
                sbA.append(SearchAddress.SEPARATOR);
            }
            sbA.append(entry.getKey());
            sbA.append('=');
            sbA.append(entry.getValue());
            z6 = false;
        }
        sbA.append('}');
        return sbA.toString();
    }

    public static EnumMap h(Class cls) {
        return new EnumMap(cls);
    }

    static Iterator i(Set set, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        return new jl(set.iterator(), aaVar);
    }

    static Map.Entry j(Map.Entry entry) {
        com.google.android.libraries.navigation.internal.ya.ar.q(entry);
        return new jm(entry);
    }

    public static boolean k(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    static boolean l(Map map, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
