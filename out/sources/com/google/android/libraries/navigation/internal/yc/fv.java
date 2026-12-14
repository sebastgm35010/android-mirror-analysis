package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class fv extends fk {
    public final fy a() {
        Map map = this.f39899a;
        if (map == null) {
            return ct.f39806a;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return ct.f39806a;
        }
        ev evVar = new ev(setEntrySet.size());
        int size = 0;
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            fu fuVarN = fu.n(((fs) entry.getValue()).i());
            if (!fuVarN.isEmpty()) {
                evVar.e(key, fuVarN);
                size += fuVarN.size();
            }
        }
        return new fy(evVar.d(), size);
    }

    public final void b(Object obj, Object obj2) {
        super.f(obj, obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fk
    public final ef c() {
        return new fs();
    }
}
