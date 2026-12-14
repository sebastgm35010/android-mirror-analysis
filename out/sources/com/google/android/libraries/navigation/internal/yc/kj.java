package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public final class kj extends at {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient com.google.android.libraries.navigation.internal.ya.br f40102c;

    public kj(Map map, com.google.android.libraries.navigation.internal.ya.br brVar) {
        super(map);
        this.f40102c = brVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        this.f40102c = (com.google.android.libraries.navigation.internal.ya.br) object;
        Object object2 = objectInputStream.readObject();
        Objects.requireNonNull(object2);
        r((Map) object2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f40102c);
        objectOutputStream.writeObject(((ae) this).f39722a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.at, com.google.android.libraries.navigation.internal.yc.ae
    public final /* bridge */ /* synthetic */ Collection a() {
        return (Set) this.f40102c.a();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.at, com.google.android.libraries.navigation.internal.yc.ae
    public final Collection e(Collection collection) {
        if (collection instanceof NavigableSet) {
            return ml.g((NavigableSet) collection);
        }
        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.at, com.google.android.libraries.navigation.internal.yc.ae
    public final Collection f(Object obj, Collection collection) {
        if (collection instanceof NavigableSet) {
            return new ab(this, obj, (NavigableSet) collection, null);
        }
        return collection instanceof SortedSet ? new ad(this, obj, (SortedSet) collection, null) : new ac(this, obj, (Set) collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ae, com.google.android.libraries.navigation.internal.yc.an
    public final Map o() {
        Map map = ((ae) this).f39722a;
        if (map instanceof NavigableMap) {
            return new s(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new v(this, (SortedMap) map) : new o(this, map);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ae, com.google.android.libraries.navigation.internal.yc.an
    public final Set p() {
        Map map = ((ae) this).f39722a;
        if (map instanceof NavigableMap) {
            return new t(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new w(this, (SortedMap) map) : new r(this, map);
    }
}
