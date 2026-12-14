package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class mu extends mw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ mv f40196a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu(mv mvVar) {
        super(mvVar.f40197a);
        this.f40196a = mvVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (entry.getKey() != null && (entry.getValue() instanceof Map) && bp.c(this.f40196a.f40197a.f40199a.entrySet(), entry)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return jy.i(this.f40196a.f40197a.f40199a.keySet(), new mt(this));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (entry.getKey() != null && (entry.getValue() instanceof Map) && this.f40196a.f40197a.f40199a.entrySet().remove(entry)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f40196a.f40197a.f40199a.size();
    }
}
