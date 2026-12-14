package com.google.android.libraries.geo.mapcore.renderer;

import android.os.Process;
import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class bj extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bk f4607a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(bk bkVar, String str) {
        super(str);
        this.f4607a = bkVar;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:167:0x0251 A[Catch: all -> 0x01ca, InterruptedException -> 0x0340, TryCatch #17 {InterruptedException -> 0x0340, all -> 0x01ca, blocks: (B:13:0x0020, B:18:0x0030, B:132:0x01c3, B:136:0x01cf, B:138:0x01d3, B:139:0x01f2, B:141:0x01fa, B:144:0x0202, B:146:0x0212, B:157:0x0238, B:164:0x024c, B:147:0x0216, B:167:0x0251, B:171:0x0265, B:173:0x0271, B:175:0x0278, B:176:0x0287, B:178:0x029b, B:180:0x029f, B:183:0x02a4, B:185:0x02aa, B:189:0x02b8, B:196:0x02c3, B:208:0x02ec, B:211:0x02f4, B:197:0x02c4, B:200:0x02dc, B:203:0x02e2, B:206:0x02e8, B:154:0x0222, B:155:0x0223, B:156:0x0229, B:229:0x032a, B:232:0x032d), top: B:274:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0262  */
    /* JADX WARN: Code duplicated, block: B:170:0x0264  */
    /* JADX WARN: Code duplicated, block: B:173:0x0271 A[Catch: all -> 0x01ca, InterruptedException -> 0x0340, TryCatch #17 {InterruptedException -> 0x0340, all -> 0x01ca, blocks: (B:13:0x0020, B:18:0x0030, B:132:0x01c3, B:136:0x01cf, B:138:0x01d3, B:139:0x01f2, B:141:0x01fa, B:144:0x0202, B:146:0x0212, B:157:0x0238, B:164:0x024c, B:147:0x0216, B:167:0x0251, B:171:0x0265, B:173:0x0271, B:175:0x0278, B:176:0x0287, B:178:0x029b, B:180:0x029f, B:183:0x02a4, B:185:0x02aa, B:189:0x02b8, B:196:0x02c3, B:208:0x02ec, B:211:0x02f4, B:197:0x02c4, B:200:0x02dc, B:203:0x02e2, B:206:0x02e8, B:154:0x0222, B:155:0x0223, B:156:0x0229, B:229:0x032a, B:232:0x032d), top: B:274:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x02c4 A[Catch: all -> 0x01ca, InterruptedException -> 0x0340, TryCatch #17 {InterruptedException -> 0x0340, all -> 0x01ca, blocks: (B:13:0x0020, B:18:0x0030, B:132:0x01c3, B:136:0x01cf, B:138:0x01d3, B:139:0x01f2, B:141:0x01fa, B:144:0x0202, B:146:0x0212, B:157:0x0238, B:164:0x024c, B:147:0x0216, B:167:0x0251, B:171:0x0265, B:173:0x0271, B:175:0x0278, B:176:0x0287, B:178:0x029b, B:180:0x029f, B:183:0x02a4, B:185:0x02aa, B:189:0x02b8, B:196:0x02c3, B:208:0x02ec, B:211:0x02f4, B:197:0x02c4, B:200:0x02dc, B:203:0x02e2, B:206:0x02e8, B:154:0x0222, B:155:0x0223, B:156:0x0229, B:229:0x032a, B:232:0x032d), top: B:274:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x02da  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:210:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:217:0x0310 A[Catch: all -> 0x0047, TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:19:0x0031, B:21:0x0035, B:31:0x004a, B:33:0x0052, B:130:0x01c0, B:34:0x005d, B:36:0x0063, B:38:0x006a, B:40:0x0070, B:42:0x0077, B:46:0x0085, B:48:0x0089, B:49:0x008c, B:51:0x0090, B:53:0x0094, B:55:0x0098, B:56:0x009b, B:57:0x00a2, B:59:0x00a6, B:61:0x00aa, B:63:0x00b1, B:64:0x00b7, B:66:0x00bd, B:68:0x00c1, B:93:0x013c, B:112:0x018a, B:111:0x0187, B:113:0x018b, B:115:0x018f, B:117:0x0193, B:118:0x0197, B:120:0x019b, B:122:0x019f, B:123:0x01a8, B:127:0x01b6, B:214:0x0305, B:217:0x0310, B:227:0x0328, B:226:0x0325, B:44:0x007b, B:69:0x00c7, B:71:0x00d5, B:73:0x00e1, B:75:0x00ef, B:77:0x00f9, B:80:0x0106, B:82:0x010a, B:84:0x0117, B:87:0x0128, B:89:0x012c, B:91:0x0132, B:96:0x0142, B:97:0x015e, B:86:0x011d, B:98:0x015f, B:99:0x0166, B:100:0x0167, B:101:0x016e, B:102:0x016f, B:103:0x0176, B:104:0x0177, B:105:0x017e, B:222:0x031f, B:107:0x0181, B:215:0x030b), top: B:258:0x0031, inners: #2, #3, #5, #13 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.libraries.geo.mapcore.renderer.bk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v23, types: [com.google.android.libraries.geo.mapcore.renderer.ah, com.google.android.libraries.geo.mapcore.renderer.ai] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z6;
        ?? r6;
        ?? r7;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        ?? r10;
        int i7;
        int i8;
        ?? r8;
        Runnable runnable;
        ?? r14;
        ?? r9;
        ?? r17;
        ?? r18;
        ah ahVar;
        Object obj;
        Object obj2;
        Object obj3;
        dr drVar;
        ds dsVar;
        ah ahVar2;
        boolean z11;
        Object obj4;
        ?? r15;
        com.google.android.libraries.navigation.internal.nk.d dVarB;
        boolean z12;
        boolean z13;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r16 = this.f4607a;
        try {
            synchronized (r16) {
                Process.setThreadPriority(r16.f4621n);
                z6 = true;
                try {
                    synchronized (r16) {
                        r6 = 0;
                        r16.f4616i = false;
                        r16.f4617j = false;
                    }
                    if (runnable != null) {
                        runnable.run();
                        r17 = r9;
                    } else {
                        if (z8 || (obj4 = r16.f4630w) == null) {
                            r18 = r9;
                        } else {
                            ah ahVar3 = r16.f4629v;
                            com.google.android.libraries.navigation.internal.ya.ar.q(ahVar3);
                            dr drVar2 = r16.f4632y;
                            com.google.android.libraries.navigation.internal.ya.ar.q(drVar2);
                            dp dpVar = r16.f4633z;
                            com.google.android.libraries.navigation.internal.ya.ar.q(dpVar);
                            dq dqVar = r16.A;
                            com.google.android.libraries.navigation.internal.ya.ar.q(dqVar);
                            r16.m();
                            ?? r19 = r9;
                            try {
                                ds dsVarF = ahVar3.f(drVar2, dpVar, obj4, new int[]{12344});
                                r16.B = dsVarF;
                                if (dsVarF == null || dsVarF == ahVar3.g()) {
                                    r16.B = null;
                                    ahVar3.a();
                                } else {
                                    ds dsVar2 = r16.B;
                                    com.google.android.libraries.navigation.internal.ya.ar.q(dsVar2);
                                    ds dsVar3 = r16.B;
                                    com.google.android.libraries.navigation.internal.ya.ar.q(dsVar3);
                                    if (ahVar3.j(drVar2, dsVar2, dsVar3, dqVar)) {
                                        synchronized (r16) {
                                            r16.f4618k = true;
                                            r16.notifyAll();
                                        }
                                        z8 = false;
                                        r18 = r19;
                                    } else {
                                        ahVar3.a();
                                    }
                                }
                            } catch (IllegalArgumentException unused) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1278)).p("Could not create window surface.");
                            }
                            synchronized (r16) {
                                r16.f4618k = true;
                                r16.f4614g = true;
                                r16.notifyAll();
                                r17 = r19;
                            }
                        }
                        if (z9) {
                            ahVar2 = r16.f4629v;
                            com.google.android.libraries.navigation.internal.ya.ar.r(ahVar2, "Trying to call onSurfaceCreated but EGL hasn't been initialized");
                            if (ahVar2.c() != ahVar2.d()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            com.google.android.libraries.navigation.internal.ya.ar.l(z11, "Trying to call onSurfaceCreated with no current context");
                            r16.f4631x.e();
                        }
                        if (z10) {
                            r16.f4631x.d(i7, i8);
                        }
                        if (r14 != 0) {
                            r16.f4631x.j();
                            r8 = r18;
                            r6 = 0;
                            z6 = true;
                            z9 = false;
                            z10 = false;
                        } else {
                            r16.f4624q.set(true);
                            r16.f4631x.m();
                            r16.f4631x.c();
                            ahVar = r16.f4629v;
                            if (ahVar != null || (drVar = r16.f4632y) == null || (dsVar = r16.B) == null) {
                                com.google.android.libraries.navigation.internal.ye.h hVar = (com.google.android.libraries.navigation.internal.ye.h) bk.f4608a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1273);
                                obj = r16.f4629v;
                                if (obj == null) {
                                    obj = "<null>";
                                }
                                obj2 = r16.f4632y;
                                if (obj2 == null) {
                                    obj2 = "<null>";
                                }
                                obj3 = r16.B;
                                if (obj3 == null) {
                                    obj3 = "<null>";
                                }
                                hVar.y("swap() called without a valid egl / display / surface - %s %s %s", obj, obj2, obj3);
                            } else {
                                r7 = r7;
                                if (!ahVar.k(drVar, dsVar)) {
                                    int iA = r16.f4629v.a();
                                    r7 = r7;
                                    if (iA != 12288) {
                                        if (iA != 12302) {
                                            synchronized (r16) {
                                                r16.f4614g = true;
                                                r16.notifyAll();
                                            }
                                            r7 = r7;
                                        }
                                    }
                                }
                                r16.f4631x.b();
                                z7 = z7;
                                if (r10 != 0) {
                                    z7 = true;
                                }
                                r16.f4624q.set(false);
                                r6 = 0;
                                z9 = false;
                                z10 = false;
                                r8 = r18;
                                z6 = true;
                            }
                            r7 = 1;
                            r16.f4631x.b();
                            z7 = z7;
                            if (r10 != 0) {
                                z7 = true;
                            }
                            r16.f4624q.set(false);
                            r6 = 0;
                            z9 = false;
                            z10 = false;
                            r8 = r18;
                            z6 = true;
                        }
                    }
                    r8 = r17;
                    r6 = 0;
                    z6 = true;
                } catch (InterruptedException unused2) {
                    synchronized (r16) {
                        r16.o();
                        r16.n();
                        r16.f4610c = true;
                        r16.notifyAll();
                        return;
                    }
                } catch (Throwable th) {
                    synchronized (r16) {
                        r16.o();
                        r16.n();
                        r16.f4610c = true;
                        r16.notifyAll();
                        throw th;
                    }
                }
            }
            while (true) {
                synchronized (r16) {
                    while (true) {
                        if (!r16.f4609b) {
                            if (!r16.f4626s.isEmpty()) {
                                runnable = (Runnable) r16.f4626s.remove(r6);
                                r14 = r6;
                                r9 = r8;
                                r7 = r7;
                                z7 = z7;
                                r10 = r10;
                                break;
                            }
                            boolean z14 = r16.f4612e;
                            boolean z15 = r16.f4611d;
                            if (z14 != z15) {
                                r16.f4612e = z15;
                                r16.notifyAll();
                                r15 = z15;
                            } else {
                                r15 = r6;
                            }
                            int i9 = r16.f4622o;
                            if (i9 != r16.f4621n) {
                                r16.f4621n = i9;
                                Process.setThreadPriority(i9);
                            }
                            if (r7 != 0 || r16.f4628u) {
                                r16.o();
                                r16.n();
                                r16.f4628u = r6;
                            }
                            if (r15 != 0 && r16.f4617j) {
                                r16.o();
                            }
                            if (!r16.f4613f && !r16.f4615h) {
                                if (r16.f4617j) {
                                    r16.o();
                                }
                                r16.f4615h = z6;
                                r16.f4614g = r6;
                                r16.notifyAll();
                            }
                            if (r16.f4613f && r16.f4615h) {
                                r16.f4615h = r6;
                                r16.notifyAll();
                            }
                            if (z7) {
                                r16.f4625r = z6;
                                r16.notifyAll();
                                r10 = r6;
                            }
                            r8 = r8;
                            if (!r16.q()) {
                                if (r8 != 0 && r16.p()) {
                                    ?? r20 = r6;
                                    z12 = r20 == true ? 1 : 0;
                                    z13 = z6;
                                    r13 = r8;
                                    r12 = r20;
                                    r11 = r10;
                                    runnable = null;
                                    r9 = r13;
                                    r7 = r12;
                                    z7 = z12;
                                    r10 = r11;
                                    r14 = z13;
                                    break;
                                }
                                ?? r21 = r6;
                                dVarB = com.google.android.libraries.navigation.internal.nk.e.b("waitForFrame");
                                try {
                                    r16.wait();
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                    r6 = r21 == true ? 1 : 0;
                                    r7 = r6 == true ? 1 : 0;
                                    z7 = r7 == true ? 1 : 0;
                                    z6 = true;
                                } catch (Throwable th2) {
                                    if (dVarB == null) {
                                        throw th2;
                                    }
                                    try {
                                        Trace.endSection();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            } else {
                                if (!r16.f4616i) {
                                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("GLViewThreadImpl.getEglContext");
                                    try {
                                        ?? A = r16.f4631x.a().a();
                                        r16.f4629v = A;
                                        if (A == 0) {
                                            throw new RuntimeException("EGLContext.getEGL failed");
                                        }
                                        dr drVarN = A.n();
                                        r16.f4632y = drVarN;
                                        if (drVarN == A.e()) {
                                            throw new RuntimeException("eglGetDisplay failed");
                                        }
                                        dr drVar3 = r16.f4632y;
                                        com.google.android.libraries.navigation.internal.ya.ar.q(drVar3);
                                        if (!A.i(drVar3, new int[2])) {
                                            throw new RuntimeException("eglInitialize failed");
                                        }
                                        dp dpVarR = r16.r(8, 8, 8);
                                        r16.f4633z = dpVarR;
                                        if (dpVarR == null) {
                                            r16.f4633z = r16.r(5, 6, 5);
                                        }
                                        dp dpVar2 = r16.f4633z;
                                        if (dpVar2 == null) {
                                            throw new IllegalArgumentException("eglChooseConfig failed");
                                        }
                                        r16.f4631x.n();
                                        dq dqVarS = r16.s(A, dpVar2);
                                        r16.A = dqVarS;
                                        if (dqVarS == null || dqVarS == A.d()) {
                                            dp dpVar3 = r16.f4633z;
                                            com.google.android.libraries.navigation.internal.ya.ar.q(dpVar3);
                                            r16.A = r16.s(A, dpVar3);
                                        }
                                        dq dqVar2 = r16.A;
                                        if (dqVar2 == null || dqVar2 == A.d()) {
                                            r16.A = null;
                                            throw new AssertionError("eglCreateContext failed, error " + A.a());
                                        }
                                        r16.B = null;
                                        r16.f4616i = z6;
                                        r16.notifyAll();
                                        if (dVarB2 != null) {
                                            Trace.endSection();
                                        }
                                        z9 = z6;
                                    } catch (Throwable th4) {
                                        if (dVarB2 == null) {
                                            throw th4;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th4;
                                        } catch (Throwable th5) {
                                            th4.addSuppressed(th5);
                                            throw th4;
                                        }
                                    }
                                }
                                if (r16.f4616i && !r16.f4617j) {
                                    r16.f4617j = z6;
                                    z8 = z6;
                                    z10 = z8;
                                }
                                if (r16.f4617j) {
                                    ?? r110 = r10;
                                    if (r16.f4627t) {
                                        i7 = r16.f4619l;
                                        i8 = r16.f4620m;
                                        r16.f4627t = r6;
                                        z8 = z6;
                                        z10 = z8;
                                        r110 = z10;
                                    }
                                    r16.notifyAll();
                                    r16.f4623p = r6;
                                    ?? r22 = r6;
                                    boolean z16 = r22 == true ? 1 : 0;
                                    boolean z17 = z16 ? 1 : 0;
                                    z13 = z17 ? 1 : 0;
                                    r13 = r22;
                                    r12 = z16;
                                    z12 = z17;
                                    r11 = r110;
                                } else {
                                    r8 = r6;
                                    if (r8 != 0) {
                                    }
                                    ?? r23 = r6;
                                    dVarB = com.google.android.libraries.navigation.internal.nk.e.b("waitForFrame");
                                    r16.wait();
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                    r6 = r23 == true ? 1 : 0;
                                    r7 = r6 == true ? 1 : 0;
                                    z7 = r7 == true ? 1 : 0;
                                    z6 = true;
                                }
                                runnable = null;
                                r9 = r13;
                                r7 = r12;
                                z7 = z12;
                                r10 = r11;
                                r14 = z13;
                                break;
                            }
                        } else {
                            synchronized (r16) {
                                r16.o();
                                r16.n();
                                r16.f4610c = z6;
                                r16.notifyAll();
                            }
                        }
                    }
                    if (runnable != null) {
                        runnable.run();
                        r17 = r9;
                    } else {
                        if (z8) {
                        }
                        r18 = r9;
                        if (z9) {
                            ahVar2 = r16.f4629v;
                            com.google.android.libraries.navigation.internal.ya.ar.r(ahVar2, "Trying to call onSurfaceCreated but EGL hasn't been initialized");
                            if (ahVar2.c() != ahVar2.d()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            com.google.android.libraries.navigation.internal.ya.ar.l(z11, "Trying to call onSurfaceCreated with no current context");
                            r16.f4631x.e();
                        }
                        if (z10) {
                            r16.f4631x.d(i7, i8);
                        }
                        if (r14 != 0) {
                            r16.f4631x.j();
                            r8 = r18;
                            r6 = 0;
                            z6 = true;
                            z9 = false;
                            z10 = false;
                        } else {
                            r16.f4624q.set(true);
                            r16.f4631x.m();
                            r16.f4631x.c();
                            ahVar = r16.f4629v;
                            if (ahVar != null) {
                                com.google.android.libraries.navigation.internal.ye.h hVar2 = (com.google.android.libraries.navigation.internal.ye.h) bk.f4608a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1273);
                                obj = r16.f4629v;
                                if (obj == null) {
                                    obj = "<null>";
                                }
                                obj2 = r16.f4632y;
                                if (obj2 == null) {
                                    obj2 = "<null>";
                                }
                                obj3 = r16.B;
                                if (obj3 == null) {
                                    obj3 = "<null>";
                                }
                                hVar2.y("swap() called without a valid egl / display / surface - %s %s %s", obj, obj2, obj3);
                                r7 = 1;
                            } else {
                                com.google.android.libraries.navigation.internal.ye.h hVar3 = (com.google.android.libraries.navigation.internal.ye.h) bk.f4608a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1273);
                                obj = r16.f4629v;
                                if (obj == null) {
                                    obj = "<null>";
                                }
                                obj2 = r16.f4632y;
                                if (obj2 == null) {
                                    obj2 = "<null>";
                                }
                                obj3 = r16.B;
                                if (obj3 == null) {
                                    obj3 = "<null>";
                                }
                                hVar3.y("swap() called without a valid egl / display / surface - %s %s %s", obj, obj2, obj3);
                                r7 = 1;
                            }
                            r16.f4631x.b();
                            z7 = z7;
                            if (r10 != 0) {
                                z7 = true;
                            }
                            r16.f4624q.set(false);
                            r6 = 0;
                            z9 = false;
                            z10 = false;
                            r8 = r18;
                            z6 = true;
                        }
                    }
                    r8 = r17;
                    r6 = 0;
                    z6 = true;
                }
                return;
            }
        } catch (SecurityException unused3) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) bk.f4608a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalArgumentException("You don't have permission to set thread GlViewThreadImpl priority"))).F((char) 1275)).o();
        }
        r7 = 0;
        z7 = false;
        z8 = false;
        z9 = false;
        z10 = false;
        r10 = 0;
        i7 = 0;
        i8 = 0;
        r8 = 1;
    }
}
