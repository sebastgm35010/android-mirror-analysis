package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class eb extends dj implements Serializable, Cloneable, ea {
    private static final long serialVersionUID = -7046029254386353129L;

    protected eb() {
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dj
    public final Object clone() {
        return ec.f19450a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.aew.d
    public final /* synthetic */ boolean containsKey(Object obj) {
        return dh.d(this, obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: d */
    public final he keySet() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: e */
    public final com.google.android.libraries.navigation.internal.afc.gf values() {
        throw null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return f();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dj, java.util.Map
    public final boolean equals(Object obj) {
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ea
    public final /* synthetic */ com.google.android.libraries.navigation.internal.afc.hd f() {
        return dw.a(this);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ea
    public final /* synthetic */ Object g(Long l6, Object obj) {
        return dh.b(this, l6, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.aew.d
    public final /* synthetic */ Object get(Object obj) {
        return dh.a(this, obj);
    }

    @Override // java.util.Map
    @Deprecated
    public final Object getOrDefault(Object obj, Object obj2) {
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dj, java.util.Map
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* synthetic */ Set keySet() {
        return hh.f19585a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: l */
    public final com.google.android.libraries.navigation.internal.afc.hd t() {
        return com.google.android.libraries.navigation.internal.afc.hh.f19938a;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return g((Long) obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* synthetic */ Object remove(Object obj) {
        return dh.c(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dj
    public final String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* synthetic */ Collection values() {
        return com.google.android.libraries.navigation.internal.afc.hh.f19938a;
    }
}
