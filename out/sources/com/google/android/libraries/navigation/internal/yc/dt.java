package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class dt extends AbstractMap implements Serializable, az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dz f39823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f39824b;

    public dt(dz dzVar) {
        this.f39823a = dzVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f39823a.f39839g = this;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f39823a.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f39823a.containsValue(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f39823a.containsKey(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.az
    public final az d() {
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f39824b;
        if (set != null) {
            return set;
        }
        du duVar = new du(this.f39823a);
        this.f39824b = duVar;
        return duVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        dz dzVar = this.f39823a;
        int iE = dzVar.e(obj);
        if (iE == -1) {
            return null;
        }
        return dzVar.f39833a[iE];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f39823a.values();
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.android.libraries.navigation.internal.yc.az
    public final Object put(Object obj, Object obj2) {
        return this.f39823a.l(obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        int iB = ed.b(obj);
        dz dzVar = this.f39823a;
        int iF = dzVar.f(obj, iB);
        if (iF == -1) {
            return null;
        }
        Object obj2 = dzVar.f39833a[iF];
        dzVar.j(iF, iB);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f39823a.f39835c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return this.f39823a.keySet();
    }
}
