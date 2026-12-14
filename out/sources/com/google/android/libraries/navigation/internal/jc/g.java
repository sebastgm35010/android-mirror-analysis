package com.google.android.libraries.navigation.internal.jc;

import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.gh.j;
import com.google.android.libraries.navigation.internal.gs.o;

/* JADX INFO: loaded from: classes4.dex */
final class g implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f26792a;

    public g(h hVar) {
        this.f26792a = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, o oVar) {
        c(oVar.f25229p);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        c(null);
    }

    public final void c(j jVar) {
        if (this.f26792a.f26812s.a() && this.f26792a.x().booleanValue()) {
            if (jVar == null) {
                h hVar = this.f26792a;
                hVar.f26810q = true;
                hVar.f26799f.a(hVar);
                return;
            }
            h hVar2 = this.f26792a;
            hVar2.f26806m = false;
            hVar2.f26807n = false;
            hVar2.f26808o = false;
            hVar2.f26809p = false;
            hVar2.f26799f.a(hVar2);
            String string = this.f26792a.f26797d.getString(com.google.android.libraries.navigation.internal.f.h.G);
            if (string != null) {
                TextUtils.isEmpty(string);
            }
        }
    }
}
