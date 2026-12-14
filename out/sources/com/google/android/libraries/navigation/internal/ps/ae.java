package com.google.android.libraries.navigation.internal.ps;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ae {
    public static void a(Object obj, com.google.android.libraries.navigation.internal.pb.f fVar, Map map) {
        if (fVar == null || fVar.f31053a.isEmpty()) {
            return;
        }
        com.google.android.libraries.navigation.internal.pb.d dVar = (com.google.android.libraries.navigation.internal.pb.d) fVar.f31053a.get(0);
        List arrayList = (List) map.get(dVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(dVar, arrayList);
        }
        arrayList.add(obj);
    }
}
