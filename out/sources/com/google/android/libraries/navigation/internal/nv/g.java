package com.google.android.libraries.navigation.internal.nv;

import com.google.android.libraries.navigation.internal.aef.kg;
import net.easyconn.carman.utils.Protocol;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f29624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f29625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f29628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private kg f29629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f29630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f29631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f29632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f29633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f29634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f29635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f29636m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f29637n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private short f29638o;

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final v a() {
        kg kgVar;
        if (this.f29638o == 8191 && (kgVar = this.f29629f) != null) {
            return new h(this.f29624a, this.f29625b, this.f29626c, this.f29627d, this.f29628e, kgVar, this.f29630g, this.f29631h, this.f29632i, this.f29633j, this.f29634k, this.f29635l, this.f29636m, this.f29637n);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f29638o & 1) == 0) {
            sb.append(" imageMagnificationRatio");
        }
        if ((this.f29638o & 2) == 0) {
            sb.append(" magnificationRatioDensityMultiplier");
        }
        if ((this.f29638o & 4) == 0) {
            sb.append(" trafficTileRefreshPeriodSec");
        }
        if ((this.f29638o & 8) == 0) {
            sb.append(" offlineBorderTiles");
        }
        if ((this.f29638o & 16) == 0) {
            sb.append(" disableBaseTileMemoryCache");
        }
        if (this.f29629f == null) {
            sb.append(" tileTypeExpirationParametersProto");
        }
        if ((this.f29638o & 32) == 0) {
            sb.append(" pertileDurationInMinutes");
        }
        if ((this.f29638o & 64) == 0) {
            sb.append(" staleOffroadDurationInMinutes");
        }
        if ((this.f29638o & Protocol.REQ_START_H264) == 0) {
            sb.append(" useNavSpecificConfigsetInSatelliteNav");
        }
        if ((this.f29638o & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE) == 0) {
            sb.append(" disableTilePrefetchDuringAppStartup");
        }
        if ((this.f29638o & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE) == 0) {
            sb.append(" applyDrawModeBeforeEarlyFetching");
        }
        if ((this.f29638o & 1024) == 0) {
            sb.append(" enableIndoorOverlayLoadsDefaultLevelTiles");
        }
        if ((this.f29638o & 2048) == 0) {
            sb.append(" enablePaintRequestCensusTags");
        }
        if ((this.f29638o & 4096) == 0) {
            sb.append(" enablePrefetchRequestTimeDeferrable");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void b(boolean z6) {
        this.f29634k = z6;
        this.f29638o = (short) (this.f29638o | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void c(boolean z6) {
        this.f29628e = z6;
        this.f29638o = (short) (this.f29638o | 16);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void d(boolean z6) {
        this.f29633j = z6;
        this.f29638o = (short) (this.f29638o | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void e(boolean z6) {
        this.f29635l = z6;
        this.f29638o = (short) (this.f29638o | 1024);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void f(boolean z6) {
        this.f29636m = z6;
        this.f29638o = (short) (this.f29638o | 2048);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void g(boolean z6) {
        this.f29637n = z6;
        this.f29638o = (short) (this.f29638o | 4096);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void h(float f7) {
        this.f29624a = f7;
        this.f29638o = (short) (this.f29638o | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void i(float f7) {
        this.f29625b = f7;
        this.f29638o = (short) (this.f29638o | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void j(boolean z6) {
        this.f29627d = z6;
        this.f29638o = (short) (this.f29638o | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void k(int i7) {
        this.f29630g = i7;
        this.f29638o = (short) (this.f29638o | 32);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void l(int i7) {
        this.f29631h = i7;
        this.f29638o = (short) (this.f29638o | 64);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void m(kg kgVar) {
        if (kgVar == null) {
            throw new NullPointerException("Null tileTypeExpirationParametersProto");
        }
        this.f29629f = kgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void n(int i7) {
        this.f29626c = i7;
        this.f29638o = (short) (this.f29638o | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.u
    public final void o(boolean z6) {
        this.f29632i = z6;
        this.f29638o = (short) (this.f29638o | Protocol.REQ_START_H264);
    }
}
