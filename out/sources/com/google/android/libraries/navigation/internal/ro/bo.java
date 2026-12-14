package com.google.android.libraries.navigation.internal.ro;

import android.app.Application;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.mirror.PalaceGridItemLocal;

/* JADX INFO: loaded from: classes4.dex */
final class bo implements AudioManager.OnAudioFocusChangeListener, ao {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f34328t = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f34330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AudioManager f34331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f34332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f34333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f34334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f34335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final aj f34336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public an f34337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Executor f34338j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f34339k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile long f34341m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.xr.a f34342n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f34345q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f34346r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jp.n f34348v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jp.h f34349w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.f f34350x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AudioFocusRequest f34351y;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34329u = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.bo");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f34327a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicInteger f34343o = new AtomicInteger(0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final be f34347s = new be(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public am f34340l = am.NEVER_PLAY_ALERT;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f34344p = 1;

    public bo(Application application, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar, aj ajVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.ze.bl blVar2) {
        this.f34330b = application;
        this.f34350x = fVar;
        this.f34333e = dVar;
        this.f34332d = eVar;
        this.f34335g = bVar;
        this.f34336h = ajVar;
        this.f34331c = (AudioManager) application.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.f34348v = nVar;
        this.f34349w = hVar;
        this.f34334f = blVar;
        this.f34338j = new com.google.android.libraries.navigation.internal.ze.bx(blVar2);
        this.f34339k = blVar2;
    }

    public static ao d(Application application, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.ze.bl blVar2) {
        bo boVar = new bo(application, fVar, dVar, eVar, bVar, new al(dVar, MediaRouter.getInstance(application)), nVar, hVar, blVar, blVar2);
        com.google.android.libraries.navigation.internal.ir.e eVar2 = boVar.f34332d;
        fv fvVar = new fv();
        fvVar.b(com.google.android.libraries.navigation.internal.fx.a.class, new bp(com.google.android.libraries.navigation.internal.fx.a.class, boVar, com.google.android.libraries.navigation.internal.io.ap.UI_THREAD));
        eVar2.c(boVar, fvVar.a());
        boVar.c(1);
        ((al) boVar.f34336h).f34277f = boVar.f34347s;
        return boVar;
    }

    private final com.google.android.libraries.navigation.internal.ze.bh k() {
        return com.google.android.libraries.navigation.internal.ze.ax.i(new bg(this), this.f34338j);
    }

