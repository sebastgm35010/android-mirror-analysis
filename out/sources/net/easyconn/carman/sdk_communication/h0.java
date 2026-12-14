package net.easyconn.carman.sdk_communication;

import android.R;
import android.content.Context;
import androidx.profileinstaller.ProfileVerifier;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class h0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f56970o = "PXCService";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static h0 f56971p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ServerSocket f56972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f56973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f56974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c0 f56975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f56976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g0 f56977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f56978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e0 f56979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f56980i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f56981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private q f56982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final r0 f56983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g f56984m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final r f56985n;

    class a extends r0 {
        a(h0 h0Var) {
        }
    }

    private class b extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        net.easyconn.carman.sdk_communication.a f56986b;

        b(net.easyconn.carman.sdk_communication.a aVar) {
            super("PXCServerCtrlThread");
            this.f56986b = aVar;
            setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
        }

        private boolean a(i iVar, net.easyconn.carman.sdk_communication.b bVar) throws IOException {
            bVar.s(true);
            StringBuilder sb = new StringBuilder("handleConnect:" + Integer.toHexString(iVar.e()));
            switch (iVar.e()) {
                case 65536:
                    if (!h0.this.f56973b.o(bVar)) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    z0 z0Var = new z0(h0.this.f56981j, bVar, h0.this.f56973b);
                    z0Var.start();
                    h0.this.f56973b.c(z0Var);
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(z0Var.getId());
                    L.d(h0.f56970o, sb.toString());
                    h0.this.f56973b.f57148f = bVar.f();
                    h0.this.f56973b.f57149g = bVar.d();
                    return true;
                case 131072:
                    int iC = h0.this.f56973b.C(bVar);
                    if (iC == -1) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(h0.this.f56973b.m());
                    L.d(h0.f56970o, sb.toString());
                    if (iC != 2) {
                        net.easyconn.carman.j jVarI = net.easyconn.carman.j.i();
                        final b0 b0Var = h0.this.f56973b;
                        Objects.requireNonNull(b0Var);
                        jVarI.f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.o0
                            @Override // java.lang.Runnable
                            public final void run() {
                                b0Var.s();
                            }
                        });
                        h0.this.f56979h.f();
                        h0.this.f56979h.g();
                    }
                    return true;
                case ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE /* 196608 */:
                    if (!h0.this.f56974c.o(bVar)) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    z0 z0Var2 = new z0(h0.this.f56981j, bVar, h0.this.f56974c);
                    z0Var2.start();
                    h0.this.f56974c.c(z0Var2);
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(z0Var2.getId());
                    L.d(h0.f56970o, sb.toString());
                    return true;
                case 208896:
                    if (!h0.this.f56976e.o(bVar)) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    z0 z0Var3 = new z0(h0.this.f56981j, bVar, h0.this.f56976e);
                    z0Var3.start();
                    h0.this.f56976e.c(z0Var3);
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(z0Var3.getId());
                    L.d(h0.f56970o, sb.toString());
                    return true;
                case 212992:
                    int iC2 = h0.this.f56976e.C(bVar);
                    if (iC2 == -1) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(h0.this.f56976e.m());
                    L.d(h0.f56970o, sb.toString());
                    if (iC2 != 2) {
                        net.easyconn.carman.j jVarI2 = net.easyconn.carman.j.i();
                        final a0 a0Var = h0.this.f56976e;
                        Objects.requireNonNull(a0Var);
                        jVarI2.f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.n0
                            @Override // java.lang.Runnable
                            public final void run() {
                                a0Var.s();
                            }
                        });
                    }
                    return true;
                case 262144:
                    int iC3 = h0.this.f56974c.C(bVar);
                    if (iC3 == -1) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(h0.this.f56974c.m());
                    L.d(h0.f56970o, sb.toString());
                    if (iC3 != 2) {
                        net.easyconn.carman.j jVarI3 = net.easyconn.carman.j.i();
                        final f0 f0Var = h0.this.f56974c;
                        Objects.requireNonNull(f0Var);
                        jVarI3.f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.m0
                            @Override // java.lang.Runnable
                            public final void run() {
                                f0Var.s();
                            }
                        });
                    }
                    return true;
                case R.attr.theme:
                    int iC4 = h0.this.f56975d.C(bVar);
                    if (iC4 == -1) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(h0.this.f56975d.m());
                    L.d(h0.f56970o, sb.toString());
                    if (iC4 != 2) {
                        net.easyconn.carman.j jVarI4 = net.easyconn.carman.j.i();
                        final c0 c0Var = h0.this.f56975d;
                        Objects.requireNonNull(c0Var);
                        jVarI4.f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.l0
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0Var.s();
                            }
                        });
                    }
                    return true;
                case R.id.background:
                    if (!h0.this.f56975d.o(bVar)) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    z0 z0Var4 = new z0(h0.this.f56981j, bVar, h0.this.f56975d);
                    z0Var4.start();
                    h0.this.f56975d.c(z0Var4);
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    h0.this.f56975d.f57149g = bVar.d();
                    sb.append(",start MU_CONN_TYPE_H2P new thread:");
                    sb.append(z0Var4.getId());
                    L.d(h0.f56970o, sb.toString());
                    return true;
                case R.style.Animation:
                    if (!h0.this.f56975d.o(bVar)) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    z0 z0Var5 = new z0(h0.this.f56981j, bVar, h0.this.f56975d);
                    z0Var5.start();
                    h0.this.f56975d.c(z0Var5);
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    h0.this.f56975d.f57149g = bVar.d();
                    sb.append(",start MU_CONN_TYPE_V2P new thread:");
                    sb.append(z0Var5.getId());
                    L.d(h0.f56970o, sb.toString());
                    return true;
                case R.string.cancel:
                    int iC5 = h0.this.f56977f.C(bVar);
                    if (iC5 == -1) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(h0.this.f56977f.m());
                    L.d(h0.f56970o, sb.toString());
                    if (iC5 != 2) {
                        net.easyconn.carman.j jVarI5 = net.easyconn.carman.j.i();
                        final g0 g0Var = h0.this.f56977f;
                        Objects.requireNonNull(g0Var);
                        jVarI5.f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.k0
                            @Override // java.lang.Runnable
                            public final void run() {
                                g0Var.s();
                            }
                        });
                    }
                    return true;
                case R.dimen.app_icon_size:
                    if (!h0.this.f56977f.o(bVar)) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    z0 z0Var6 = new z0(h0.this.f56981j, bVar, h0.this.f56977f);
                    z0Var6.start();
                    h0.this.f56977f.c(z0Var6);
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(z0Var6.getId());
                    L.d(h0.f56970o, sb.toString());
                    return true;
                case R.color.darker_gray:
                    if (!h0.this.f56978g.o(bVar)) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    z0 z0Var7 = new z0(h0.this.f56981j, bVar, h0.this.f56978g);
                    z0Var7.start();
                    h0.this.f56978g.c(z0Var7);
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(z0Var7.getId());
                    L.d(h0.f56970o, sb.toString());
                    return true;
                case R.array.emailAddressTypes:
                    int iC6 = h0.this.f56978g.C(bVar);
                    if (iC6 == -1) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(h0.this.f56978g.m());
                    L.d(h0.f56970o, sb.toString());
                    if (iC6 != 2) {
                        net.easyconn.carman.j jVarI6 = net.easyconn.carman.j.i();
                        final d0 d0Var = h0.this.f56978g;
                        Objects.requireNonNull(d0Var);
                        jVarI6.f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.j0
                            @Override // java.lang.Runnable
                            public final void run() {
                                d0Var.s();
                            }
                        });
                    }
                    return true;
                case R.drawable.alert_dark_frame:
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    h0.this.f56979h.f();
                    h0.this.f56979h.g();
                    net.easyconn.carman.common.base.o0.z().f0();
                    String str = h0.f56970o;
                    L.d(str, "close all cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    z0 z0Var8 = new z0(h0.this.f56981j, bVar, h0.this.f56979h);
                    z0Var8.start();
                    h0.this.f56979h.c(z0Var8);
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(z0Var8.getId());
                    L.d(str, sb.toString());
                    h0.this.f56979h.f57149g = bVar.d();
                    return true;
                case R.layout.activity_list_item:
                    int iC7 = h0.this.f56979h.C(bVar);
                    if (iC7 == -1) {
                        sb.append(" fail!");
                        L.e(h0.f56970o, sb.toString());
                        return false;
                    }
                    iVar.k(iVar.e() + 1);
                    iVar.o();
                    sb.append(",start new thread:");
                    sb.append(h0.this.f56979h.m());
                    L.d(h0.f56970o, sb.toString());
                    if (iC7 != 2) {
                        net.easyconn.carman.j jVarI7 = net.easyconn.carman.j.i();
                        final e0 e0Var = h0.this.f56979h;
                        Objects.requireNonNull(e0Var);
                        jVarI7.f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.i0
                            @Override // java.lang.Runnable
                            public final void run() {
                                e0Var.s();
                            }
                        });
                    }
                    return true;
                default:
                    L.e(h0.f56970o, "invalid request head");
                    return false;
            }
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x004f */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r6 = this;
                net.easyconn.carman.sdk_communication.a r0 = r6.f56986b
                if (r0 != 0) goto L5
                return
            L5:
                net.easyconn.carman.sdk_communication.h0 r0 = net.easyconn.carman.sdk_communication.h0.this
                java.util.concurrent.atomic.AtomicBoolean r0 = net.easyconn.carman.sdk_communication.h0.a(r0)
                boolean r0 = r0.get()
                if (r0 != 0) goto Lbb
                net.easyconn.carman.sdk_communication.a r0 = r6.f56986b     // Catch: java.lang.Throwable -> L4f
                boolean r0 = r0.c()     // Catch: java.lang.Throwable -> L4f
                if (r0 == 0) goto L1b
                goto Lbb
            L1b:
                java.lang.String r0 = net.easyconn.carman.sdk_communication.h0.f56970o     // Catch: java.lang.Throwable -> L4f
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
                r1.<init>()     // Catch: java.lang.Throwable -> L4f
                java.lang.String r2 = "listening client "
                r1.append(r2)     // Catch: java.lang.Throwable -> L4f
                net.easyconn.carman.sdk_communication.a r2 = r6.f56986b     // Catch: java.lang.Throwable -> L4f
                r1.append(r2)     // Catch: java.lang.Throwable -> L4f
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L4f
                net.easyconn.carman.utils.L.d(r0, r1)     // Catch: java.lang.Throwable -> L4f
                net.easyconn.carman.sdk_communication.a r1 = r6.f56986b     // Catch: java.lang.Throwable -> L4f
                net.easyconn.carman.sdk_communication.b r1 = r1.a()     // Catch: java.lang.Throwable -> L4f
                if (r1 != 0) goto L3d
                goto Lbb
            L3d:
                net.easyconn.carman.sdk_communication.h0 r2 = net.easyconn.carman.sdk_communication.h0.this     // Catch: java.lang.Throwable -> L4f
                net.easyconn.carman.sdk_communication.q r2 = net.easyconn.carman.sdk_communication.h0.b(r2)     // Catch: java.lang.Throwable -> L4f
                if (r2 == 0) goto L51
                net.easyconn.carman.sdk_communication.h0 r2 = net.easyconn.carman.sdk_communication.h0.this     // Catch: java.lang.Throwable -> L4f
                net.easyconn.carman.sdk_communication.q r2 = net.easyconn.carman.sdk_communication.h0.b(r2)     // Catch: java.lang.Throwable -> L4f
                r2.f()     // Catch: java.lang.Throwable -> L4f
                goto L51
            L4f:
                r0 = move-exception
                goto Lb6
            L51:
                net.easyconn.carman.sdk_communication.i r2 = new net.easyconn.carman.sdk_communication.i     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                r2.<init>()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                java.io.InputStream r3 = r1.e()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                r2.l(r3)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                java.io.OutputStream r3 = r1.g()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                r2.n(r3)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                net.easyconn.carman.sdk_communication.a1 r3 = r2.h()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                r4.<init>()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                java.lang.String r5 = "\n\nPXC ServerCtrlSocket ******************************* accept pxc:"
                r4.append(r5)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                r4.append(r1)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                java.lang.String r5 = ", status:"
                r4.append(r5)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                r4.append(r3)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                net.easyconn.carman.utils.L.d(r0, r4)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                net.easyconn.carman.sdk_communication.a1 r4 = net.easyconn.carman.sdk_communication.a1.OK     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                if (r3 != r4) goto L93
                boolean r0 = r6.a(r2, r1)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                if (r0 != 0) goto L5
                goto La7
            L8f:
                r0 = move-exception
                goto Lb2
            L91:
                r0 = move-exception
                goto Lac
            L93:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                r2.<init>()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                java.lang.String r4 = "read error:"
                r2.append(r4)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                r2.append(r3)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
                net.easyconn.carman.utils.L.e(r0, r2)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            La7:
                r1.b()     // Catch: java.lang.Throwable -> L4f
                goto L5
            Lac:
                java.lang.String r2 = net.easyconn.carman.sdk_communication.h0.f56970o     // Catch: java.lang.Throwable -> L8f
                net.easyconn.carman.utils.L.e(r2, r0)     // Catch: java.lang.Throwable -> L8f
                goto La7
            Lb2:
                r1.b()     // Catch: java.lang.Throwable -> L4f
                throw r0     // Catch: java.lang.Throwable -> L4f
            Lb6:
                java.lang.String r1 = net.easyconn.carman.sdk_communication.h0.f56970o
                net.easyconn.carman.utils.L.e(r1, r0)
            Lbb:
                net.easyconn.carman.sdk_communication.a r0 = r6.f56986b
                if (r0 == 0) goto Lc5
                r0.b()
                r0 = 0
                r6.f56986b = r0
            Lc5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: net.easyconn.carman.sdk_communication.h0.b.run():void");
        }
    }

    private h0(Context context) {
        a aVar = new a(this);
        this.f56983l = aVar;
        g gVar = new g();
        this.f56984m = gVar;
        r rVar = new r();
        this.f56985n = rVar;
        if (context == null) {
            L.ps(f56970o, "context = null");
        }
        this.f56981j = context;
        b0 b0Var = new b0(context, aVar, gVar);
        this.f56973b = b0Var;
        f0 f0Var = new f0(context, aVar);
        this.f56974c = f0Var;
        this.f56975d = new c0(context, aVar);
        this.f56976e = new a0(context, aVar, gVar);
        this.f56977f = new g0(context, aVar);
        this.f56978g = new d0(context, aVar);
        this.f56979h = new e0(context, aVar, rVar);
        aVar.K0(f0Var);
        aVar.J0(b0Var);
        gVar.q(b0Var);
    }

    public static h0 k(Context context) {
        if (f56971p == null) {
            synchronized (h0.class) {
                try {
                    if (f56971p == null) {
                        f56971p = new h0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f56971p;
    }

    public a0 l() {
        return this.f56976e;
    }

    public b0 m() {
        return this.f56973b;
    }

    public e0 n() {
        return this.f56979h;
    }

    public f0 o() {
        return this.f56974c;
    }

    public g0 p() {
        return this.f56977f;
    }

    public boolean q() {
        return SpUtil.getInt(this.f56981j, "sp_pxc_type", 1) == 2;
    }

    public void r() {
        L.d(f56970o, "release");
        t(null);
        this.f56980i.set(true);
        this.f56973b.x();
        this.f56974c.x();
        this.f56975d.x();
        this.f56977f.x();
        this.f56978g.x();
        this.f56979h.x();
        w();
    }

    public void s(int i7) {
        SpUtil.put(this.f56981j, "sp_pxc_type", Integer.valueOf(i7));
        L.d(f56970o, "setPXCType: " + i7);
    }

    public void t(q qVar) {
        this.f56982k = qVar;
        this.f56983l.I0(qVar);
    }

    public synchronized boolean u(boolean z6) {
        return v(z6, null);
    }

    public synchronized boolean v(boolean z6, m5.f fVar) {
        L.d(f56970o, "startListener: " + z6 + ", soTimeout:" + fVar);
        try {
            ServerSocket serverSocket = this.f56972a;
            if (serverSocket == null || serverSocket.isClosed()) {
                this.f56980i.set(false);
                this.f56972a = new ServerSocket(10922, 1000, z6 ? null : InetAddress.getLocalHost());
                new b(new v(this.f56972a, fVar)).start();
            }
        } catch (Throwable th) {
            L.e(f56970o, th);
            return false;
        }
        return true;
    }

    public synchronized void w() {
        if (this.f56972a != null) {
            try {
                L.d(f56970o, "close server socket:" + this.f56972a.getLocalPort());
                this.f56972a.close();
            } catch (IOException unused) {
            }
            this.f56972a = null;
        }
    }
}
