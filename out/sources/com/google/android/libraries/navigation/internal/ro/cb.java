package com.google.android.libraries.navigation.internal.ro;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes4.dex */
public final class cb implements bw {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34388b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.cb");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34389a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f34390c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f34391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private bz f34393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f34394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hc.ah f34395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final eu f34396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private bq f34397j;

    public cb(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.hc.ah ahVar, com.google.android.libraries.navigation.internal.gk.d dVar2, eu euVar, Executor executor, com.google.android.libraries.navigation.internal.hp.i iVar) {
        this.f34392e = dVar;
        this.f34395h = ahVar;
        this.f34391d = dVar2;
        this.f34396i = euVar;
        this.f34394g = executor;
        this.f34389a = String.valueOf(((File) iVar.f26042a.a()).getPath()).concat("/voice/");
        for (String str : dVar.i(com.google.android.libraries.navigation.internal.hi.y.aI, "").split(",")) {
            String str2 = this.f34389a;
            String[] strArrSplit = str.split(":");
            bx bxVar = strArrSplit.length != 5 ? null : new bx(strArrSplit[0], strArrSplit[1], com.google.android.libraries.navigation.internal.za.n.a(strArrSplit[2]).f42224b, com.google.android.libraries.navigation.internal.za.n.a(strArrSplit[3]).f42224b, com.google.android.libraries.navigation.internal.za.n.a(strArrSplit[4]).f42224b, str2);
            if (bxVar != null) {
                this.f34390c.put(bxVar.a(), bxVar);
            }
        }
        Iterator it = this.f34390c.values().iterator();
        while (it.hasNext()) {
            bx bxVar2 = (bx) it.next();
            if (System.currentTimeMillis() > bxVar2.f34375c + 2592000000L) {
                j(bxVar2);
                it.remove();
            }
        }
        f();
    }

    private final File i(bx bxVar) {
        return new File(bxVar.b(), b(bxVar.f34373a));
    }

    private static void j(bx bxVar) {
        File fileB = bxVar.b();
        String[] list = fileB.list();
        if (list != null) {
            for (String str : list) {
                new File(fileB, str).delete();
            }
            fileB.delete();
        }
    }

    private final synchronized void k(bz bzVar, File file, byte[] bArr) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1390)).s("Cannot save bundle to %s", file);
            c(bzVar);
        } catch (IOException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1391)).s("Cannot save bundle to %s", file);
            file.delete();
            c(bzVar);
        } catch (Exception unused3) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1392)).s("Cannot save bundle to %s", file);
            c(bzVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.bw
    public final synchronized bv a(Locale locale, bq bqVar) {
        bv bvVarA;
        String strB = b(locale.toString());
        bx bxVar = (bx) this.f34390c.get(new by(locale.toString(), strB));
        if (bxVar != null) {
            try {
                bvVarA = bv.a(i(bxVar));
                try {
                    bxVar.f34375c = System.currentTimeMillis();
                    f();
                } catch (FileNotFoundException unused) {
                    if (!com.google.android.libraries.navigation.internal.hp.f.e()) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1382)).s("Missing bundle file: %s", strB);
                    }
                } catch (ZipException unused2) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1383)).s("Failed to zip %s", strB);
                } catch (IOException unused3) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1384)).s("Unable to parse speech bundle: %s", strB);
                }
            } catch (FileNotFoundException unused4) {
                bvVarA = null;
            } catch (ZipException unused5) {
                bvVarA = null;
            } catch (IOException unused6) {
                bvVarA = null;
            }
        } else {
            bvVarA = null;
        }
        if (this.f34393f == null && ((bxVar != null && System.currentTimeMillis() > bxVar.f34376d + 86400000) || bvVarA == null)) {
            if (bvVarA == null) {
                bxVar = null;
            }
            bz bzVar = new bz(locale, strB, bxVar);
            this.f34397j = bqVar;
            this.f34395h.a(bzVar.a(), new ca(this, bzVar), this.f34394g);
            this.f34393f = bzVar;
        }
        return bvVarA;
    }

    final String b(String str) {
        String strI = this.f34392e.i(com.google.android.libraries.navigation.internal.hi.y.aG, "");
        if (!strI.isEmpty()) {
            return strI;
        }
        if (this.f34396i.e()) {
            String strB = this.f34396i.b();
            if (!strB.isEmpty() && !this.f34396i.d()) {
                return str + "/" + strB + "/voice_instructions_unitless.zip";
            }
        } else {
            String str2 = this.f34391d.O().f17375j;
            if (!str2.isEmpty()) {
                return str2;
            }
        }
        return "voice_instructions_unitless.zip";
    }

    public final synchronized void c(bz bzVar) {
        if (this.f34397j != null) {
            this.f34397j = null;
        }
    }

    public final synchronized void d(bz bzVar, bx bxVar, byte[] bArr) {
        File fileI = i(bxVar);
        File parentFile = fileI.getParentFile();
        if (parentFile == null) {
            c(bzVar);
            return;
        }
        parentFile.mkdirs();
        k(bzVar, fileI, bArr);
        try {
            bv bvVarA = bv.a(fileI);
            bq bqVar = this.f34397j;
            if (bqVar == null) {
                try {
                    bvVarA.close();
                } catch (IOException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1387)).p("Failed to close CannedSpeechBundle.");
                }
                g(bxVar);
            } else {
                synchronized (bqVar.f34352a.f34354a) {
                    bqVar.f34352a.f34355b = bvVarA;
                }
                this.f34397j = null;
                g(bxVar);
            }
        } catch (IOException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1388)).s("Cannot parse bundle %s", bxVar.f34373a);
            fileI.delete();
            c(bzVar);
        }
    }

    public final synchronized void e(bz bzVar) {
        bzVar.f34384d--;
        this.f34395h.a(bzVar.a(), new ca(this, bzVar), this.f34394g);
        this.f34393f = bzVar;
    }

    public final synchronized void f() {
        StringBuilder sbG = new com.google.android.libraries.navigation.internal.ya.ah(",").g(new StringBuilder(), this.f34390c.values());
        this.f34392e.s(com.google.android.libraries.navigation.internal.hi.y.aI, sbG.toString());
    }

    final synchronized void g(bx bxVar) {
        try {
            bx bxVar2 = (bx) this.f34390c.get(bxVar.a());
            this.f34390c.put(bxVar.a(), bxVar);
            if (bxVar2 != null) {
                if (bxVar2.f34374b != bxVar.f34374b) {
                    j(bxVar2);
                }
            }
            f();
        } catch (Throwable th) {
            throw th;
        }
    }
}
