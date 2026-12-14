package com.google.android.libraries.navigation.internal.gb;

import com.google.android.libraries.navigation.internal.afc.cj;
import com.google.android.libraries.navigation.internal.afc.em;
import com.google.android.libraries.navigation.internal.afc.ep;
import com.google.android.libraries.navigation.internal.afc.eq;
import com.google.android.libraries.navigation.internal.afc.et;
import com.google.android.libraries.navigation.internal.afc.gw;
import com.google.android.libraries.navigation.internal.kd.al;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class k implements p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24682c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gb.k");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public et f24683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f24684b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f24685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private cj f24686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.wo.b f24688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h f24689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f24690i;

    public k(int i7) {
        this(i7, null, null);
    }

    private final synchronized Object s(Object obj) {
        Object objRemove;
        objRemove = this.f24683a.remove(obj);
        if (objRemove != null) {
            this.f24687f -= this.f24686e.b(obj);
            n(obj, objRemove);
        }
        return objRemove;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final String a() {
        return "numItems: " + c() + " measuredSize: " + b();
    }

    public final synchronized int b() {
        return this.f24687f;
    }

    public final synchronized int c() {
        return this.f24683a.f19823k;
    }

    public int d(Object obj) {
        return 1;
    }

    public final synchronized Object e(Object obj) {
        Object obj2;
        obj2 = this.f24683a.get(obj);
        l(obj2);
        o(obj, obj2);
        return obj2;
    }

    public synchronized Object f(Object obj) {
        Object obj2;
        try {
            et etVar = this.f24683a;
            obj2 = null;
            if (obj != null) {
                Object[] objArr = etVar.f19813a;
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & etVar.f19815c;
                Object obj3 = objArr[iE];
                if (obj3 != null) {
                    if (!obj.equals(obj3)) {
                        while (true) {
                            iE = (iE + 1) & etVar.f19815c;
                            Object obj4 = objArr[iE];
                            if (obj4 == null) {
                                break;
                            }
                            if (obj.equals(obj4)) {
                                etVar.o(iE);
                                obj2 = etVar.f19814b[iE];
                                break;
                            }
                        }
                    } else {
                        etVar.o(iE);
                        obj2 = etVar.f19814b[iE];
                    }
                }
            } else if (etVar.f19816d) {
                etVar.o(etVar.f19820h);
                obj2 = etVar.f19814b[etVar.f19820h];
            }
            l(obj2);
            o(obj, obj2);
        } catch (Throwable th) {
            throw th;
        }
        return obj2;
    }

    public final synchronized Object g(Object obj) {
        return s(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final synchronized void h(float f7) {
        float f8 = 0.5f;
        if (f7 < 0.0f) {
            try {
                ((com.google.android.libraries.navigation.internal.ye.h) f24682c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(467)).s("fraction %f < 0", Float.valueOf(f7));
                f7 = 0.5f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f7 > 1.0f) {
            ((com.google.android.libraries.navigation.internal.ye.h) f24682c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(466)).s("fraction %f > 1", Float.valueOf(f7));
        } else {
            f8 = f7;
        }
        q((int) (b() * f8));
        et etVar = this.f24683a;
        etVar.t(etVar.f19823k);
        cj cjVar = this.f24686e;
        cjVar.v(cjVar.f19705h);
    }

    public final synchronized Collection i() {
        return new ArrayList(this.f24683a.values());
    }

    public final synchronized void j(int i7) {
        this.f24684b = i7;
    }

    public synchronized void k() {
        q(0);
    }

    public final synchronized void l(Object obj) {
        a aVar = this.f24690i;
        if (aVar != null) {
            if (obj != null) {
                aVar.a();
            } else {
                aVar.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:9:0x001d, B:11:0x0023, B:12:0x0038, B:14:0x003d, B:16:0x0041, B:37:0x00cf, B:39:0x00dd, B:40:0x00e0, B:17:0x004e, B:29:0x0089, B:31:0x0095, B:33:0x00bc, B:35:0x00c5, B:32:0x00a0, B:18:0x0053, B:20:0x0064, B:22:0x006a, B:23:0x0072, B:25:0x007a, B:27:0x0080), top: B:45:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:9:0x001d, B:11:0x0023, B:12:0x0038, B:14:0x003d, B:16:0x0041, B:37:0x00cf, B:39:0x00dd, B:40:0x00e0, B:17:0x004e, B:29:0x0089, B:31:0x0095, B:33:0x00bc, B:35:0x00c5, B:32:0x00a0, B:18:0x0053, B:20:0x0064, B:22:0x006a, B:23:0x0072, B:25:0x007a, B:27:0x0080), top: B:45:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:9:0x001d, B:11:0x0023, B:12:0x0038, B:14:0x003d, B:16:0x0041, B:37:0x00cf, B:39:0x00dd, B:40:0x00e0, B:17:0x004e, B:29:0x0089, B:31:0x0095, B:33:0x00bc, B:35:0x00c5, B:32:0x00a0, B:18:0x0053, B:20:0x0064, B:22:0x006a, B:23:0x0072, B:25:0x007a, B:27:0x0080), top: B:45:0x0001 }] */
    public final synchronized void m(Object obj, Object obj2) {
        int i7;
        Object objL;
        int i8;
        int i9;
        try {
            if (obj2 == null) {
                ((com.google.android.libraries.navigation.internal.ye.h) f24682c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(469)).s("insert() was invoked with null value. key is %s", obj);
                return;
            }
            int iD = d(obj2);
            if (iD <= 0) {
                ((com.google.android.libraries.navigation.internal.ye.h) f24682c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(468)).w("Entry %s has illegal size %d", obj2, iD);
            }
            et etVar = this.f24683a;
            if (obj != null) {
                Object[] objArr = etVar.f19813a;
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & etVar.f19815c;
                Object obj3 = objArr[iE];
                if (obj3 != null) {
                    if (obj3.equals(obj)) {
                        etVar.o(iE);
                        objL = etVar.l(iE, obj2);
                    } else {
                        while (true) {
                            iE = (iE + 1) & etVar.f19815c;
                            Object obj4 = objArr[iE];
                            if (obj4 != null) {
                                if (obj4.equals(obj)) {
                                    etVar.o(iE);
                                    objL = etVar.l(iE, obj2);
                                }
                            }
                        }
                    }
                }
                i7 = iE;
                etVar.f19813a[i7] = obj;
                etVar.f19814b[i7] = obj2;
                i8 = etVar.f19823k;
                if (i8 == 0) {
                    etVar.f19818f = i7;
                    etVar.f19817e = i7;
                    etVar.f19819g[i7] = -1;
                } else {
                    long[] jArr = etVar.f19819g;
                    int i10 = etVar.f19818f;
                    long j7 = jArr[i10];
                    jArr[i10] = j7 ^ (((((long) i7) & 4294967295L) ^ j7) & 4294967295L);
                    jArr[i7] = ((((long) i10) & 4294967295L) << 32) | 4294967295L;
                    etVar.f19818f = i7;
                }
                i9 = i8 + 1;
                etVar.f19823k = i9;
                if (i8 >= etVar.f19821i) {
                    etVar.p(com.google.android.libraries.navigation.internal.aew.e.a(i9, 0.75f));
                }
                objL = null;
            } else if (etVar.f19816d) {
                etVar.o(etVar.f19820h);
                objL = etVar.l(etVar.f19820h, obj2);
            } else {
                etVar.f19816d = true;
                i7 = etVar.f19820h;
                etVar.f19813a[i7] = obj;
                etVar.f19814b[i7] = obj2;
                i8 = etVar.f19823k;
                if (i8 == 0) {
                    etVar.f19818f = i7;
                    etVar.f19817e = i7;
                    etVar.f19819g[i7] = -1;
                } else {
                    long[] jArr2 = etVar.f19819g;
                    int i11 = etVar.f19818f;
                    long j8 = jArr2[i11];
                    jArr2[i11] = j8 ^ (((((long) i7) & 4294967295L) ^ j8) & 4294967295L);
                    jArr2[i7] = ((((long) i11) & 4294967295L) << 32) | 4294967295L;
                    etVar.f19818f = i7;
                }
                i9 = i8 + 1;
                etVar.f19823k = i9;
                if (i8 >= etVar.f19821i) {
                    etVar.p(com.google.android.libraries.navigation.internal.aew.e.a(i9, 0.75f));
                }
                objL = null;
            }
            this.f24687f = (this.f24687f - this.f24686e.a(obj, iD)) + iD;
            if (objL != null) {
                n(obj, objL);
            }
            p(obj, obj2);
            q(this.f24684b);
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void n(Object obj, Object obj2) {
    }

    protected void o(Object obj, Object obj2) {
    }

    protected void p(Object obj, Object obj2) {
    }

    public final synchronized void q(int i7) {
        try {
            if (i7 != 0) {
                while (!this.f24683a.isEmpty() && this.f24687f > i7) {
                    g(this.f24683a.firstKey());
                }
                return;
            }
            this.f24686e = new cj();
            if (!this.f24683a.isEmpty()) {
                gw gwVarH = ((eq) this.f24683a.d()).aT();
                while (gwVarH.hasNext()) {
                    ep epVarB = ((em) gwVarH).next();
                    n(epVarB.getKey(), epVarB.getValue());
                    epVarB.getKey();
                    epVarB.getValue();
                    epVarB.getKey();
                    epVarB.getValue();
                }
            }
            this.f24683a = new et();
            this.f24687f = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean r() {
        return this.f24683a.isEmpty();
    }

    public k(int i7, h hVar, f fVar) {
        this(i7, hVar, fVar, null);
    }

    public k(int i7, h hVar, f fVar, com.google.android.libraries.navigation.internal.wo.b bVar) {
        com.google.android.libraries.navigation.internal.kc.a aVar;
        this.f24683a = new et();
        this.f24686e = new cj();
        this.f24684b = i7;
        this.f24685d = fVar;
        if (hVar == null) {
            this.f24689h = h.OTHER;
        } else {
            this.f24689h = hVar;
        }
        com.google.android.libraries.navigation.internal.wo.b bVarE = com.google.android.libraries.navigation.internal.wo.b.e(this.f24689h);
        this.f24688g = bVarE;
        if (bVar != null) {
            com.google.android.libraries.navigation.internal.wo.b bVarA = com.google.android.libraries.navigation.internal.wo.b.a(bVarE, com.google.android.libraries.navigation.internal.wo.b.d(": "));
            this.f24688g = bVarA;
            this.f24688g = com.google.android.libraries.navigation.internal.wo.b.a(bVarA, bVar);
        }
        if (fVar != null) {
            h hVar2 = this.f24689h;
            if (hVar2.B && (aVar = fVar.f24643c) != null) {
                this.f24690i = b.a(hVar2.A, h.ALL_LRU.A, al.f27398s, al.f27399t, aVar);
            }
        }
        if (fVar != null) {
            fVar.c(this, this.f24688g);
        }
    }
}
