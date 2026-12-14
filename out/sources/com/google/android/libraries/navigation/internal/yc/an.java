package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
abstract class an<K, V> implements jz<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Collection f39734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f39735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Collection f39736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Map f39737d;

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public boolean A() {
        return i() == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public boolean B(jz jzVar) {
        boolean zT = false;
        for (Map.Entry entry : jzVar.u()) {
            zT |= t(entry.getKey(), entry.getValue());
        }
        return zT;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public boolean C(Object obj, Object obj2) {
        Collection collection = (Collection) w().get(obj);
        return collection != null && collection.remove(obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jz) {
            return w().equals(((jz) obj).w());
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final int hashCode() {
        return w().hashCode();
    }

    public abstract Collection j();

    public abstract Collection k();

    public abstract Iterator l();

    public Iterator m() {
        throw null;
    }

    public abstract Map o();

    public abstract Set p();

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public boolean t(Object obj, Object obj2) {
        throw null;
    }

    public final String toString() {
        return w().toString();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public Collection u() {
        Collection collection = this.f39734a;
        if (collection != null) {
            return collection;
        }
        Collection collectionJ = j();
        this.f39734a = collectionJ;
        return collectionJ;
    }

    public Collection v() {
        Collection collection = this.f39736c;
        if (collection != null) {
            return collection;
        }
        Collection collectionK = k();
        this.f39736c = collectionK;
        return collectionK;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public Map w() {
        Map map = this.f39737d;
        if (map != null) {
            return map;
        }
        Map mapO = o();
        this.f39737d = mapO;
        return mapO;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public Set x() {
        Set set = this.f39735b;
        if (set != null) {
            return set;
        }
        Set setP = p();
        this.f39735b = setP;
        return setP;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public boolean y(Object obj, Object obj2) {
        Collection collection = (Collection) w().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean z(Object obj) {
        Iterator<V> it = w().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
