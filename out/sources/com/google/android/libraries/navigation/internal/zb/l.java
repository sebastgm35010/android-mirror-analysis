package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lz;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final l f42246a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final l f42247b = new j();

    /* JADX WARN: Multi-variable type inference failed */
    private final int e(Object obj, Map map) {
        Integer num = (Integer) map.get(obj);
        if (num != null) {
            return num.intValue();
        }
        boolean zIsInterface = a(obj).isInterface();
        Iterator it = b(obj).iterator();
        int iMax = zIsInterface;
        while (it.hasNext()) {
            iMax = Math.max(iMax, e(it.next(), map));
        }
        Object objC = c(obj);
        int iMax2 = iMax;
        if (objC != null) {
            iMax2 = Math.max(iMax, e(objC, map));
        }
        int i7 = iMax2 + 1;
        map.put(obj, Integer.valueOf(i7));
        return i7;
    }

    public abstract Class a(Object obj);

    public abstract Iterable b(Object obj);

    public abstract Object c(Object obj);

    final er d(Iterable iterable) {
        HashMap map = new HashMap();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            e(it.next(), map);
        }
        return er.v(new k(lz.f40168a, map), map.keySet());
    }
}
