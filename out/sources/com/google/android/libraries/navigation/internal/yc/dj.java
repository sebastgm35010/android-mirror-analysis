package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dj extends dk implements jz {
    protected dj() {
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final boolean A() {
        return b().A();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public boolean B(jz jzVar) {
        return b().B(jzVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public boolean C(Object obj, Object obj2) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dk
    protected /* bridge */ /* synthetic */ Object aF() {
        throw null;
    }

    protected abstract jz b();

    public Collection c(Object obj) {
        throw null;
    }

    public Collection d(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final boolean equals(Object obj) {
        return obj == this || b().equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final int hashCode() {
        return b().hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final int i() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public void q() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final boolean s(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public boolean t(Object obj, Object obj2) {
        return b().t(obj, obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public Collection u() {
        return b().u();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public Map w() {
        return b().w();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public Set x() {
        return b().x();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final boolean y(Object obj, Object obj2) {
        throw null;
    }
}
