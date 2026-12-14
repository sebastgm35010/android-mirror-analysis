package com.google.android.libraries.navigation.internal.yb;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ac extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bi f39558b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(bi biVar) {
        super(biVar);
        this.f39558b = biVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        Object obj2;
        if ((obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = this.f39558b.get(key)) != null) {
            if (this.f39558b.f39659i.d(entry.getValue(), obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ab(this.f39558b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && this.f39558b.remove(key, entry.getValue());
    }
}
