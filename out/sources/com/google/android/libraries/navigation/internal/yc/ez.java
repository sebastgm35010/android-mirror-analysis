package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ez<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map.Entry[] f39878a = new Map.Entry[0];
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient fu f39879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient fu f39880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient eg f39881d;

    public static ev h(int i7) {
        bo.d(i7, "expectedSize");
        return new ev(i7);
    }

    public static ez i(Iterable iterable) {
        ev evVar = new ev(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        evVar.a(iterable);
        return evVar.d();
    }

    public static ez j(Map map) {
        if ((map instanceof ez) && !(map instanceof SortedMap)) {
            ez ezVar = (ez) map;
            if (!ezVar.c()) {
                return ezVar;
            }
        }
        return i(map.entrySet());
    }

    public static ez k(Object obj, Object obj2) {
        bo.a(obj, obj2);
        return lw.a(1, new Object[]{obj, obj2});
    }

    public static ez l(Object obj, Object obj2, Object obj3, Object obj4) {
        bo.a(obj, obj2);
        bo.a(obj3, obj4);
        return lw.a(2, new Object[]{obj, obj2, obj3, obj4});
    }

    public static ez m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        bo.a(obj, obj2);
        bo.a(obj3, obj4);
        bo.a(obj5, obj6);
        return lw.a(3, new Object[]{obj, obj2, obj3, obj4, obj5, obj6});
    }

    public static ez n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        bo.a(obj, obj2);
        bo.a(obj3, obj4);
        bo.a(obj5, obj6);
        bo.a(obj7, obj8);
        return lw.a(4, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8});
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public nj b() {
        throw null;
    }

    public abstract boolean c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract eg d();

    public abstract fu e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return jy.k(this, obj);
    }

    public abstract fu f();

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public eg values() {
        eg egVar = this.f39881d;
        if (egVar != null) {
            return egVar;
        }
        eg egVarD = d();
        this.f39881d = egVarD;
        return egVarD;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return ml.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final fu entrySet() {
        fu fuVar = this.f39879b;
        if (fuVar != null) {
            return fuVar;
        }
        fu fuVarE = e();
        this.f39879b = fuVarE;
        return fuVarE;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public fu keySet() {
        fu fuVar = this.f39880c;
        if (fuVar != null) {
            return fuVar;
        }
        fu fuVarF = f();
        this.f39880c = fuVarF;
        return fuVarF;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return jy.g(this);
    }

    public Object writeReplace() {
        return new ey(this);
    }
}
