package com.google.android.libraries.navigation.internal.wf;

import android.app.Application;
import com.google.android.libraries.navigation.NavigationTransactionRecorder;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
final class ew implements eg {
    @Override // com.google.android.libraries.navigation.internal.wf.eg
    public final Navigator a(final com.google.android.libraries.navigation.environment.ak akVar, fj fjVar) {
        try {
            akVar.T().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.eu
                @Override // java.lang.Runnable
                public final void run() {
                    akVar.br().a();
                }
            });
            fg fgVar = new fg((com.google.android.libraries.navigation.internal.rm.j) akVar.aF(), akVar.bm(), akVar.br(), akVar.aG(), akVar.r(), akVar.bk(), akVar.bi(), akVar.bj(), new gd(new com.google.android.libraries.navigation.internal.sr.m((Application) akVar.r(), new com.google.android.libraries.navigation.internal.aei.a() { // from class: com.google.android.libraries.navigation.internal.wf.ev
                @Override // com.google.android.libraries.navigation.internal.aei.a
                public final Object a() {
                    return akVar.f();
                }
            }, akVar.aC(), akVar.F()), akVar.r(), com.google.android.libraries.navigation.internal.ts.a.c(akVar.r(), akVar.bR(), akVar.bQ())), fjVar, new fy(), akVar.bn(), akVar.bq(), akVar.am(), akVar.bt());
            try {
                if (fg.l()) {
                    int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
                    fgVar.j(lr.f40142a);
                }
            } catch (NavigationTransactionRecorder.TransactionException unused) {
            }
            return fgVar;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
