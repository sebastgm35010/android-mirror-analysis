package com.google.android.libraries.navigation.internal.afc;

import com.google.android.libraries.navigation.internal.afa.Cdo;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes4.dex */
public final class bu extends bm implements Serializable, Cloneable, bs {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient hd f19668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient hd f19669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient Cdo f19670d;

    public bu(Object obj) {
        super(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.afc.bk
    public final /* synthetic */ Integer c(Object obj) {
        return bj.a(this, obj);
    }

    @Override // java.util.Map
    public final /* synthetic */ void clear() {
        bq.k();
    }

    @Override // java.util.Map
    @Deprecated
    public final boolean containsValue(Object obj) {
        return ((Integer) obj).intValue() == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    @Deprecated
    public final hd e() {
        return entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != 1) {
            return false;
        }
        return ((Map.Entry) map.entrySet().iterator().next()).equals(((hf) entrySet()).listIterator().next());
    }

    @Override // java.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        bq.j(this, biConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final /* synthetic */ Integer g(Object obj, Integer num) {
        bq.l();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.aew.d
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        return c(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return g(obj, (Integer) obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final /* synthetic */ Integer h(Object obj, Integer num, BiFunction biFunction) {
        bq.m();
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f19665a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final /* synthetic */ Integer i(Object obj, Integer num) {
        return bj.b(this, obj, num);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final /* synthetic */ Integer j(Object obj, Integer num) {
        bq.n();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final /* synthetic */ Integer k(Object obj) {
        return bj.c(this, obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        if (this.f19669c == null) {
            this.f19669c = new hf(this.f19665a);
        }
        return this.f19669c;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final /* synthetic */ Integer l(Object obj, Integer num) {
        bq.p();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final boolean m(int i7) {
        throw null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        bq.d(this, obj, obj2, biFunction);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final /* synthetic */ void n(Object obj, Integer num, Integer num2) {
        bq.q();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final hd entrySet() {
        if (this.f19668b == null) {
            this.f19668b = new hf(new d(this.f19665a));
        }
        return this.f19668b;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return i(obj, (Integer) obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        bq.f(this, obj, obj2);
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        return k(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object replace(Object obj, Object obj2) {
        bq.h(this, obj, obj2);
        return null;
    }

    public final String toString() {
        return "{" + this.f19665a.toString() + "=>0}";
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        if (this.f19670d == null) {
            this.f19670d = new com.google.android.libraries.navigation.internal.afa.fa(0);
        }
        return this.f19670d;
    }

    @Override // java.util.Map
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        bq.o();
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        n(obj, (Integer) obj2, (Integer) obj3);
        return false;
    }
}
