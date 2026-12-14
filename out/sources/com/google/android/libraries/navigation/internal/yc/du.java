package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class du extends dy {
    public du(dz dzVar) {
        super(dzVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dy
    public final /* bridge */ /* synthetic */ Object a(int i7) {
        return new dr(this.f39832b, i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iE = this.f39832b.e(key);
            if (iE != -1 && com.google.android.libraries.navigation.internal.ya.am.a(this.f39832b.f39833a[iE], value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iB = ed.b(key);
        int iF = this.f39832b.f(key, iB);
        if (iF == -1 || !com.google.android.libraries.navigation.internal.ya.am.a(this.f39832b.f39833a[iF], value)) {
            return false;
        }
        this.f39832b.j(iF, iB);
        return true;
    }
}
