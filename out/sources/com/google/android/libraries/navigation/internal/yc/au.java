package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class au extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ av f39743a;

    public au(av avVar) {
        this.f39743a = avVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f39743a.e();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof my) {
            my myVar = (my) obj;
            Map map = (Map) jy.e(this.f39743a.j(), myVar.b());
            if (map != null && bp.c(map.entrySet(), new eh(myVar.a(), myVar.c()))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.f39743a.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (obj instanceof my) {
            my myVar = (my) obj;
            Map map = (Map) jy.e(this.f39743a.j(), myVar.b());
            if (map != null && bp.d(map.entrySet(), new eh(myVar.a(), myVar.c()))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f39743a.h();
    }
}
