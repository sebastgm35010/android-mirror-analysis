package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
abstract class p implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f40219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f40220b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Collection f40221c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Iterator f40222d = gu.INSTANCE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ ae f40223e;

    public p(ae aeVar) {
        this.f40223e = aeVar;
        this.f40219a = aeVar.f39722a.entrySet().iterator();
    }

    public abstract Object a(Object obj, Object obj2);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40219a.hasNext() || this.f40222d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f40222d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f40219a.next();
            this.f40220b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f40221c = collection;
            this.f40222d = collection.iterator();
        }
        return a(this.f40220b, this.f40222d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f40222d.remove();
        Collection collection = this.f40221c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f40219a.remove();
        }
        this.f40223e.f39723b--;
    }
}