    private final com.google.android.libraries.navigation.internal.ze.bh l() {
        an anVar = this.f34337i;
        return com.google.android.libraries.navigation.internal.ze.j.h(k(), new bk(anVar == null ? null : anVar.g()), this.f34339k);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ao
    public final com.google.android.libraries.navigation.internal.ze.bh a(final com.google.android.libraries.navigation.internal.rp.g gVar) {
        final com.google.android.libraries.navigation.internal.ze.bh bhVarE = e();
        final com.google.android.libraries.navigation.internal.ze.bh bhVarL = l();
        return com.google.android.libraries.navigation.internal.ze.j.i(com.google.android.libraries.navigation.internal.ze.ax.b(bhVarE, bhVarL).a(new Callable() { // from class: com.google.android.libraries.navigation.internal.ro.av
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z6 = false;
                if (Objects.equals(com.google.android.libraries.navigation.internal.ze.ax.l(bhVarE), Boolean.TRUE) && Objects.equals(com.google.android.libraries.navigation.internal.ze.ax.l(bhVarL), Boolean.FALSE)) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }
        }, this.f34339k), new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.ro.aw
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final com.google.android.libraries.navigation.internal.ze.bh a(Object obj) {
                boolean zEquals = Objects.equals((Boolean) obj, Boolean.TRUE);
                final bo boVar = this.f34297a;
                if (!zEquals) {
                    final com.google.android.libraries.navigation.internal.rp.g gVar2 = gVar;
                    return com.google.android.libraries.navigation.internal.ze.j.i(com.google.android.libraries.navigation.internal.ze.ax.i(new Callable() { // from class: com.google.android.libraries.navigation.internal.ro.bd
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return boVar.f34340l;
                        }
                    }, boVar.f34338j), new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.ro.aq
                        @Override // com.google.android.libraries.navigation.internal.ze.t
                        public final com.google.android.libraries.navigation.internal.ze.bh a(Object obj2) {
                            am amVar = (am) obj2;
                            if (amVar != am.NEVER_PLAY_ALERT) {
                                return com.google.android.libraries.navigation.internal.ze.ax.g(amVar);
                            }
                            final com.google.android.libraries.navigation.internal.rp.g gVar3 = gVar2;
                            final bo boVar2 = boVar;
                            return com.google.android.libraries.navigation.internal.ze.j.i(com.google.android.libraries.navigation.internal.ze.ax.i(new Callable() { // from class: com.google.android.libraries.navigation.internal.ro.bb
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    bo boVar3 = boVar2;
                                    return new bn(((al) boVar3.f34336h).f34273b.getDefaultRoute().getVolume(), boVar3.f34336h.a());
                                }
                            }, boVar2.f34334f), new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.ro.bc
                                @Override // com.google.android.libraries.navigation.internal.ze.t
                                public final com.google.android.libraries.navigation.internal.ze.bh a(Object obj3) {
                                    int mode;
                                    TelephonyManager telephonyManager;
                                    bn bnVar = (bn) obj3;
                                    Objects.requireNonNull(bnVar);
                                    boolean z6 = bnVar.f34326b;
                                    final bo boVar3 = boVar2;
                                    com.google.android.libraries.navigation.internal.rp.g gVar4 = gVar3;
                                    if (!z6) {
                                        boVar3.g(boVar3.i(gVar4, true == ((com.google.android.libraries.navigation.internal.rp.i) gVar4.f34679l).f34691c ? 3 : 4) ? am.READY_TO_PLAY_ALERT : am.NEVER_PLAY_ALERT);
                                    } else {
                                        if (bnVar.f34325a == 0 && boVar3.f34343o.get() == 0) {
                                            am amVar2 = am.NEVER_PLAY_ALERT;
                                            boVar3.g(amVar2);
                                            return com.google.android.libraries.navigation.internal.ze.ax.g(amVar2);
                                        }
                                        if (boVar3.i(gVar4, 4)) {
                                            com.google.android.libraries.navigation.internal.ze.bl blVar = boVar3.f34334f;
                                            final aj ajVar = boVar3.f34336h;
                                            Objects.requireNonNull(ajVar);
                                            blVar.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.ay
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
                                                    al alVar = (al) ajVar;
                                                    if (!alVar.a()) {
                                                        be beVar = alVar.f34277f;
                                                        if (beVar != null) {
                                                            beVar.a();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (alVar.f34275d == null) {
                                                        ak akVar = new ak(alVar);
                                                        alVar.f34275d = akVar;
                                                        alVar.f34273b.addCallback(al.f34272a, akVar, 4);
                                                    }
                                                    alVar.f34274c = alVar.f34273b.getSelectedRoute();
                                                    alVar.f34276e = 2;
                                                    MediaRouter mediaRouter = alVar.f34273b;
                                                    mediaRouter.selectRoute(mediaRouter.getDefaultRoute());
                                                }
                                            });
                                            boVar3.g(am.WAIT_TO_PLAY_ALERT);
                                        } else {
                                            boVar3.g(am.NEVER_PLAY_ALERT);
                                        }
                                    }
                                    if (Build.VERSION.SDK_INT >= 31 ? (mode = boVar3.f34331c.getMode()) == 2 || mode == 3 : (telephonyManager = (TelephonyManager) boVar3.f34330b.getSystemService(PalaceGridItemLocal.KEY_PHONE)) != null && telephonyManager.getCallState() != 0) {
                                        if (boVar3.f34333e.x(com.google.android.libraries.navigation.internal.hi.y.aJ, true)) {
                                            return com.google.android.libraries.navigation.internal.ze.ax.g(am.READY_TO_PLAY_ALERT);
                                        }
                                    }
                                    return com.google.android.libraries.navigation.internal.ze.ax.i(new Callable() { // from class: com.google.android.libraries.navigation.internal.ro.az
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            return boVar3.f34340l;
                                        }
                                    }, boVar3.f34338j);
                                }
                            }, boVar2.f34339k);
                        }
                    }, boVar.f34339k);
                }
                am amVar = am.NEVER_PLAY_ALERT;
                boVar.g(amVar);
                return com.google.android.libraries.navigation.internal.ze.ax.g(amVar);
            }
        }, this.f34339k);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ao
    public final boolean b() {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        al alVar = (al) this.f34336h;
        MediaRouter.RouteInfo routeInfo = alVar.f34274c;
        boolean z6 = false;
        if (alVar.f34276e == 3 && routeInfo != null) {
            if (alVar.f34273b.getSelectedRoute().getId().equals(routeInfo.getId())) {
                alVar.f34276e = 1;
                alVar.f34274c = null;
            } else {
                alVar.f34276e = 4;
                alVar.f34273b.selectRoute(routeInfo);
                z6 = true;
            }
        }
        boolean z7 = !z6;
        if (z7) {
            f();
        }
        return z7;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ao
    public final void c(final int i7) {
        this.f34338j.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.ar
            @Override // java.lang.Runnable
            public final void run() {
                this.f34287a.f34344p = i7;
            }
        });
        final com.google.android.libraries.navigation.internal.ze.bh bhVarE = e();
        final com.google.android.libraries.navigation.internal.ze.bh bhVarL = l();
        com.google.android.libraries.navigation.internal.ze.ax.m(com.google.android.libraries.navigation.internal.ze.ax.b(bhVarE, bhVarL).a(new Callable() { // from class: com.google.android.libraries.navigation.internal.ro.as
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z6 = true;
                if (!Objects.equals(com.google.android.libraries.navigation.internal.ze.ax.l(bhVarE), Boolean.FALSE) && !Objects.equals(com.google.android.libraries.navigation.internal.ze.ax.l(bhVarL), Boolean.TRUE)) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }, this.f34339k), new bf(this, i7), this.f34338j);
    }

    public final com.google.android.libraries.navigation.internal.ze.bh e() {
        return com.google.android.libraries.navigation.internal.ze.j.i(k(), new bj(this), this.f34339k);
    }

    public final void f() {
        AudioFocusRequest audioFocusRequest;
        if (Build.VERSION.SDK_INT < 26 || (audioFocusRequest = this.f34351y) == null) {
            this.f34331c.abandonAudioFocus(this);
        } else {
            this.f34331c.abandonAudioFocusRequest(audioFocusRequest);
        }
        g(am.NEVER_PLAY_ALERT);
    }

    public final void g(final am amVar) {
        this.f34338j.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.ax
            @Override // java.lang.Runnable
            public final void run() {
                this.f34299a.f34340l = amVar;
            }
        });
    }

    public final void h(final com.google.android.libraries.navigation.internal.xr.a aVar) {
        this.f34338j.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.ap
            @Override // java.lang.Runnable
            public final void run() {
                final bo boVar = this.f34283a;
                com.google.android.libraries.navigation.internal.xr.a aVar2 = aVar;
                boVar.f34342n = aVar2;
                boVar.f34341m = boVar.f34335g.c();
                int i7 = 4;
                if (aVar2 == com.google.android.libraries.navigation.internal.xr.a.IDLE) {
                    if (boVar.f34345q != 4) {
                        boVar.j(boVar.f34344p, 1);
                        return;
                    }
                    boVar.f34345q = boVar.f34344p;
                    boVar.f34346r = 1;
                    boVar.f34339k.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.ba
                        @Override // java.lang.Runnable
                        public final void run() {
                            bo boVar2 = boVar;
                            com.google.android.libraries.navigation.internal.ze.ax.m(com.google.android.libraries.navigation.internal.ze.ax.i(new bl(boVar2), boVar2.f34338j), new bm(boVar2), boVar2.f34334f);
                        }
                    }, 100L, TimeUnit.MILLISECONDS);
                    return;
                }
                an anVar = boVar.f34337i;
                if (anVar != null) {
                    anVar.p();
                }
                int iOrdinal = aVar2.ordinal();
                if (iOrdinal == 1) {
                    i7 = 2;
                } else if (iOrdinal == 2) {
                    i7 = 3;
                } else if (iOrdinal != 3) {
                    i7 = iOrdinal != 4 ? 1 : 7;
                }
                boVar.j(i7, 2);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0048  */
    public final boolean i(com.google.android.libraries.navigation.internal.rp.g gVar, int i7) {
        int iRequestAudioFocus;
        AudioAttributes audioAttributesBuild;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            AudioManager audioManager = this.f34331c;
            AudioFocusRequest.Builder builderA = com.google.android.exoplayer2.h.a(i7);
            int i9 = ((com.google.android.libraries.navigation.internal.rp.i) gVar.f34679l).f34696h - 1;
            if (i9 == 0) {
                audioAttributesBuild = new AudioAttributes.Builder().setUsage(12).setContentType(1).build();
            } else if (i9 != 1) {
                if (i9 != 2) {
                    audioAttributesBuild = new AudioAttributes.Builder().setUsage(0).setContentType(0).build();
                } else {
                    audioAttributesBuild = new AudioAttributes.Builder().setUsage(10).setContentType(1).build();
                }
            } else if (i8 >= 26) {
                audioAttributesBuild = new AudioAttributes.Builder().setUsage(16).setContentType(1).build();
            } else {
                audioAttributesBuild = new AudioAttributes.Builder().setUsage(0).setContentType(0).build();
            }
            AudioFocusRequest audioFocusRequestBuild = builderA.setAudioAttributes(audioAttributesBuild).setOnAudioFocusChangeListener(this).build();
            this.f34351y = audioFocusRequestBuild;
            iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequestBuild);
        } else {
            iRequestAudioFocus = this.f34331c.requestAudioFocus(this, 3, i7);
        }
        return iRequestAudioFocus == 1;
    }

    public final void j(final int i7, final int i8) {
        if (i7 != this.f34345q) {
            this.f34345q = i7;
            this.f34346r = i8;
            this.f34339k.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.au
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34292a.f34332d.a(new com.google.android.libraries.navigation.internal.rq.a(i7));
                }
            });
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i7) {
        if (i7 == -1 || i7 == -2) {
            an anVar = this.f34337i;
            if (anVar != null) {
                anVar.p();
            }
            f();
        }
    }
}
