package com.google.android.libraries.navigation.internal.ro;

import com.google.android.libraries.navigation.internal.aef.kc;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
final class br implements dy {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34353c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.br");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bw f34354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bv f34355b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cn f34356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f34357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final bq f34359g = new bq(this);

    public br(cn cnVar, bw bwVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.hi.d dVar2) {
        this.f34357e = dVar;
        this.f34356d = cnVar;
        this.f34354a = bwVar;
        this.f34358f = dVar2;
    }

    private final c f(com.google.android.libraries.navigation.internal.bs.z zVar) throws Throwable {
        bu buVar;
        if (zVar instanceof com.google.android.libraries.navigation.internal.bs.w) {
            com.google.android.libraries.navigation.internal.bs.z[] zVarArr = ((com.google.android.libraries.navigation.internal.bs.w) zVar).f21207a;
            ArrayList arrayList = new ArrayList();
            boolean z6 = false;
            for (com.google.android.libraries.navigation.internal.bs.z zVar2 : zVarArr) {
                c cVarF = f(zVar2);
                if (!zVar2.a() || (cVarF != null && !(cVarF instanceof eb))) {
                    if (cVarF == null) {
                        return null;
                    }
                    if (cVarF instanceof eb) {
                        return cVarF;
                    }
                    arrayList.add(cVarF);
                } else if (cVarF instanceof eb) {
                    z6 = true;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList.size() == 1 ? (c) arrayList.get(0) : new cf((c[]) arrayList.toArray(new c[arrayList.size()]));
            }
            if (!z6) {
                return null;
            }
        } else {
            bv bvVar = this.f34355b;
            if (bvVar == null) {
                return null;
            }
            int i7 = ((com.google.android.libraries.navigation.internal.bs.y) zVar).f21208a;
            if (i7 == 0) {
                buVar = bu.f34367b;
            } else {
                Map map = bvVar.f34370a;
                Integer numValueOf = Integer.valueOf(i7);
                if (map.containsKey(numValueOf)) {
                    String str = (String) bvVar.f34370a.get(numValueOf);
                    if (str == null) {
                        buVar = bu.f34367b;
                    } else {
                        File file = new File(bvVar.f34371b + "/._" + str);
                        if (!file.exists()) {
                            ZipFile zipFile = bvVar.f34372c;
                            if (zipFile == null) {
                                file = null;
                            } else {
                                try {
                                    ZipEntry entry = zipFile.getEntry(str);
                                    if (entry == null) {
                                        file = null;
                                    } else {
                                        bt btVar = new bt(bvVar.f34372c, entry);
                                        com.google.android.libraries.navigation.internal.yq.p pVar = new com.google.android.libraries.navigation.internal.yq.p(file, new com.google.android.libraries.navigation.internal.yq.o[0]);
                                        com.google.android.libraries.navigation.internal.yq.n nVar = new com.google.android.libraries.navigation.internal.yq.n(com.google.android.libraries.navigation.internal.yq.n.f40605a);
                                        try {
                                            InputStream inputStreamA = btVar.a();
                                            nVar.b(inputStreamA);
                                            FileOutputStream fileOutputStream = new FileOutputStream(pVar.f40611a, pVar.f40612b.contains(com.google.android.libraries.navigation.internal.yq.o.APPEND));
                                            nVar.b(fileOutputStream);
                                            com.google.android.libraries.navigation.internal.ya.ar.q(inputStreamA);
                                            com.google.android.libraries.navigation.internal.ya.ar.q(fileOutputStream);
                                            byte[] bArr = new byte[8192];
                                            long j7 = 0;
                                            while (true) {
                                                int i8 = inputStreamA.read(bArr);
                                                if (i8 == -1) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i8);
                                                j7 += (long) i8;
                                                file.delete();
                                                file = null;
                                            }
                                            nVar.close();
                                            if (j7 != entry.getSize()) {
                                                throw new IOException("Copy incomplete");
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                throw nVar.a(th);
                                            } catch (Throwable th2) {
                                                nVar.close();
                                                throw th2;
                                            }
                                        }
                                    }
                                } catch (IOException unused) {
                                    file.delete();
                                }
                            }
                        }
                        buVar = file == null ? bu.f34366a : new bu(false, file);
                    }
                } else {
                    buVar = bu.f34366a;
                }
            }
            if (!buVar.f34368c) {
                File file2 = buVar.f34369d;
                if (file2 == null || file2 == null) {
                    return null;
                }
                return this.f34356d.b(file2, com.google.android.libraries.navigation.internal.rp.r.a(this.f34358f), b.f34307e);
            }
        }
        return new eb();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ai
    public final c a(com.google.android.libraries.navigation.internal.rs.d dVar) {
        synchronized (this.f34354a) {
            try {
                if (this.f34355b == null && !d(Locale.getDefault())) {
                    return null;
                }
                com.google.android.libraries.navigation.internal.ya.ar.q(this.f34355b);
                com.google.android.libraries.navigation.internal.bs.z zVar = dVar.f34793b;
                if (zVar == null) {
                    return null;
                }
                return f(zVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ai
    public final void b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ea
    public final void c(Locale locale) {
        d(locale);
    }

    public final boolean d(Locale locale) {
        boolean z6;
        synchronized (this.f34354a) {
            try {
                String strI = this.f34358f.i(com.google.android.libraries.navigation.internal.hi.y.aG, "");
                if (!strI.isEmpty()) {
                    Iterator it = this.f34357e.O().f17374i.iterator();
                    do {
                        if (!it.hasNext()) {
                            this.f34358f.s(com.google.android.libraries.navigation.internal.hi.y.aG, "");
                            break;
                        }
                    } while (!((kc) it.next()).f17363b.equals(strI));
                }
                if (com.google.android.libraries.navigation.internal.hp.f.e()) {
                    bv bvVar = this.f34355b;
                    if (bvVar != null) {
                        try {
                            bvVar.close();
                        } catch (IOException unused) {
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1367)).p("Failed to close replaced CannedSpeechBundle.");
                        }
                    }
                    this.f34355b = this.f34354a.a(locale, this.f34359g);
                } else {
                    this.f34355b = null;
                }
                z6 = this.f34355b != null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ea
    public final void e(com.google.android.libraries.navigation.internal.rs.d dVar, com.google.android.libraries.navigation.internal.sz.c cVar) {
        throw null;
    }
}
