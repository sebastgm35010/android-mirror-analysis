package com.google.android.libraries.navigation.internal.afc;

import java.util.Collection;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l extends k implements fq {
    private static final long serialVersionUID = -1773560792952436569L;

    protected l() {
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey
    public final /* bridge */ /* synthetic */ hd b() {
        return e();
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ hd i() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.fq
    public final /* synthetic */ hi e() {
        return i();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return e();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public hi keySet() {
        throw null;
    }

    public /* bridge */ /* synthetic */ SortedMap headMap(Object obj) {
        return q();
    }

    public /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return r();
    }

    public /* bridge */ /* synthetic */ SortedMap tailMap(Object obj) {
        return s();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
