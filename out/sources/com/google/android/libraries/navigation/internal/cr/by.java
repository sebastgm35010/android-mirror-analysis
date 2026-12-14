package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.cz;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class by implements cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bz f21736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nw.h f21737b;

    public by(bz bzVar, com.google.android.libraries.navigation.internal.nw.h hVar) {
        this.f21736a = bzVar;
        this.f21737b = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cc
    public final void e(com.google.android.libraries.navigation.internal.nu.au auVar) {
        cb cbVar = (cb) this.f21736a;
        auVar.k(cbVar.f21743a);
        auVar.k(cbVar.f21744b);
        auVar.k(cbVar.f21745c);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cc
    public final List f(ax axVar, boolean z6, int i7) {
        com.google.android.libraries.navigation.internal.nu.an anVar;
        if (z6) {
            anVar = axVar.f21674f ? ((cb) this.f21736a).f21743a : ((cb) this.f21736a).f21744b;
        } else {
            anVar = ((cb) this.f21736a).f21745c;
        }
        com.google.android.libraries.navigation.internal.nu.an anVar2 = anVar;
        com.google.android.libraries.navigation.internal.nw.h hVar = this.f21737b;
        List list = axVar.f21681m;
        int i8 = fd.f12008a;
        return ht.d(hVar.k(list, anVar2, i8, i8, cz.f11752a));
    }
}
