package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fo<K, V> extends ay<K, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final transient ez<K, ? extends eg<V>> map;
    final transient int size;

    public fo(ez ezVar, int i7) {
        this.map = ezVar;
        this.size = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    @Deprecated
    public final boolean B(jz jzVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    @Deprecated
    public final boolean C(Object obj, Object obj2) {
        throw null;
    }

    public abstract eg a(Object obj);

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public /* bridge */ /* synthetic */ Collection c(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    @Deprecated
    public /* bridge */ /* synthetic */ Collection d(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    /* JADX INFO: renamed from: e */
    public eg u() {
        return (eg) super.u();
    }

    public final eg f() {
        return (eg) super.v();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final int i() {
        return this.size;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final /* synthetic */ Collection j() {
        return new fl(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final /* synthetic */ Collection k() {
        return new fn(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final /* bridge */ /* synthetic */ Iterator l() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final ez w() {
        return this.map;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Map o() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Set p() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    @Deprecated
    public final void q() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final fu x() {
        return this.map.keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final boolean s(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    @Deprecated
    public final boolean t(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final boolean z(Object obj) {
        return obj != null && super.z(obj);
    }
}
