package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class kh extends jp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ki f40100a;

    public kh(ki kiVar) {
        this.f40100a = kiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jp
    public final Map a() {
        return this.f40100a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return jy.i(this.f40100a.f40101a.x(), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.yc.kg
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return this.f40099a.f40100a.f40101a.c(obj);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jp, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        ki kiVar = this.f40100a;
        kiVar.f40101a.x().remove(entry.getKey());
        return true;
    }
}
