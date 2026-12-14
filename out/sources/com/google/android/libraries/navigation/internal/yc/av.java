package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
abstract class av implements mz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f39744a;

    @Override // com.google.android.libraries.navigation.internal.yc.mz
    public Object a(Object obj, Object obj2) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.mz
    public Object b(Object obj, Object obj2, Object obj3) {
        throw null;
    }

    public abstract Iterator c();

    @Override // com.google.android.libraries.navigation.internal.yc.mz
    public final Set d() {
        Set set = this.f39744a;
        if (set != null) {
            return set;
        }
        au auVar = new au(this);
        this.f39744a = auVar;
        return auVar;
    }

    public void e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mz) {
            return d().equals(((mz) obj).d());
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.mz
    public boolean f(Object obj, Object obj2) {
        throw null;
    }

    public final int hashCode() {
        return d().hashCode();
    }

    public final String toString() {
        return j().toString();
    }
}
