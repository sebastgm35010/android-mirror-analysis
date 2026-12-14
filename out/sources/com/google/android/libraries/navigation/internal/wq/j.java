package com.google.android.libraries.navigation.internal.wq;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.RemoteException;
import android.os.StrictMode;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.kv.l;
import com.google.android.libraries.navigation.internal.kw.aq;
import com.google.android.libraries.navigation.internal.kw.bb;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kw.bj;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.ls.aj;
import com.google.android.libraries.navigation.internal.ls.n;
import com.google.android.libraries.navigation.internal.lw.o;
import com.google.android.libraries.navigation.internal.lw.u;
import com.google.android.libraries.navigation.internal.wu.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.t;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aj f38899a;

    public j(aj ajVar) {
        this.f38899a = ajVar;
    }

    private static bh f(o oVar) {
        final com.google.android.libraries.navigation.internal.vw.b bVar = new com.google.android.libraries.navigation.internal.vw.b(oVar, null);
        ac acVar = ac.INSTANCE;
        oVar.e(acVar, new com.google.android.libraries.navigation.internal.lw.g() { // from class: com.google.android.libraries.navigation.internal.vw.a
            @Override // com.google.android.libraries.navigation.internal.lw.g
            public final void a(o oVar2) {
                boolean z6 = ((u) oVar2).f28598d;
                b bVar2 = bVar;
                if (z6) {
                    bVar2.cancel(false);
                    return;
                }
                if (oVar2.d()) {
                    bVar2.d(oVar2.c());
                    return;
                }
                Exception excB = oVar2.b();
                if (excB == null) {
                    throw new IllegalStateException();
                }
                bVar2.an(excB);
            }
        });
        return com.google.android.libraries.navigation.internal.ze.c.i(bVar, l.class, new t() { // from class: com.google.android.libraries.navigation.internal.wq.i
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                l lVar = (l) obj;
                throw new g(lVar.f27920a.f27911e, lVar.getMessage(), lVar);
            }
        }, acVar);
    }

    @Override // com.google.android.libraries.navigation.internal.wq.f
    public final bh a(final String str) {
        ar.q(str);
        bj bjVar = new bj();
        bjVar.f28040a = new bd() { // from class: com.google.android.libraries.navigation.internal.ls.ad
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.libraries.navigation.internal.lt.h) ((com.google.android.libraries.navigation.internal.lt.i) obj).u()).e(new ai((com.google.android.libraries.navigation.internal.lw.r) obj2), str);
            }
        };
        return f(this.f38899a.e(bjVar.a()));
    }

    @Override // com.google.android.libraries.navigation.internal.wq.f
    public final bh b(final String str, String str2) {
        ar.q(str);
        final String str3 = "";
        ar.q("");
        bj bjVar = new bj();
        bjVar.f28040a = new bd(str, str3) { // from class: com.google.android.libraries.navigation.internal.ls.z

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f28538a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f28539b = "";

            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.libraries.navigation.internal.lt.h) ((com.google.android.libraries.navigation.internal.lt.i) obj).u()).h(new ai((com.google.android.libraries.navigation.internal.lw.r) obj2), this.f28538a, this.f28539b);
            }
        };
        return f(this.f38899a.e(bjVar.a()).a(ac.INSTANCE, new com.google.android.libraries.navigation.internal.lw.a() { // from class: com.google.android.libraries.navigation.internal.wq.h
            @Override // com.google.android.libraries.navigation.internal.lw.a
            public final Object a(o oVar) {
                int i7;
                e eVar;
                com.google.android.libraries.navigation.internal.ls.c cVar = (com.google.android.libraries.navigation.internal.ls.c) oVar.c();
                a aVar = (a) b.f38874a.q();
                String str4 = cVar.f28491a;
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                b bVar = (b) aVar.f15117b;
                str4.getClass();
                bVar.f38876b |= 1;
                bVar.f38877c = str4;
                String str5 = cVar.f28493c;
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                b bVar2 = (b) aVar.f15117b;
                str5.getClass();
                bVar2.f38876b |= 4;
                bVar2.f38879e = str5;
                boolean z6 = cVar.f28496f;
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                bi biVar = aVar.f15117b;
                b bVar3 = (b) biVar;
                bVar3.f38876b |= 8;
                bVar3.f38882h = z6;
                long j7 = cVar.f28497g;
                if (!biVar.G()) {
                    aVar.x();
                }
                b bVar4 = (b) aVar.f15117b;
                bVar4.f38876b |= 16;
                bVar4.f38883i = j7;
                byte[] bArr = cVar.f28492b;
                int i8 = 2;
                if (bArr != null) {
                    x xVarT = x.t(bArr);
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    b bVar5 = (b) aVar.f15117b;
                    bVar5.f38876b |= 2;
                    bVar5.f38878d = xVarT;
                }
                com.google.android.libraries.navigation.internal.ls.a[] aVarArr = cVar.f28494d;
                int length = aVarArr.length;
                int i9 = 0;
                while (i9 < length) {
                    com.google.android.libraries.navigation.internal.ls.a aVar2 = aVarArr[i9];
                    com.google.android.libraries.navigation.internal.ls.o[] oVarArr = aVar2.f28474b;
                    int length2 = oVarArr.length;
                    int i10 = 0;
                    while (i10 < length2) {
                        com.google.android.libraries.navigation.internal.ls.o oVar2 = oVarArr[i10];
                        int i11 = oVar2.f28525g;
                        if (i11 == 1) {
                            i7 = i8;
                            c cVar2 = (c) e.f38891a.q();
                            String str6 = oVar2.f28519a;
                            if (!cVar2.f15117b.G()) {
                                cVar2.x();
                            }
                            e eVar2 = (e) cVar2.f15117b;
                            str6.getClass();
                            eVar2.f38893b |= 1;
                            eVar2.f38896e = str6;
                            if (oVar2.f28525g != 1) {
                                throw new IllegalArgumentException("Not a long type");
                            }
                            long j8 = oVar2.f28520b;
                            if (!cVar2.f15117b.G()) {
                                cVar2.x();
                            }
                            e eVar3 = (e) cVar2.f15117b;
                            eVar3.f38894c = 1;
                            eVar3.f38895d = Long.valueOf(j8);
                            eVar = (e) cVar2.v();
                        } else if (i11 != i8) {
                            if (i11 == 3) {
                                c cVar3 = (c) e.f38891a.q();
                                String str7 = oVar2.f28519a;
                                if (!cVar3.f15117b.G()) {
                                    cVar3.x();
                                }
                                e eVar4 = (e) cVar3.f15117b;
                                str7.getClass();
                                eVar4.f38893b |= 1;
                                eVar4.f38896e = str7;
                                if (oVar2.f28525g != 3) {
                                    throw new IllegalArgumentException("Not a double type");
                                }
                                double d7 = oVar2.f28522d;
                                if (!cVar3.f15117b.G()) {
                                    cVar3.x();
                                }
                                e eVar5 = (e) cVar3.f15117b;
                                eVar5.f38894c = 3;
                                eVar5.f38895d = Double.valueOf(d7);
                                eVar = (e) cVar3.v();
                            } else if (i11 == 4) {
                                c cVar4 = (c) e.f38891a.q();
                                String str8 = oVar2.f28519a;
                                if (!cVar4.f15117b.G()) {
                                    cVar4.x();
                                }
                                e eVar6 = (e) cVar4.f15117b;
                                str8.getClass();
                                eVar6.f38893b |= 1;
                                eVar6.f38896e = str8;
                                if (oVar2.f28525g != 4) {
                                    throw new IllegalArgumentException("Not a String type");
                                }
                                String str9 = oVar2.f28523e;
                                ba.j(str9);
                                if (!cVar4.f15117b.G()) {
                                    cVar4.x();
                                }
                                e eVar7 = (e) cVar4.f15117b;
                                eVar7.f38894c = 4;
                                eVar7.f38895d = str9;
                                eVar = (e) cVar4.v();
                            } else {
                                if (i11 != 5) {
                                    throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i11, "Unrecognized flag type: "));
                                }
                                c cVar5 = (c) e.f38891a.q();
                                String str10 = oVar2.f28519a;
                                if (!cVar5.f15117b.G()) {
                                    cVar5.x();
                                }
                                e eVar8 = (e) cVar5.f15117b;
                                str10.getClass();
                                eVar8.f38893b |= 1;
                                eVar8.f38896e = str10;
                                if (oVar2.f28525g != 5) {
                                    throw new IllegalArgumentException("Not a bytes type");
                                }
                                byte[] bArr2 = oVar2.f28524f;
                                ba.j(bArr2);
                                x xVarT2 = x.t(bArr2);
                                if (!cVar5.f15117b.G()) {
                                    cVar5.x();
                                }
                                e eVar9 = (e) cVar5.f15117b;
                                eVar9.f38894c = 5;
                                eVar9.f38895d = xVarT2;
                                eVar = (e) cVar5.v();
                            }
                            i7 = 2;
                        } else {
                            c cVar6 = (c) e.f38891a.q();
                            String str11 = oVar2.f28519a;
                            if (!cVar6.f15117b.G()) {
                                cVar6.x();
                            }
                            e eVar10 = (e) cVar6.f15117b;
                            str11.getClass();
                            eVar10.f38893b |= 1;
                            eVar10.f38896e = str11;
                            i7 = 2;
                            if (oVar2.f28525g != 2) {
                                throw new IllegalArgumentException("Not a boolean type");
                            }
                            boolean z7 = oVar2.f28521c;
                            if (!cVar6.f15117b.G()) {
                                cVar6.x();
                            }
                            e eVar11 = (e) cVar6.f15117b;
                            eVar11.f38894c = 2;
                            eVar11.f38895d = Boolean.valueOf(z7);
                            eVar = (e) cVar6.v();
                        }
                        if (!aVar.f15117b.G()) {
                            aVar.x();
                        }
                        b bVar6 = (b) aVar.f15117b;
                        eVar.getClass();
                        bz bzVar = bVar6.f38880f;
                        if (!bzVar.c()) {
                            bVar6.f38880f = bi.y(bzVar);
                        }
                        bVar6.f38880f.add(eVar);
                        i10++;
                        i8 = i7;
                    }
                    int i12 = i8;
                    String[] strArr = aVar2.f28475c;
                    if (strArr != null) {
                        for (String str12 : strArr) {
                            if (!aVar.f15117b.G()) {
                                aVar.x();
                            }
                            b bVar7 = (b) aVar.f15117b;
                            str12.getClass();
                            bz bzVar2 = bVar7.f38881g;
                            if (!bzVar2.c()) {
                                bVar7.f38881g = bi.y(bzVar2);
                            }
                            bVar7.f38881g.add(str12);
                        }
                    }
                    i9++;
                    i8 = i12;
                }
                return (b) aVar.v();
            }
        }));
    }

    @Override // com.google.android.libraries.navigation.internal.wq.f
    public final bh c() {
        bj bjVar = new bj();
        final aj ajVar = this.f38899a;
        bjVar.f28040a = new bd() { // from class: com.google.android.libraries.navigation.internal.ls.y
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.libraries.navigation.internal.lt.h) ((com.google.android.libraries.navigation.internal.lt.i) obj).u()).f(new af((com.google.android.libraries.navigation.internal.lw.r) obj2));
            }
        };
        bjVar.f28041b = new com.google.android.libraries.navigation.internal.ku.d[]{n.f28517h};
        bjVar.b();
        return f(ajVar.e(bjVar.a()));
    }

    @Override // com.google.android.libraries.navigation.internal.wq.f
    public final bh d(am amVar) throws Throwable {
        BufferedReader bufferedReader;
        final aj ajVar = this.f38899a;
        final aq aqVarB = com.google.android.libraries.navigation.internal.kw.ar.b(amVar, ajVar.f27933h, com.google.android.libraries.navigation.internal.lt.i.class.getSimpleName());
        if (com.google.android.libraries.navigation.internal.ld.j.f28267a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                com.google.android.libraries.navigation.internal.ld.j.f28267a = Application.getProcessName();
            } else {
                int iMyPid = com.google.android.libraries.navigation.internal.ld.j.f28268b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    com.google.android.libraries.navigation.internal.ld.j.f28268b = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        String strJ = com.google.android.libraries.navigation.internal.b.b.j(iMyPid, "/proc/", "/cmdline");
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(strJ));
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            try {
                                String line = bufferedReader.readLine();
                                ba.j(line);
                                strTrim = line.trim();
                            } catch (IOException unused) {
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader;
                                com.google.android.libraries.navigation.internal.ld.h.a(bufferedReader2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th2;
                        }
                    } catch (IOException unused2) {
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    com.google.android.libraries.navigation.internal.ld.h.a(bufferedReader);
                }
                com.google.android.libraries.navigation.internal.ld.j.f28267a = strTrim;
            }
        }
        final String str = com.google.android.libraries.navigation.internal.ld.j.f28267a;
        if (str == null) {
            str = "__PH_INTERNAL__NO_PROCESS__";
        }
        bd bdVar = new bd() { // from class: com.google.android.libraries.navigation.internal.ls.aa
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.libraries.navigation.internal.lt.h) ((com.google.android.libraries.navigation.internal.lt.i) obj).u()).g(str, new ah(aqVarB));
            }
        };
        bd bdVar2 = new bd() { // from class: com.google.android.libraries.navigation.internal.ls.ab
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) {
                int i7 = aj.f28490a;
            }
        };
        bb bbVar = new bb();
        bbVar.f28020c = aqVarB;
        bbVar.f28018a = bdVar;
        bbVar.f28019b = bdVar2;
        bbVar.f28021d = new com.google.android.libraries.navigation.internal.ku.d[]{n.f28512c};
        bbVar.f28022e = false;
        return f(ajVar.f(bbVar.a()));
    }

    @Override // com.google.android.libraries.navigation.internal.wq.f
    public final bh e(String str, int i7, String[] strArr) {
        ar.q(str);
        return f(this.f38899a.a(str, i7, strArr));
    }
}
