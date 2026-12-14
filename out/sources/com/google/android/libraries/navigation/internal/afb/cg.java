package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final class cg extends bz implements Serializable, ce {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ce f19353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient com.google.android.libraries.navigation.internal.afc.hd f19354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient he f19355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient gf f19356f;

    public cg(ce ceVar) {
        super(ceVar);
        this.f19353c = ceVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.aew.d
    public final /* synthetic */ boolean containsKey(Object obj) {
        return bw.d(this, obj);
    }

    @Override // java.util.Map
    @Deprecated
    public final boolean containsValue(Object obj) {
        return cd.m(this.f19353c, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bz, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f19353c.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ce
    /* JADX INFO: renamed from: f */
    public final gf values() {
        throw null;
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        cd.l(this.f19353c, biConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ce
    /* JADX INFO: renamed from: g */
    public final he keySet() {
        throw null;
    }

    @Override // java.util.Map
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        cd.q();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ce
    @Deprecated
    public final com.google.android.libraries.navigation.internal.afc.hd h() {
        return entrySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bz, java.util.Map
    public final int hashCode() {
        return this.f19353c.hashCode();
    }

    @Override // java.util.Map
    @Deprecated
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final Long compute(Long l6, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f19353c.isEmpty();
    }

    @Override // java.util.Map
    @Deprecated
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final Long computeIfAbsent(Long l6, Function function) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final Long computeIfPresent(Long l6, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        if (this.f19355e == null) {
            this.f19355e = new hg(this.f19353c.keySet());
        }
        return this.f19355e;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ce
    @Deprecated
    public final Long l(Object obj, Long l6) {
        throw null;
    }

    @Override // java.util.Map
    @Deprecated
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final Long merge(Long l6, Long l7, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final Long putIfAbsent(Long l6, Long l7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final Long replace(Long l6, Long l7) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ce
    public final boolean r(long j7) {
        throw null;
    }

    @Override // java.util.Map
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final boolean replace(Long l6, Long l7, Long l8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.navigation.internal.afc.hd entrySet() {
        if (this.f19354d == null) {
            this.f19354d = new com.google.android.libraries.navigation.internal.afc.hg(((cv) this.f19353c).u());
        }
        return this.f19354d;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        if (this.f19356f == null) {
            this.f19356f = new gh(this.f19353c.values());
        }
        return this.f19356f;
    }
}
