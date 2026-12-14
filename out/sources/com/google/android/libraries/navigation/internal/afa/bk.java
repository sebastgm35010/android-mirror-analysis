package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gf;
import com.google.android.libraries.navigation.internal.afc.hd;
import com.google.android.libraries.navigation.internal.afc.hh;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class bk extends at implements Serializable, Cloneable, bj {
    private static final long serialVersionUID = -7046029254386353129L;

    protected bk() {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.at
    public final Object clone() {
        return bl.f19090a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.aew.d
    public final /* synthetic */ boolean containsKey(Object obj) {
        return ar.d(this, obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bj
    /* JADX INFO: renamed from: e */
    public final gf values() {
        throw null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return f();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.at, java.util.Map
    public final boolean equals(Object obj) {
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bj
    public final /* synthetic */ hd f() {
        return bg.a(this);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bj
    public final /* synthetic */ Object g(Integer num, Object obj) {
        return ar.b(this, num, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.aew.d
    public final /* synthetic */ Object get(Object obj) {
        return ar.a(this, obj);
    }

    @Override // java.util.Map
    @Deprecated
    public final Object getOrDefault(Object obj, Object obj2) {
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.at, java.util.Map
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* synthetic */ Set keySet() {
        return fc.f19260a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bj
    /* JADX INFO: renamed from: l */
    public final hd u() {
        return hh.f19938a;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return g((Integer) obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* synthetic */ Object remove(Object obj) {
        return ar.c(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.at
    public final String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* synthetic */ Collection values() {
        return hh.f19938a;
    }
}
