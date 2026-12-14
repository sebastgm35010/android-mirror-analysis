package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class m extends jp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f40169a;

    public m(o oVar) {
        this.f40169a = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jp
    public final Map a() {
        return this.f40169a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jp, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return bp.c(this.f40169a.f40217a.entrySet(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new n(this.f40169a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jp, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        o oVar = this.f40169a;
        Object key = entry.getKey();
        ae aeVar = oVar.f40218b;
        Collection collection = (Collection) jy.f(aeVar.f39722a, key);
        if (collection == null) {
            return true;
        }
        int size = collection.size();
        collection.clear();
        aeVar.f39723b -= size;
        return true;
    }
}
