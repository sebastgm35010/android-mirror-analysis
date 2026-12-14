package com.google.android.libraries.navigation.internal.yg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class ad extends ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f40317a;

    public ad(n nVar, n nVar2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e(linkedHashMap, nVar);
        e(linkedHashMap, nVar2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((com.google.android.libraries.navigation.internal.ye.ac) entry.getKey()).f40245b) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.f40317a = Collections.unmodifiableMap(linkedHashMap);
    }

    private static void e(Map map, n nVar) {
        for (int i7 = 0; i7 < nVar.b(); i7++) {
            com.google.android.libraries.navigation.internal.ye.ac acVarC = nVar.c(i7);
            Object obj = map.get(acVarC);
            if (acVarC.f40245b) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(acVarC, arrayList);
                }
                arrayList.add(acVarC.c(nVar.e(i7)));
            } else {
                map.put(acVarC, acVarC.c(nVar.e(i7)));
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ae
    public final int a() {
        return this.f40317a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ae
    public final Object b(com.google.android.libraries.navigation.internal.ye.ac acVar) {
        com.google.android.libraries.navigation.internal.ym.b.a(!acVar.f40245b, "key must be single valued");
        Object obj = this.f40317a.get(acVar);
        if (obj != null) {
            return obj;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ae
    public final Set c() {
        return this.f40317a.keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ae
    public final void d(u uVar, Object obj) {
        for (Map.Entry entry : this.f40317a.entrySet()) {
            com.google.android.libraries.navigation.internal.ye.ac acVar = (com.google.android.libraries.navigation.internal.ye.ac) entry.getKey();
            Object value = entry.getValue();
            if (acVar.f40245b) {
                uVar.b(acVar, ((List) value).iterator(), obj);
            } else {
                uVar.a(acVar, value, obj);
            }
        }
    }
}
