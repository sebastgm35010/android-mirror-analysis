package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes4.dex */
public final class iy extends it implements Serializable, Cloneable, ix {
    private static final long serialVersionUID = -7046029254386353129L;

    protected iy() {
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ix
    public final /* synthetic */ hd b() {
        return iw.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.it
    public final Object clone() {
        return iz.f19998a;
    }

    @Override // java.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return iw.b(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return iw.c(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ix
    public final hd d() {
        return hh.f19938a;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return b();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.it, java.util.Map
    public final boolean equals(Object obj) {
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        return false;
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.it, java.util.Map
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* synthetic */ Set keySet() {
        return le.f20100a;
    }

    @Override // java.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return iw.d(this, obj, obj2, biFunction);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ix, java.util.Map
    public final /* synthetic */ Object put(Object obj, Object obj2) {
        return ir.a();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return iw.e(this, obj, obj2);
    }

    @Override // java.util.Map
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        return iw.h(this, obj, obj2);
    }

    @Override // java.util.Map
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        return iw.f(this, obj, obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.it
    public final String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* synthetic */ Collection values() {
        return hh.f19938a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ix, java.util.Map
    public final /* synthetic */ Object remove(Object obj) {
        return ir.b();
    }

    @Override // java.util.Map
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return iw.i(this, obj, obj2, obj3);
    }
}
