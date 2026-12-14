package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.hd;
import com.google.android.libraries.navigation.internal.afc.hh;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends v implements Serializable, Cloneable, aa {
    private static final long serialVersionUID = -7046029254386353129L;

    protected ab() {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.afa.u
    public final /* synthetic */ Integer c(Object obj) {
        return t.a(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.v
    public final Object clone() {
        return ac.f19020a;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        z.b(this, obj, biFunction);
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        z.c(this, obj, function);
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        z.d(this, obj, biFunction);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.aew.d
    public final /* synthetic */ boolean containsKey(Object obj) {
        return t.d(this, obj);
    }

    @Override // java.util.Map
    @Deprecated
    public final boolean containsValue(Object obj) {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return g();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.v, java.util.Map
    public final boolean equals(Object obj) {
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        return false;
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ hd g() {
        return z.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.aew.d
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        return c(obj);
    }

    @Override // java.util.Map
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return (Integer) obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ Integer h(Integer num, BiFunction biFunction) {
        z.l();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.v, java.util.Map
    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ Integer i(Integer num, Function function) {
        z.m();
        return null;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ Integer j(Integer num, BiFunction biFunction) {
        z.n();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ Integer k(Integer num, Integer num2, BiFunction biFunction) {
        z.o();
        return null;
    }

    @Override // java.util.Map
    public final /* synthetic */ Set keySet() {
        return fc.f19260a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ Integer l(Integer num, Integer num2) {
        return t.b(this, num, num2);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ Integer m(Integer num, Integer num2) {
        z.p();
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        z.f(this, obj, obj2, biFunction);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ Integer n(Object obj) {
        return t.c(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ Integer o(Integer num, Integer num2) {
        z.r();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final boolean p(int i7) {
        throw null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return l((Integer) obj, (Integer) obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        z.h(this, obj, obj2);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    @Deprecated
    public final Integer q() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* synthetic */ void r(Integer num, Integer num2, Integer num3) {
        z.s();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        return n(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object replace(Object obj, Object obj2) {
        z.j(this, obj, obj2);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final hd t() {
        return hh.f19938a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.v
    public final String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* synthetic */ Collection values() {
        return fc.f19260a;
    }

    @Override // java.util.Map
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        z.q();
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        r((Integer) obj, (Integer) obj2, (Integer) obj3);
        return false;
    }
}
