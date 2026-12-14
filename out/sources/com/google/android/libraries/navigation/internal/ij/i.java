package com.google.android.libraries.navigation.internal.ij;

import com.google.android.libraries.navigation.internal.kd.ai;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ac;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class i implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f26378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nh.t f26379b = null;

    public i(o oVar) {
        this.f26378a = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ij.n
    public final synchronized void b() {
        this.f26379b = new com.google.android.libraries.navigation.internal.nh.t() { // from class: com.google.android.libraries.navigation.internal.ij.h
            @Override // com.google.android.libraries.navigation.internal.nh.t
            public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
                i iVar = this.f26377a;
                Locale localeC = ((com.google.android.libraries.navigation.internal.ne.a) iVar.f26378a.f26399d.a()).c();
                synchronized (iVar.f26378a.f26404i) {
                    try {
                        if (iVar.f26378a.f26408m.getLanguage().equals(localeC.getLanguage()) && iVar.f26378a.f26408m.getCountry().equals(localeC.getCountry())) {
                            return;
                        }
                        o oVar = iVar.f26378a;
                        oVar.f26408m = localeC;
                        ((com.google.android.libraries.navigation.internal.kb.i) ((com.google.android.libraries.navigation.internal.kc.a) oVar.f26397b.a()).a(ai.f27368a)).a();
                        iVar.f26378a.c(0L, f.LOCALE_CHANGE);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        com.google.android.libraries.navigation.internal.nh.m mVarA = ((com.google.android.libraries.navigation.internal.ne.a) this.f26378a.f26399d.a()).a();
        com.google.android.libraries.navigation.internal.nh.t tVar = this.f26379b;
        ar.q(tVar);
        mVarA.g(tVar, ac.INSTANCE);
    }

    @Override // com.google.android.libraries.navigation.internal.ij.n
    public final synchronized void c() {
        if (this.f26379b != null) {
            com.google.android.libraries.navigation.internal.nh.m mVarA = ((com.google.android.libraries.navigation.internal.ne.a) this.f26378a.f26399d.a()).a();
            com.google.android.libraries.navigation.internal.nh.t tVar = this.f26379b;
            ar.q(tVar);
            mVarA.h(tVar);
            this.f26379b = null;
        }
    }
}
