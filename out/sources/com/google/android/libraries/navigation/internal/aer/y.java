package com.google.android.libraries.navigation.internal.aer;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.ya.ah f18468a = com.google.android.libraries.navigation.internal.ya.ah.e(',');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f18469b = new y(l.f18450a, false, new y(new k(), true, new y()));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f18470c;

    private y() {
        this.f18470c = new LinkedHashMap(0);
    }

    private y(w wVar, boolean z6, y yVar) {
        String strA = wVar.a();
        com.google.android.libraries.navigation.internal.ya.ar.b(!strA.contains(","), "Comma is currently not allowed in message encoding");
        int size = yVar.f18470c.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(yVar.f18470c.containsKey(wVar.a()) ? size : size + 1);
        for (x xVar : yVar.f18470c.values()) {
            String strA2 = xVar.f18466a.a();
            if (!strA2.equals(strA)) {
                linkedHashMap.put(strA2, new x(xVar.f18466a, xVar.f18467b));
            }
        }
        linkedHashMap.put(strA, new x(wVar, z6));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.f18470c = mapUnmodifiableMap;
        com.google.android.libraries.navigation.internal.ya.ah ahVar = f18468a;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((x) entry.getValue()).f18467b) {
                hashSet.add((String) entry.getKey());
            }
        }
        ahVar.f(Collections.unmodifiableSet(hashSet));
        Charset.forName(C.ASCII_NAME);
    }
}
