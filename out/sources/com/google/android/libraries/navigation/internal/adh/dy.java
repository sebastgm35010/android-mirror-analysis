package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
class dy extends AbstractMap {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15255c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile dx f15257e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f15253a = Collections.emptyList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f15254b = Collections.emptyMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f15256d = Collections.emptyMap();

    private final int g(Comparable comparable) {
        int size = this.f15253a.size();
        int i7 = size - 1;
        int i8 = 0;
        if (i7 >= 0) {
            int iCompareTo = comparable.compareTo(((dv) this.f15253a.get(i7)).f15245a);
            if (iCompareTo > 0) {
                return -(size + 1);
            }
            if (iCompareTo == 0) {
                return i7;
            }
        }
        while (i8 <= i7) {
            int i9 = (i8 + i7) / 2;
            int iCompareTo2 = comparable.compareTo(((dv) this.f15253a.get(i9)).f15245a);
            if (iCompareTo2 < 0) {
                i7 = i9 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i9;
                }
                i8 = i9 + 1;
            }
        }
        return -(i8 + 1);
    }

    private final SortedMap h() {
        f();
        if (this.f15254b.isEmpty() && !(this.f15254b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f15254b = treeMap;
            this.f15256d = treeMap.descendingMap();
        }
        return (SortedMap) this.f15254b;
    }

    public final int a() {
        return this.f15253a.size();
    }

    public final Iterable b() {
        return this.f15254b.isEmpty() ? Collections.emptySet() : this.f15254b.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        f();
        int iG = g(comparable);
        if (iG >= 0) {
            return ((dv) this.f15253a.get(iG)).setValue(obj);
        }
        f();
        if (this.f15253a.isEmpty() && !(this.f15253a instanceof ArrayList)) {
            this.f15253a = new ArrayList(16);
        }
        int i7 = -(iG + 1);
        if (i7 >= 16) {
            return h().put(comparable, obj);
        }
        if (this.f15253a.size() == 16) {
            dv dvVar = (dv) this.f15253a.remove(15);
            h().put(dvVar.f15245a, dvVar.f15246b);
        }
        this.f15253a.add(i7, new dv(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        f();
        if (!this.f15253a.isEmpty()) {
            this.f15253a.clear();
        }
        if (this.f15254b.isEmpty()) {
            return;
        }
        this.f15254b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return g(comparable) >= 0 || this.f15254b.containsKey(comparable);
    }

    public final Object d(int i7) {
        f();
        Object obj = ((dv) this.f15253a.remove(i7)).f15246b;
        if (!this.f15254b.isEmpty()) {
            Iterator it = h().entrySet().iterator();
            List list = this.f15253a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new dv(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    public final Map.Entry e(int i7) {
        return (Map.Entry) this.f15253a.get(i7);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f15257e == null) {
            this.f15257e = new dx(this);
        }
        return this.f15257e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy)) {
            return super.equals(obj);
        }
        dy dyVar = (dy) obj;
        int size = size();
        if (size != dyVar.size()) {
            return false;
        }
        int iA = a();
        if (iA != dyVar.a()) {
            return entrySet().equals(dyVar.entrySet());
        }
        for (int i7 = 0; i7 < iA; i7++) {
            if (!e(i7).equals(dyVar.e(i7))) {
                return false;
            }
        }
        if (iA != size) {
            return this.f15254b.equals(dyVar.f15254b);
        }
        return true;
    }

    public final void f() {
        if (this.f15255c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        return iG >= 0 ? ((dv) this.f15253a.get(iG)).f15246b : this.f15254b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iA = a();
        int iHashCode = 0;
        for (int i7 = 0; i7 < iA; i7++) {
            iHashCode += ((dv) this.f15253a.get(i7)).hashCode();
        }
        return this.f15254b.size() > 0 ? iHashCode + this.f15254b.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        if (iG >= 0) {
            return d(iG);
        }
        if (this.f15254b.isEmpty()) {
            return null;
        }
        return this.f15254b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f15253a.size() + this.f15254b.size();
    }
}
