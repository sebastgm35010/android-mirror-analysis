package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
abstract class jx extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f40094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f40095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Collection f40096c;

    public abstract Set b();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f40094a;
        if (set != null) {
            return set;
        }
        Set setB = b();
        this.f40094a = setB;
        return setB;
    }

    public Set g() {
        return new js(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f40095b;
        if (set != null) {
            return set;
        }
        Set setG = g();
        this.f40095b = setG;
        return setG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f40096c;
        if (collection != null) {
            return collection;
        }
        jw jwVar = new jw(this);
        this.f40096c = jwVar;
        return jwVar;
    }
}
