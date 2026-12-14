package com.google.android.libraries.navigation.internal.aej;

import com.google.android.libraries.navigation.internal.ael.c;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18175a;

    public a(Map map, Map map2) {
        if (!map.isEmpty()) {
            LinkedHashMap linkedHashMapB = c.b(((lw) map).f40157d + ((lw) map2).f40157d);
            linkedHashMapB.putAll(map2);
            for (Map.Entry entry : ((ez) map).entrySet()) {
                linkedHashMapB.put(((Class) entry.getKey()).getName(), entry.getValue());
            }
            map2 = Collections.unmodifiableMap(linkedHashMapB);
        }
        this.f18175a = map2;
    }
}
