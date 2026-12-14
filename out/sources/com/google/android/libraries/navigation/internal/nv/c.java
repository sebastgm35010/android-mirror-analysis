package com.google.android.libraries.navigation.internal.nv;

import com.google.android.libraries.navigation.internal.ya.an;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends k {
    private boolean A;
    private boolean B;
    private long C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private int H;
    private byte I;
    private int J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public an f29529a = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f29533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f29534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f29535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f29536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f29537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f29538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f29539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f29540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f29541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f29542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f29543o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f29544p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f29545q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f29546r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f29547s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f29548t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f29549u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f29550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f29551w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f29552x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f29553y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f29554z;

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void A(boolean z6) {
        this.B = z6;
        this.H |= 134217728;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void B(boolean z6) {
        this.f29542n = z6;
        this.H |= 8192;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void C(boolean z6) {
        this.f29543o = z6;
        this.H |= 16384;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void D(boolean z6) {
        this.f29547s = z6;
        this.H |= 262144;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void E(long j7) {
        this.C = j7;
        this.H |= 268435456;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void F(boolean z6) {
        this.f29531c = z6;
        this.H |= 2;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void G(boolean z6) {
        this.f29530b = z6;
        this.H |= 1;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void H() {
        this.H |= Integer.MIN_VALUE;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void I(long j7) {
        this.f29554z = j7;
        this.H |= NTLMConstants.FLAG_UNIDENTIFIED_8;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void J(int i7) {
        if (i7 == 0) {
            throw new NullPointerException("Null basemapPhotosInRouteOverview");
        }
        this.J = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final l a() {
        int i7;
        if (this.H == -1 && this.I == 3 && (i7 = this.J) != 0) {
            return new d(this.f29530b, this.f29531c, this.f29532d, this.f29533e, this.f29534f, this.f29535g, this.f29536h, this.f29537i, this.f29538j, this.f29539k, this.f29540l, i7, this.f29541m, this.f29542n, this.f29543o, this.f29544p, this.f29545q, this.f29546r, this.f29547s, this.f29548t, this.f29549u, this.f29550v, this.f29551w, this.f29552x, this.f29553y, this.f29554z, this.A, this.B, this.C, this.D, this.E, this.F, this.f29529a, this.G);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.H & 1) == 0) {
            sb.append(" onlineThickTilesAtZ14Enabled");
        }
        if ((this.H & 2) == 0) {
            sb.append(" interpolateStylesOnDemand");
        }
        if ((this.H & 4) == 0) {
            sb.append(" enableBasemapPersonalization");
        }
        if ((this.H & 8) == 0) {
            sb.append(" enableLocalRecommendations");
        }
        if ((this.H & 16) == 0) {
            sb.append(" enableSignedOutLocalRecommendations");
        }
        if ((this.H & 32) == 0) {
            sb.append(" enableEvcs");
        }
        if ((this.H & 64) == 0) {
            sb.append(" enableBusynessOverlay");
        }
        if ((this.H & 128) == 0) {
            sb.append(" enableLandmarkSelection");
        }
        if ((this.H & 256) == 0) {
            sb.append(" enableOffroadTileHashing");
        }
        if ((this.H & 512) == 0) {
            sb.append(" enableAreaBusynessOverlay");
        }
        if ((this.H & 1024) == 0) {
            sb.append(" enableCrisisAmbientOverlay");
        }
        if ((this.H & 2048) == 0) {
            sb.append(" enableNavAmbientConfigSet");
        }
        if (this.J == 0) {
            sb.append(" basemapPhotosInRouteOverview");
        }
        if ((this.H & 4096) == 0) {
            sb.append(" enableMapsWayfindingPipe");
        }
        if ((this.H & 8192) == 0) {
            sb.append(" enableTextureAtlasDoubleBuffering");
        }
        if ((this.H & 16384) == 0) {
            sb.append(" enableTexturedAreas");
        }
        if ((this.H & 32768) == 0) {
            sb.append(" enablePolygonAnnotations");
        }
        if ((this.H & 65536) == 0) {
            sb.append(" enableMeshAnnotations");
        }
        if ((this.H & 131072) == 0) {
            sb.append(" enableBasemapPhotos");
        }
        if ((this.H & 262144) == 0) {
            sb.append(" enableViewportAttentionLogging");
        }
        if ((this.H & 524288) == 0) {
            sb.append(" enableLabelingSteadyConsidersLabelingRequest");
        }
        if ((this.H & 1048576) == 0) {
            sb.append(" enableCustomStyleTable");
        }
        if ((this.H & 2097152) == 0) {
            sb.append(" enableDrivingNavigationPipeToggling");
        }
        if ((this.H & 4194304) == 0) {
            sb.append(" enableDirectHttpResourceFetching");
        }
        if ((this.H & 8388608) == 0) {
            sb.append(" enableAgmmAreaStyleTextureShader");
        }
        if ((this.H & 16777216) == 0) {
            sb.append(" enableBasemapMergePendingEntities");
        }
        if ((this.H & NTLMConstants.FLAG_UNIDENTIFIED_8) == 0) {
            sb.append(" pendingEntitiesUploadThresholdMs");
        }
        if ((this.H & 67108864) == 0) {
            sb.append(" enableSharedSolidLineTexturePerTile");
        }
        if ((this.H & 134217728) == 0) {
            sb.append(" enableSlabArenaAllocator");
        }
        if ((this.H & 268435456) == 0) {
            sb.append(" glOneOffTransferBufferSizeThresholdBytes");
        }
        if ((this.H & 536870912) == 0) {
            sb.append(" agmmEnableLoreRecForDrivingNavigation");
        }
        if ((this.H & 1073741824) == 0) {
            sb.append(" enableAqiHeatmap");
        }
        if ((this.H & Integer.MIN_VALUE) == 0) {
            sb.append(" pauseLabelerOnRendererPause");
        }
        if ((this.I & 1) == 0) {
            sb.append(" enableAdditiveStaticLabelsPipe");
        }
        if ((this.I & 2) == 0) {
            sb.append(" agmmRemoveLabelingCompleteViewportLogs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void b(boolean z6) {
        this.D = z6;
        this.H |= 536870912;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void c(boolean z6) {
        this.G = z6;
        this.I = (byte) (this.I | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void d(boolean z6) {
        this.F = z6;
        this.I = (byte) (this.I | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void e(boolean z6) {
        this.f29552x = z6;
        this.H |= 8388608;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void f(boolean z6) {
        this.E = z6;
        this.H |= 1073741824;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void g(boolean z6) {
        this.f29539k = z6;
        this.H |= 512;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void h(boolean z6) {
        this.f29553y = z6;
        this.H |= 16777216;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void i(boolean z6) {
        this.f29532d = z6;
        this.H |= 4;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void j(boolean z6) {
        this.f29546r = z6;
        this.H |= 131072;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void k(boolean z6) {
        this.f29536h = z6;
        this.H |= 64;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void l(boolean z6) {
        this.f29540l = z6;
        this.H |= 1024;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void m(boolean z6) {
        this.f29549u = z6;
        this.H |= 1048576;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void n(boolean z6) {
        this.f29551w = z6;
        this.H |= 4194304;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void o(boolean z6) {
        this.f29550v = z6;
        this.H |= 2097152;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void p(boolean z6) {
        this.f29535g = z6;
        this.H |= 32;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void q(boolean z6) {
        this.f29548t = z6;
        this.H |= 524288;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void r(boolean z6) {
        this.f29537i = z6;
        this.H |= 128;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void s(boolean z6) {
        this.f29533e = z6;
        this.H |= 8;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void t(boolean z6) {
        this.f29541m = z6;
        this.H |= 4096;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void u(boolean z6) {
        this.f29545q = z6;
        this.H |= 65536;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void v() {
        this.H |= 2048;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void w(boolean z6) {
        this.f29538j = z6;
        this.H |= 256;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void x(boolean z6) {
        this.f29544p = z6;
        this.H |= 32768;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void y(boolean z6) {
        this.A = z6;
        this.H |= 67108864;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.k
    public final void z(boolean z6) {
        this.f29534f = z6;
        this.H |= 16;
    }
}
