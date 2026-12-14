package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.hd;
import com.google.android.libraries.navigation.internal.afc.hh;
import com.google.android.libraries.navigation.internal.afc.le;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends ce implements Serializable, Cloneable, ci {
    private static final long serialVersionUID = -7046029254386353129L;

    protected cj() {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ce
    public final Object clone() {
        return ck.f19130a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.f, com.google.android.libraries.navigation.internal.aew.d
    public final /* synthetic */ boolean containsKey(Object obj) {
        return cc.d(this, obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ci
    public final /* synthetic */ hd e() {
        return ch.a(this);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return e();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ce, java.util.Map
    public final boolean equals(Object obj) {
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        return false;
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ci
    public final /* synthetic */ Object g(Integer num, Object obj) {
        return cc.b(this, num, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.f, com.google.android.libraries.navigation.internal.aew.d
    public final /* synthetic */ Object get(Object obj) {
        return cc.a(this, obj);
    }

    @Override // java.util.Map
    @Deprecated
    public final Object getOrDefault(Object obj, Object obj2) {
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ce, java.util.Map
    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ci
    public final hd i() {
        return hh.f19938a;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* synthetic */ Set keySet() {
        return fc.f19260a;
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
        return cc.c(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ce
    public final String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* synthetic */ Collection values() {
        return le.f20100a;
    }
}
