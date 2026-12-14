package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

/* JADX INFO: loaded from: classes4.dex */
public final class ew extends com.google.android.libraries.navigation.internal.lr.o {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final MarkerOptions f6628l = new MarkerOptions();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.lg.l f6629m = new com.google.android.libraries.navigation.internal.lg.n(null);
    private int A;
    private String B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fc f6631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f6632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hw f6633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aad.z f6634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ev f6635f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x f6637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f6638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6640k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LatLng f6641n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6642o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6643p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6644q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6645r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6646s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6647t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6648u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f6649v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f6650w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6651x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6652y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6653z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f6636g = 0;
    private com.google.android.libraries.navigation.internal.lg.l C = f6629m;

    public ew(String str, MarkerOptions markerOptions, fc fcVar, z zVar, com.google.android.libraries.navigation.internal.aad.z zVar2, hw hwVar) {
        this.A = 0;
        this.f6630a = str;
        this.f6631b = fcVar;
        this.f6632c = zVar;
        this.f6633d = hwVar;
        this.f6634e = zVar2;
        LatLng position = markerOptions.getPosition();
        com.google.android.libraries.navigation.internal.aad.t.c(position, "latlng cannot be null - a position is required.");
        this.f6641n = position;
        this.f6642o = markerOptions.getZIndex();
        BitmapDescriptor icon = markerOptions.getIcon();
        if (icon == null) {
            this.f6637h = x.b();
        } else {
            x xVar = (x) com.google.android.libraries.navigation.internal.lg.n.a(icon.f3454a);
            this.f6637h = xVar;
            if ((xVar instanceof u) && (markerOptions.f3516c != 1 || !fcVar.f6673j)) {
                this.f6637h = x.b();
            }
        }
        zVar.b(this.f6637h);
        this.f6643p = markerOptions.getAnchorU();
        this.f6644q = markerOptions.getAnchorV();
        this.f6645r = markerOptions.isFlat();
        this.f6646s = markerOptions.getRotation();
        this.f6653z = markerOptions.getAlpha();
        this.f6649v = markerOptions.getTitle();
        this.f6650w = markerOptions.getSnippet();
        this.f6647t = markerOptions.isDraggable();
        this.f6648u = markerOptions.isVisible();
        this.f6651x = markerOptions.getInfoWindowAnchorU();
        this.f6652y = markerOptions.getInfoWindowAnchorV();
        this.f6640k = markerOptions.getCollisionBehavior();
        this.A = markerOptions.f3516c;
        if (fcVar.f6673j) {
            View view = markerOptions.f3515b;
            this.f6638i = view;
            if (view != null) {
                x xVar2 = this.f6637h;
                if (xVar2 != null) {
                    zVar.c(xVar2);
                }
                w wVar = new w(1, 1);
                this.f6637h = wVar;
                zVar.b(wVar);
                this.f6638i.getViewTreeObserver().addOnGlobalLayoutListener(new et(this));
                if (!this.f6648u) {
                    this.f6638i.setVisibility(8);
                }
            }
        }
        this.B = markerOptions.getContentDescription();
        float anchorU = markerOptions.getAnchorU();
        MarkerOptions markerOptions2 = f6628l;
        if (anchorU != markerOptions2.getAnchorU() || markerOptions.getAnchorV() != markerOptions2.getAnchorV()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_ANCHOR);
        }
        if (markerOptions.getInfoWindowAnchorU() != markerOptions2.getInfoWindowAnchorU() || markerOptions.getInfoWindowAnchorV() != markerOptions2.getInfoWindowAnchorV()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_INFO_WINDOW_ANCHOR);
        }
        if (markerOptions.getIcon() != markerOptions2.getIcon()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_ICON);
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(markerOptions.getTitle(), markerOptions2.getTitle())) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_TITLE);
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(markerOptions.getSnippet(), markerOptions2.getSnippet())) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_SNIPPET);
        }
        if (markerOptions.isDraggable() != markerOptions2.isDraggable()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_DRAGGABLE);
        }
        if (markerOptions.isVisible() != markerOptions2.isVisible()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_VISIBILITY);
        }
        if (markerOptions.isFlat() != markerOptions2.isFlat()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_FLAT);
        }
        if (markerOptions.getRotation() != markerOptions2.getRotation()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_ROTATION);
        }
        if (markerOptions.getAlpha() != markerOptions2.getAlpha()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_ALPHA);
        }
        if (markerOptions.getZIndex() != markerOptions2.getZIndex()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_Z_INDEX);
        }
        if (markerOptions.getCollisionBehavior() != markerOptions2.getCollisionBehavior()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_COLLISION_BEHAVIOR);
        }
        if (com.google.android.libraries.navigation.internal.aeo.ae.c() && !com.google.android.libraries.navigation.internal.aad.r.a(markerOptions.getContentDescription(), markerOptions2.getContentDescription())) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_CONTENT_DESCRIPTION);
        }
        if (markerOptions.f3515b != null) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.ADVANCED_MARKER_ICON_VIEW);
        }
        ab();
    }

    private final void ab() {
        x xVar = this.f6637h;
        if (xVar instanceof u) {
            u uVar = (u) xVar;
            if (uVar.f7019a.getGlyph().getGlyphColor() != -5041134) {
                this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.ADVANCED_MARKER_CUSTOMIZED_GLYPH_COLOR);
            }
            if (uVar.f7019a.getGlyph().getBitmapDescriptor() != null) {
                this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.ADVANCED_MARKER_CUSTOMIZED_GLYPH_IMAGE);
            }
            if (uVar.f7019a.getGlyph().getText() != null) {
                this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.ADVANCED_MARKER_CUSTOMIZED_GLYPH_TEXT);
            }
            if (uVar.f7019a.getBorderColor() != -3857889) {
                this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.ADVANCED_MARKER_CUSTOMIZED_BORDER_COLOR);
            }
            if (uVar.f7019a.getBackgroundColor() != -1424587) {
                this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.ADVANCED_MARKER_CUSTOMIZED_BACKGROUND_COLOR);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ac(int i7) {
        if (this.f6639j) {
            return;
        }
        this.f6631b.d(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void A() {
        com.google.android.libraries.navigation.internal.aeo.d.m();
        if (this.f6639j) {
            return;
        }
        this.f6634e.a();
        this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_SHOW_INFO_BUBBLE);
        this.f6631b.n(this, true);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final boolean B(com.google.android.libraries.navigation.internal.lr.p pVar) {
        return equals(pVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final boolean C() {
        this.f6634e.a();
        return W();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final boolean D() {
        this.f6634e.a();
        return X();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final boolean E() {
        this.f6634e.a();
        if (this.f6639j) {
            return false;
        }
        fc fcVar = this.f6631b;
        ev evVarB = fcVar.b(this);
        com.google.android.libraries.navigation.internal.aeo.d.m();
        com.google.android.libraries.navigation.internal.aeo.d.o();
        return evVarB.k() || fcVar.f6666c.containsKey(this);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final boolean F() {
        this.f6634e.a();
        return Z();
    }

    public final synchronized float G() {
        return this.f6653z;
    }

    public final synchronized float H() {
        return this.f6643p;
    }

    public final synchronized float I() {
        return this.f6644q;
    }

    public final synchronized float J() {
        return this.f6651x;
    }

    public final synchronized float K() {
        return this.f6652y;
    }

    public final synchronized float L() {
        return this.f6646s;
    }

    public final synchronized float M() {
        return this.f6642o;
    }

    public final int N() {
        this.f6634e.a();
        return this.A;
    }

    public final synchronized Bitmap O() {
        return this.f6632c.a(this.f6637h);
    }

    public final Rect P() {
        return this.f6635f.c();
    }

    public final synchronized LatLng Q() {
        return this.f6641n;
    }

    public final String R() {
        this.f6634e.a();
        return this.B;
    }

    public final synchronized String S() {
        return this.f6649v;
    }

    final void T() {
        if (this.f6639j) {
            return;
        }
        if (E()) {
            k();
        }
        this.C = f6629m;
        synchronized (this) {
            this.f6639j = true;
            this.f6632c.c(this.f6637h);
        }
        fc fcVar = this.f6631b;
        ep epVar = fcVar.f6671h;
        if (!epVar.f6605d && epVar.f6606e == this) {
            epVar.c();
        }
        View view = (View) fcVar.f6667d.get(this);
        if (view != null) {
            ViewParent parent = fcVar.f6672i.b().getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.removeView(view);
                if (fcVar.f6666c.containsKey(this)) {
                    viewGroup.removeView((View) fcVar.f6666c.get(this));
                }
            }
            fcVar.f6667d.remove(this);
        }
        com.google.android.libraries.navigation.internal.aeo.d.o();
        ev evVar = (ev) fcVar.f6665b.get(this);
        if (evVar == null) {
            com.google.android.libraries.navigation.internal.aad.p.f(fc.f6664a, 6);
        } else {
            evVar.i();
            fcVar.f6665b.remove(this);
        }
    }

    public final void U(LatLng latLng) {
        V(latLng);
        ac(0);
    }

    public final synchronized void V(LatLng latLng) {
        this.f6641n = latLng;
    }

    public final synchronized boolean W() {
        return this.f6647t;
    }

    public final synchronized boolean X() {
        return this.f6645r;
    }

    public final synchronized boolean Y() {
        return this.f6639j;
    }

    public final synchronized boolean Z() {
        View view = this.f6638i;
        if (view != null) {
            return view.getVisibility() == 0;
        }
        return this.f6648u;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final float a() {
        this.f6634e.a();
        return G();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final float b() {
        this.f6634e.a();
        return L();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final float c() {
        this.f6634e.a();
        return M();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final int d() {
        return hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final synchronized com.google.android.libraries.navigation.internal.lg.l e() {
        this.f6634e.a();
        return new com.google.android.libraries.navigation.internal.lg.n(this.f6638i);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final com.google.android.libraries.navigation.internal.lg.l f() {
        this.f6634e.a();
        return this.C;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final LatLng g() {
        this.f6634e.a();
        return Q();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final String h() {
        return this.f6630a;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final String i() {
        this.f6634e.a();
        return this.f6650w;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final String j() {
        this.f6634e.a();
        return S();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void k() {
        com.google.android.libraries.navigation.internal.aeo.d.m();
        if (this.f6639j || !E()) {
            return;
        }
        this.f6634e.a();
        this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_HIDE_INFO_BUBBLE);
        ev evVarB = this.f6631b.b(this);
        if (evVarB != null) {
            evVarB.g();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void l() {
        this.f6634e.a();
        if (this.A == 1) {
            this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.ADVANCED_MARKER_REMOVE);
            T();
        } else {
            this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_REMOVE);
            T();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void m(float f7) {
        this.f6634e.a();
        synchronized (this) {
            try {
                if (this.f6653z == f7) {
                    return;
                }
                this.f6653z = f7;
                ac(10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void n(float f7, float f8) {
        this.f6634e.a();
        synchronized (this) {
            try {
                if (this.f6643p == f7 && this.f6644q == f8) {
                    return;
                }
                this.f6643p = f7;
                this.f6644q = f8;
                ac(2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void o(boolean z6) {
        this.f6634e.a();
        synchronized (this) {
            try {
                if (this.f6647t == z6) {
                    return;
                }
                this.f6647t = z6;
                ac(5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void p(boolean z6) {
        this.f6634e.a();
        synchronized (this) {
            try {
                if (this.f6645r == z6) {
                    return;
                }
                this.f6645r = z6;
                ac(3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void q(com.google.android.libraries.navigation.internal.lg.l lVar) {
        this.f6634e.a();
        synchronized (this) {
            try {
                this.f6632c.c(this.f6637h);
                if (lVar == null) {
                    this.f6637h = x.b();
                } else {
                    x xVar = (x) com.google.android.libraries.navigation.internal.lg.n.a(lVar);
                    this.f6637h = xVar;
                    if (xVar instanceof u) {
                        if (this.A == 1 && this.f6631b.f6673j) {
                            ab();
                        } else {
                            this.f6637h = x.b();
                        }
                    }
                }
                this.f6632c.b(this.f6637h);
            } catch (Throwable th) {
                throw th;
            }
        }
        ac(1);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final synchronized void r(com.google.android.libraries.navigation.internal.lg.l lVar) {
        try {
            this.f6634e.a();
            if (this.f6631b.f6673j) {
                x xVar = this.f6637h;
                if (xVar != null) {
                    this.f6632c.c(xVar);
                }
                View view = (View) com.google.android.libraries.navigation.internal.lg.n.a(lVar);
                this.f6638i = view;
                if (view == null) {
                    this.f6637h = x.b();
                } else {
                    this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.ADVANCED_MARKER_ICON_VIEW);
                    this.f6637h = new w(1, 1);
                    this.f6638i.getViewTreeObserver().addOnGlobalLayoutListener(new eu(this));
                }
                this.f6632c.b(this.f6637h);
                ac(1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void s(float f7, float f8) {
        this.f6634e.a();
        synchronized (this) {
            try {
                if (this.f6651x == f7 && this.f6652y == f8) {
                    return;
                }
                this.f6651x = f7;
                this.f6652y = f8;
                ac(9);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void t(LatLng latLng) {
        this.f6634e.a();
        this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_SET_POSITION);
        U(latLng);
    }

    public final String toString() {
        return this.f6630a;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void u(float f7) {
        this.f6634e.a();
        synchronized (this) {
            try {
                if (this.f6646s == f7) {
                    return;
                }
                this.f6646s = f7;
                ac(4);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void v(String str) {
        this.f6634e.a();
        this.f6650w = str;
        ac(8);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void w(com.google.android.libraries.navigation.internal.lg.l lVar) {
        this.f6634e.a();
        this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_SET_TAG);
        this.C = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void x(String str) {
        this.f6634e.a();
        synchronized (this) {
            this.f6649v = str;
        }
        ac(7);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void y(boolean z6) {
        this.f6634e.a();
        synchronized (this) {
            try {
                if (this.f6648u == z6) {
                    return;
                }
                this.f6648u = z6;
                View view = this.f6638i;
                if (view != null) {
                    view.setVisibility(true != z6 ? 8 : 0);
                }
                ac(6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.p
    public final void z(float f7) {
        this.f6634e.a();
        this.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_Z_INDEX);
        synchronized (this) {
            try {
                if (this.f6642o == f7) {
                    return;
                }
                this.f6642o = f7;
                ac(11);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
