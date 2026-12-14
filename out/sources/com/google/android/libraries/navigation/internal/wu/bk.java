package com.google.android.libraries.navigation.internal.wu;

import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class bk {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wp.ai f39038c = new com.google.android.libraries.navigation.internal.wp.ai();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wp.x f39039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39040b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Uri f39041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f39042e = "";

    public bk(com.google.android.libraries.navigation.internal.wp.x xVar, String str, String str2) {
        this.f39039a = xVar;
        this.f39040b = str;
        com.google.android.libraries.navigation.internal.xa.f fVar = new com.google.android.libraries.navigation.internal.xa.f(xVar.f38861d);
        fVar.b("phenotype");
        fVar.c("/" + str + ".pb");
        this.f39041d = fVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    final bj a() {
        String str;
        com.google.android.libraries.navigation.internal.wt.k kVar;
        boolean zB = b();
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        com.google.android.libraries.navigation.internal.wt.n nVarA = this.f39039a.f38863f.a();
        com.google.android.libraries.navigation.internal.adh.x xVar2 = nVarA.f38934d;
        String str2 = nVarA.f38936f;
        bz bzVar = nVarA.f38938h;
        bz bzVar2 = nVarA.f38939i;
        if ((nVarA.f38933c & 16) == 0) {
            str = "";
        } else {
            com.google.android.libraries.navigation.internal.wt.r rVar = nVarA.f38941k;
            if ((rVar == null ? com.google.android.libraries.navigation.internal.wt.r.f38944a : rVar).f38947c == Build.VERSION.SDK_INT) {
                if (rVar == null) {
                    rVar = com.google.android.libraries.navigation.internal.wt.r.f38944a;
                }
                str = rVar.f38946b;
            } else {
                str = "";
            }
        }
        if (!zB || xVar2.A()) {
            kVar = null;
        } else {
            String strSubstring = this.f39040b;
            int iIndexOf = strSubstring.indexOf("#");
            if (iIndexOf >= 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            } else if (strSubstring.contains("@")) {
                throw new IllegalArgumentException("Invalid package name: ".concat(strSubstring));
            }
            if ((bzVar.isEmpty() || bzVar.contains(strSubstring)) && !bzVar2.contains(strSubstring)) {
                try {
                    if (str.isEmpty()) {
                        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) this.f39039a.f38864g.a();
                        if (anVar.g()) {
                            str = ((ApplicationInfo) anVar.c()).dataDir;
                            String str3 = File.separator;
                            String str4 = str + str3 + str2;
                            com.google.android.libraries.navigation.internal.wt.j jVar = new com.google.android.libraries.navigation.internal.wt.j(xVar2, this.f39040b, this.f39042e);
                            Uri uriBuild = new Uri.Builder().scheme("file").appendEncodedPath(str3 + str4 + str3 + new File(((String) jVar.f38925b.a()) + "/" + ((String) jVar.f38926c.a()) + ".pb").toString()).build();
                            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                            try {
                                kVar = (com.google.android.libraries.navigation.internal.wt.k) this.f39039a.c().b(uriBuild, new bi());
                            } catch (cc e7) {
                                com.google.android.libraries.navigation.internal.wp.ai.b(Level.SEVERE, this.f39039a.d(), e7, "Failed to parse snapshot from shared storage for %s", this.f39040b);
                                kVar = null;
                            } catch (FileNotFoundException unused) {
                                f39038c.a(Level.INFO, this.f39039a.d(), "Shared storage file not found for %s", this.f39040b);
                                kVar = null;
                            } finally {
                                StrictMode.setThreadPolicy(threadPolicy);
                            }
                        } else {
                            f39038c.a(Level.WARNING, this.f39039a.d(), "Unable to get GMS application info, using defaults.", new Object[0]);
                            kVar = com.google.android.libraries.navigation.internal.wt.k.f38927a;
                        }
                    } else {
                        String str5 = File.separator;
                        String str6 = str + str5 + str2;
                        com.google.android.libraries.navigation.internal.wt.j jVar2 = new com.google.android.libraries.navigation.internal.wt.j(xVar2, this.f39040b, this.f39042e);
                        Uri uriBuild2 = new Uri.Builder().scheme("file").appendEncodedPath(str5 + str6 + str5 + new File(((String) jVar2.f38925b.a()) + "/" + ((String) jVar2.f38926c.a()) + ".pb").toString()).build();
                        StrictMode.ThreadPolicy threadPolicy2 = StrictMode.getThreadPolicy();
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy2).permitDiskReads().build());
                        kVar = (com.google.android.libraries.navigation.internal.wt.k) this.f39039a.c().b(uriBuild2, new bi());
                    }
                } catch (Exception e8) {
                    com.google.android.libraries.navigation.internal.wp.ai.b(Level.WARNING, this.f39039a.d(), e8, "Failed to read shared file for %s", this.f39040b);
                    kVar = com.google.android.libraries.navigation.internal.wt.k.f38927a;
                }
            } else {
                kVar = null;
            }
        }
        if (kVar != null) {
            bf.a(14903855);
            return new bj(null, kVar);
        }
        bf.a(14903854);
        try {
            return new bj((bm) this.f39039a.c().b(this.f39041d, com.google.android.libraries.navigation.internal.xf.b.b(bm.f39043a)), null);
        } catch (IOException | RuntimeException unused2) {
            f39038c.a(Level.INFO, this.f39039a.d(), "Unable to retrieve flag snapshot for %s, using defaults.", this.f39040b);
            return new bj(bm.f39043a, null);
        }
    }

    final boolean b() {
        com.google.android.libraries.navigation.internal.wt.n nVarA = this.f39039a.f38863f.a();
        return nVarA.f38935e && new com.google.android.libraries.navigation.internal.adh.bs(nVarA.f38940j, com.google.android.libraries.navigation.internal.wt.n.f38930a).contains(com.google.android.libraries.navigation.internal.zg.b.PROCESS_STABLE);
    }

    final /* synthetic */ void c(bm bmVar) throws Exception {
        com.google.android.libraries.navigation.internal.xb.a aVar = new com.google.android.libraries.navigation.internal.xb.a();
        try {
            com.google.android.libraries.navigation.internal.wz.f fVarC = this.f39039a.c();
            Uri uri = this.f39041d;
            com.google.android.libraries.navigation.internal.xf.e eVar = new com.google.android.libraries.navigation.internal.xf.e(bmVar);
            eVar.f39182a = new com.google.android.libraries.navigation.internal.xb.a[]{aVar};
        } catch (IOException | RuntimeException e7) {
            com.google.android.libraries.navigation.internal.wp.ai.b(Level.WARNING, this.f39039a.d(), e7, "Failed to update snapshot for %s flags may be stale.", this.f39040b);
        }
    }
}
