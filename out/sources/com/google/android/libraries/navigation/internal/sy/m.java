package com.google.android.libraries.navigation.internal.sy;

import com.google.android.libraries.navigation.internal.abb.oy;
import com.google.android.libraries.navigation.internal.abb.oz;
import com.google.android.libraries.navigation.internal.abb.pb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.hc.al;
import com.google.android.libraries.navigation.internal.ro.eu;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
final class m implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f36297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f36298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final al f36299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final eu f36300d;

    public m(al alVar, Executor executor, com.google.android.libraries.navigation.internal.gk.d dVar, eu euVar) {
        this.f36299c = alVar;
        this.f36297a = executor;
        this.f36298b = dVar;
        this.f36300d = euVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final pb a(oz ozVar, String str) {
        by byVar = new by();
        ao aoVar = new ao(byVar, this.f36299c.a(ozVar, new l(byVar), this.f36297a));
        try {
            return (pb) ((bh) aoVar.f39444a).get(2L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1809)).s("ExecutionException while synthesizing %s", str);
            return null;
        } catch (TimeoutException unused3) {
            ((com.google.android.libraries.navigation.internal.gs.b) aoVar.f39445b).a();
            return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.sy.s
    public final boolean b(r rVar, String str) {
        oz ozVar;
        pb pbVarA;
        e eVar = (e) rVar;
        com.google.android.libraries.navigation.internal.adh.x xVar = eVar.f36267b;
        if (xVar == null) {
            ozVar = null;
        } else {
            String languageTag = Locale.getDefault().toLanguageTag();
            oy oyVar = (oy) oz.f9591a.q();
            if (!oyVar.f15117b.G()) {
                oyVar.x();
            }
            bi biVar = oyVar.f15117b;
            oz ozVar2 = (oz) biVar;
            ozVar2.f9593b |= 1;
            ozVar2.f9594c = xVar;
            if (!biVar.G()) {
                oyVar.x();
            }
            eu euVar = this.f36300d;
            oz ozVar3 = (oz) oyVar.f15117b;
            languageTag.getClass();
            ozVar3.f9593b |= 2;
            ozVar3.f9595d = languageTag;
            if (euVar.e()) {
                String strA = euVar.a();
                if (!oyVar.f15117b.G()) {
                    oyVar.x();
                }
                oz ozVar4 = (oz) oyVar.f15117b;
                strA.getClass();
                ozVar4.f9593b |= 4;
                ozVar4.f9596e = strA;
            } else {
                com.google.android.libraries.navigation.internal.gk.d dVar = this.f36298b;
                if ((dVar.O().f17367b & 512) != 0) {
                    String str2 = dVar.O().f17379n;
                    if (!oyVar.f15117b.G()) {
                        oyVar.x();
                    }
                    oz ozVar5 = (oz) oyVar.f15117b;
                    str2.getClass();
                    ozVar5.f9593b |= 4;
                    ozVar5.f9596e = str2;
                }
            }
            ozVar = (oz) oyVar.v();
        }
        if (ozVar != null && (pbVarA = a(ozVar, eVar.f36266a)) != null && (pbVarA.f9608b & 1) != 0) {
            com.google.android.libraries.navigation.internal.adh.x xVar2 = pbVarA.f9609c;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
                try {
                    xVar2.p(fileOutputStream);
                    return true;
                } catch (IOException unused) {
                } finally {
                    fileOutputStream.close();
                }
            } catch (FileNotFoundException | IOException unused2) {
            }
        }
        return false;
    }
}
