package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class fk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map f39899a;

    public ef c() {
        return new em();
    }

    public final fo d() {
        Map map = this.f39899a;
        if (map == null) {
            return cs.f39805a;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return cs.f39805a;
        }
        ev evVar = new ev(setEntrySet.size());
        int i7 = 0;
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            er erVarG = ((em) entry.getValue()).g();
            evVar.e(key, erVarG);
            i7 += ((lr) erVarG).f40144c;
        }
        return new et(evVar.d(), i7);
    }

    final Map e() {
        Map map = this.f39899a;
        if (map != null) {
            return map;
        }
        by byVar = new by();
        this.f39899a = byVar;
        return byVar;
    }

    public final void f(Object obj, Object obj2) {
        bo.a(obj, obj2);
        ef efVarC = (ef) e().get(obj);
        if (efVarC == null) {
            efVarC = c();
            e().put(obj, efVarC);
        }
        efVarC.c(obj2);
    }
}
