package com.google.android.libraries.navigation.internal.jc;

import com.google.android.libraries.navigation.internal.aef.ko;
import com.google.android.libraries.navigation.internal.aef.ks;
import com.google.android.libraries.navigation.internal.gh.j;
import com.google.android.libraries.navigation.internal.gs.o;

/* JADX INFO: loaded from: classes4.dex */
final class a implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f26786a;

    public a(h hVar) {
        this.f26786a = hVar;
    }

    private final void c(ks ksVar, j jVar) {
        if (this.f26786a.f26812s.a()) {
            if (ksVar == null || jVar != null) {
                h hVar = this.f26786a;
                hVar.f26801h = hVar.f26797d.getString(com.google.android.libraries.navigation.internal.je.b.f26846i);
                this.f26786a.f26802i = com.google.android.libraries.navigation.internal.mu.j.g(com.google.android.libraries.navigation.internal.f.d.f24243m);
                this.f26786a.f26800g = com.google.android.libraries.navigation.internal.jb.a.EnumC0112a.ERROR;
            } else if (ksVar.f17465b.isEmpty()) {
                h hVar2 = this.f26786a;
                hVar2.f26801h = hVar2.f26797d.getString(com.google.android.libraries.navigation.internal.je.b.f26843f);
                this.f26786a.f26800g = com.google.android.libraries.navigation.internal.jb.a.EnumC0112a.LOADED;
            } else {
                ko koVar = (ko) ksVar.f17465b.get(0);
                this.f26786a.T(com.google.android.libraries.navigation.internal.sx.d.F(koVar));
                String str = koVar.f17449r;
                if (!str.isEmpty()) {
                    String str2 = koVar.f17450s;
                    if (!str2.isEmpty()) {
                        h hVar3 = this.f26786a;
                        hVar3.f26804k = str;
                        hVar3.f26805l = str2;
                    }
                }
                this.f26786a.f26800g = com.google.android.libraries.navigation.internal.jb.a.EnumC0112a.LOADED;
            }
            h hVar4 = this.f26786a;
            hVar4.f26799f.a(hVar4);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, o oVar) {
        c(null, oVar.f25229p);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        c((ks) obj, null);
    }
}
