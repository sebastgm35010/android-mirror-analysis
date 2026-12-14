package com.google.android.libraries.navigation.internal.cs;

import java.util.Objects;
import net.easyconn.carman.utils.Protocol;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
final class j extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.an f22043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.an f22045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.an f22047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public short f22050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private bb f22051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ba f22052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private bc f22053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f22054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f22058q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22059r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22060s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f22061t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f22062u;

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final f a() {
        bb bbVar;
        ba baVar;
        bc bcVar;
        if (this.f22050i != 1023 || (bbVar = this.f22051j) == null || (baVar = this.f22052k) == null || (bcVar = this.f22053l) == null) {
            throw new IllegalStateException();
        }
        return new k(bbVar, baVar, bcVar, this.f22054m, this.f22055n, this.f22056o, this.f22057p, this.f22058q, this.f22059r, this.f22060s, this.f22061t, this.f22062u, this.f22042a, this.f22043b, this.f22044c, this.f22045d, this.f22046e, this.f22047f, this.f22048g, this.f22049h);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void c(ba baVar) {
        Objects.requireNonNull(baVar);
        this.f22052k = baVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void d(bc bcVar) {
        Objects.requireNonNull(bcVar);
        this.f22053l = bcVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void e(bb bbVar) {
        Objects.requireNonNull(bbVar);
        this.f22051j = bbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void f(int i7) {
        this.f22057p = i7;
        this.f22050i = (short) (this.f22050i | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void g(boolean z6) {
        this.f22061t = z6;
        this.f22050i = (short) (this.f22050i | Protocol.REQ_START_H264);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void h(boolean z6) {
        this.f22060s = z6;
        this.f22050i = (short) (this.f22050i | 64);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void i(boolean z6) {
        this.f22058q = z6;
        this.f22050i = (short) (this.f22050i | 16);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void j(boolean z6) {
        this.f22062u = z6;
        this.f22050i = (short) (this.f22050i | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void k(boolean z6) {
        this.f22055n = z6;
        this.f22050i = (short) (this.f22050i | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void l(boolean z6) {
        this.f22054m = z6;
        this.f22050i = (short) (this.f22050i | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void m(int i7) {
        this.f22056o = i7;
        this.f22050i = (short) (this.f22050i | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.e
    public final void n(boolean z6) {
        this.f22059r = z6;
        this.f22050i = (short) (this.f22050i | 32);
    }
}
