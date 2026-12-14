package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ge extends ez implements NavigableMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f39928b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ge f39929e;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient ly f39930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient er f39931d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient ge f39932f;

    static {
        lc lcVar = lc.f40119a;
        f39928b = lcVar;
        ly lyVarF = gh.F(lcVar);
        int i7 = er.f39868d;
        f39929e = new ge(lyVarF, lr.f40142a);
    }

    public ge(ly lyVar, er erVar, ge geVar) {
        this.f39930c = lyVar;
        this.f39931d = erVar;
        this.f39932f = geVar;
    }

    public static ge a(Comparator comparator) {
        if (lc.f40119a.equals(comparator)) {
            return f39929e;
        }
        ly lyVarF = gh.F(comparator);
        int i7 = er.f39868d;
        return new ge(lyVarF, lr.f40142a);
    }

    public static ge r(Comparator comparator, Object obj, Object obj2) {
        er erVarQ = er.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(comparator);
        return new ge(new ly(erVarQ, comparator), er.q(obj2));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private final ge u(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == size()) {
                return this;
            }
            i7 = 0;
        }
        if (i7 == i8) {
            return a(comparator());
        }
        return new ge(this.f39930c.J(i7, i8), this.f39931d.subList(i7, i8));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final boolean c() {
        return this.f39930c.f() || this.f39931d.f();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return jy.d(ceilingEntry(obj));
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return ((gh) this.f39930c).f39936a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final eg d() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableSet descendingKeySet() {
        return this.f39930c.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        ge geVar = this.f39932f;
        if (geVar != null) {
            return geVar;
        }
        if (!isEmpty()) {
            return new ge((ly) this.f39930c.descendingSet(), this.f39931d.h(), this);
        }
        Comparator comparator = comparator();
        return a((comparator instanceof lk ? (lk) comparator : new cd(comparator)).c());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final fu e() {
        return isEmpty() ? lx.f40159a : new gb(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez, java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final fu f() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().d().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f39930c.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return jy.d(floorEntry(obj));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    /* JADX INFO: renamed from: g */
    public final eg values() {
        return this.f39931d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    @Override // com.google.android.libraries.navigation.internal.yc.ez, java.util.Map
    public final Object get(Object obj) {
        int iBinarySearch;
        ly lyVar = this.f39930c;
        if (obj == null) {
            iBinarySearch = -1;
        } else {
            try {
                iBinarySearch = Collections.binarySearch(lyVar.f40167d, obj, ((gh) lyVar).f39936a);
                if (iBinarySearch < 0) {
                    iBinarySearch = -1;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (iBinarySearch == -1) {
            return null;
        }
        return this.f39931d.get(iBinarySearch);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return jy.d(higherEntry(obj));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez, java.util.Map
    public final /* synthetic */ Set keySet() {
        return this.f39930c;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().d().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f39930c.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return jy.d(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.f39930c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ fu keySet() {
        return this.f39930c;
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final ge headMap(Object obj, boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        return u(0, this.f39930c.H(obj, z6));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final ge subMap(Object obj, boolean z6, Object obj2, boolean z7) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        com.google.android.libraries.navigation.internal.ya.ar.i(comparator().compare(obj, obj2) <= 0, "expected fromKey <= toKey but %s > %s", obj, obj2);
        return headMap(obj2, z7).tailMap(obj, z6);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f39931d.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final ge tailMap(Object obj, boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        return u(this.f39930c.I(obj, z6), size());
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez, java.util.Map
    public final /* synthetic */ Collection values() {
        return this.f39931d;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public Object writeReplace() {
        return new gd(this);
    }

    public ge(ly lyVar, er erVar) {
        this(lyVar, erVar, null);
    }
}
