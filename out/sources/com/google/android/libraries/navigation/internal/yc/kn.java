package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
class kn extends dj implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final jz f40103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient Collection f40104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Set f40105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient Map f40106d;

    public kn(jz jzVar) {
        this.f40103a = jzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final boolean B(jz jzVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final boolean C(Object obj, Object obj2) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.dk
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jz aF() {
        return this.f40103a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final void q() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final boolean t(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final Collection u() {
        Collection collection = this.f40104b;
        if (collection != null) {
            return collection;
        }
        Collection collectionU = this.f40103a.u();
        Collection jvVar = collectionU instanceof Set ? new jv(Collections.unmodifiableSet((Set) collectionU)) : new ju(Collections.unmodifiableCollection(collectionU));
        this.f40104b = jvVar;
        return jvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final Map w() {
        Map map = this.f40106d;
        if (map != null) {
            return map;
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new jt(this.f40103a.w(), new jo(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.yc.km
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ko.a((Collection) obj);
            }
        })));
        this.f40106d = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.jz
    public final Set x() {
        Set set = this.f40105c;
        if (set != null) {
            return set;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(this.f40103a.x());
        this.f40105c = setUnmodifiableSet;
        return setUnmodifiableSet;
    }
}
