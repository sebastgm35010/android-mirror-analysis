package com.google.android.libraries.navigation.internal.yc;

import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class hc extends nd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hh f39970a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(ListIterator listIterator, hh hhVar) {
        super(listIterator);
        this.f39970a = hhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.nc
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return ((Map.Entry) obj).getValue();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.nd, java.util.ListIterator
    public final void set(Object obj) {
        hh hhVar = this.f39970a;
        com.google.android.libraries.navigation.internal.ya.ar.k(hhVar.f39988c != null);
        hhVar.f39988c.f39981b = obj;
    }
}
