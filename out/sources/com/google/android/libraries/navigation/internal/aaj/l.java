package com.google.android.libraries.navigation.internal.aaj;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.aj;
import com.google.android.gms.maps.ak;
import com.google.android.gms.maps.al;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapColorScheme;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aad.ah;
import com.google.android.libraries.navigation.internal.aaf.Cif;
import com.google.android.libraries.navigation.internal.aaf.bc;
import com.google.android.libraries.navigation.internal.aaf.be;
import com.google.android.libraries.navigation.internal.aaf.bj;
import com.google.android.libraries.navigation.internal.aaf.bq;
import com.google.android.libraries.navigation.internal.aaf.bv;
import com.google.android.libraries.navigation.internal.aaf.bw;
import com.google.android.libraries.navigation.internal.aaf.by;
import com.google.android.libraries.navigation.internal.aaf.co;
import com.google.android.libraries.navigation.internal.aaf.eb;
import com.google.android.libraries.navigation.internal.aaf.ec;
import com.google.android.libraries.navigation.internal.aaf.ee;
import com.google.android.libraries.navigation.internal.aaf.ep;
import com.google.android.libraries.navigation.internal.aaf.ew;
import com.google.android.libraries.navigation.internal.aaf.fb;
import com.google.android.libraries.navigation.internal.aaf.fj;
import com.google.android.libraries.navigation.internal.aaf.fr;
import com.google.android.libraries.navigation.internal.aaf.gx;
import com.google.android.libraries.navigation.internal.aaf.gy;
import com.google.android.libraries.navigation.internal.aak.af;
import com.google.android.libraries.navigation.internal.lq.av;
import com.google.android.libraries.navigation.internal.lq.az;
import com.google.android.libraries.navigation.internal.lq.bn;
import com.google.android.libraries.navigation.internal.lq.bt;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends View implements ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f7164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s f7165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f7166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public aa f7167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aag.d f7168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public az f7169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final be f7170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public co f7171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gx f7172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k f7173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j f7174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private av f7175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final by f7176m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ep f7177n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ad f7178o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private bt f7179p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Cif f7180q;

    @VisibleForTesting
    public l(be beVar, bc bcVar, View view, com.google.android.libraries.navigation.internal.aaf.aa aaVar, by byVar, eb ebVar, TextView textView, Cif cif, gx gxVar, @Nullable com.google.android.libraries.navigation.internal.aaf.d dVar) {
        super(beVar.f6308a);
        this.f7170g = beVar;
        this.f7164a = new o(this, beVar);
        Handler handler = new Handler(Looper.getMainLooper());
        k kVar = new k(this, beVar.b());
        this.f7173j = kVar;
        this.f7177n = aaVar.f6220j;
        Y(0, 0);
        j jVar = new j(this, beVar);
        this.f7174k = jVar;
        this.f7166c = new i(jVar, textView, bcVar.a(), kVar, Calendar.getInstance(), com.google.android.libraries.navigation.internal.aad.e.f6091a, ebVar, gxVar, dVar, (String) bcVar.f6304c.a(), cif, ah.b(handler));
        this.f7176m = byVar;
        this.f7178o = new ad(this, view, aaVar.f6216f, ah.b(handler), cif);
        this.f7180q = cif;
        this.f7172i = gxVar;
        this.f7175l = null;
        this.f7169f = null;
    }

    private final void Y(int i7, int i8) {
        Display display;
        int i9 = 1;
        if (i7 > 0 && i8 > 0 && (display = getDisplay()) != null) {
            Point point = new Point();
            display.getRealSize(point);
            if (i7 > point.x || i8 > point.y) {
                i9 = 0;
            }
        }
        setLayerType(i9, null);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void A(bv bvVar) {
        throw new UnsupportedOperationException("setFollowMyLocationManager not supported in Lite mode.");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void B(LatLngBounds latLngBounds) {
        com.google.android.libraries.navigation.internal.aad.p.e("setLatLngBoundsForCameraTarget");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void C(@MapColorScheme int i7) {
        com.google.android.libraries.navigation.internal.aad.p.e("setMapColorScheme");
        throw new UnsupportedOperationException("setMapColorScheme not supported in Lite mode.");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void D(String str) {
        i iVar = this.f7166c;
        iVar.f7133f = str;
        iVar.b();
        iVar.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void E(int i7) {
        i iVar = this.f7166c;
        iVar.f7132e = i7;
        iVar.b();
        iVar.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void F(float f7) {
        com.google.android.libraries.navigation.internal.aad.p.e("setMaxZoomPreference");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void G(float f7) {
        com.google.android.libraries.navigation.internal.aad.p.e("setMinZoomPreference");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void H(String str, Set set) {
        com.google.android.libraries.navigation.internal.aad.p.e("setOnFeatureClickListener");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void I(@Nullable av avVar) {
        this.f7175l = avVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void J(@Nullable az azVar) {
        this.f7169f = azVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void K(@Nullable bn bnVar) {
        com.google.android.libraries.navigation.internal.aad.p.e("setPoiClickListener");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void L(bt btVar) {
        this.f7179p = btVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean M() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean N() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean O() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean P() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean Q() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean R(boolean z6) {
        if (!z6) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aad.p.b("Buildings");
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean S(boolean z6) {
        if (!z6) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aad.p.e("Indoor");
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean T(boolean z6) {
        if (!z6) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aad.p.e("Traffic");
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final af U() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void V(bj bjVar) {
        com.google.android.libraries.navigation.internal.aad.p.e("setDdsRestyler");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    @Nullable
    public final void W() {
        throw new UnsupportedOperationException("getCarStyling is not supported in Lite Mode");
    }

    public final boolean X(@Nullable MotionEvent motionEvent) {
        Point point;
        if (this.f7167d == null) {
            return false;
        }
        if (this.f7175l != null) {
            if (motionEvent != null) {
                point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            } else {
                Rect rect = new Rect();
                getDrawingRect(rect);
                point = new Point(rect.centerX(), rect.centerY());
            }
            try {
                this.f7175l.a(this.f7167d.b(point));
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            if (com.google.android.libraries.navigation.internal.aad.e.f6098h) {
                return true;
            }
            this.f7176m.a(this.f7167d.f7111e, this.f7165b.a(), this.f7165b.p());
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    @MapColorScheme
    public final int a() {
        com.google.android.libraries.navigation.internal.aad.p.e("getMapColorScheme");
        throw new UnsupportedOperationException("getMapColorScheme not supported in Lite mode.");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final View b() {
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final com.google.android.libraries.navigation.internal.aaf.ac c() {
        return this.f7173j;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    @Nullable
    public final bq d() {
        com.google.android.libraries.navigation.internal.aad.p.e("getFollowMyLocationController");
        throw new UnsupportedOperationException("getFollowMyLocationController not supported in Lite mode.");
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f7171h.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    @Nullable
    public final ee e() {
        com.google.android.libraries.navigation.internal.aad.p.e("getMapRendererEnvironment");
        throw new UnsupportedOperationException("getMapRendererEnvironment not supported in Lite mode.");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final fb f() {
        return this.f7165b;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final fj g() {
        return this.f7164a;
    }

    @Override // android.view.View
    public final Resources getResources() {
        be beVar = this.f7170g;
        return beVar == null ? super.getResources() : beVar.j();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final fr h() {
        return this.f7165b;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final gy i() {
        return this.f7178o;
    }

    @Override // android.view.View
    public final boolean isClickable() {
        ViewGroup viewGroup = getParent() == null ? null : (ViewGroup) getParent().getParent();
        if (viewGroup != null) {
            return viewGroup.isClickable();
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final String j() {
        return "L";
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void k() {
        com.google.android.libraries.navigation.internal.aad.p.e("activateCloudStyling");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void l() {
        com.google.android.libraries.navigation.internal.aad.p.e("deactivateCloudStyling");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void m(String str) {
        com.google.android.libraries.navigation.internal.aad.p.e("disableMap");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void n() {
        com.google.android.libraries.navigation.internal.aad.p.e("enableMap");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void o() {
    }

    @Override // android.view.View
    protected final void onDetachedFromWindow() {
        this.f7166c.a();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        Location location;
        Bitmap bitmap;
        super.onDraw(canvas);
        j jVar = this.f7174k;
        int width = getWidth();
        int height = getHeight();
        if (jVar.f7153c != null) {
            canvas.drawBitmap(jVar.f7153c, (width - jVar.f7153c.getWidth()) / 2.0f, (height - jVar.f7153c.getHeight()) / 2.0f, new Paint());
        } else {
            Paint paint = new Paint();
            int iE = jVar.f7152b.e(ak.f3339h);
            int width2 = canvas.getWidth();
            int height2 = canvas.getHeight();
            paint.setARGB(50, 128, 128, 128);
            int i7 = iE / 2;
            int i8 = 0;
            for (int i9 = i7; i9 < width2; i9 += iE) {
                paint.setStrokeWidth((i8 + 7) % 8 == 0 ? 2.0f : 1.0f);
                float f7 = i9;
                canvas.drawLine(f7, 0.0f, f7, height2, paint);
                i8++;
            }
            int i10 = 0;
            while (i7 < height2) {
                paint.setStrokeWidth((i10 + 7) % 8 == 0 ? 2.0f : 1.0f);
                float f8 = i7;
                canvas.drawLine(0.0f, f8, width2, f8, paint);
                i10++;
                i7 += iE;
            }
        }
        aa aaVar = jVar.f7154d;
        this.f7167d = aaVar;
        if (aaVar != null) {
            s sVar = this.f7165b;
            synchronized (sVar.f7202a) {
                try {
                    Collections.sort(sVar.f7202a, sVar.f7211j);
                    Iterator it = sVar.f7202a.iterator();
                    while (it.hasNext()) {
                        ((ab) it.next()).d(canvas, aaVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (sVar.f7203b) {
                try {
                    Collections.sort(sVar.f7203b, sVar.f7212k);
                    for (n nVar : sVar.f7203b) {
                        Bitmap bitmapO = nVar.f7184a.O();
                        float fH = nVar.f7184a.H() * bitmapO.getWidth();
                        float fI = nVar.f7184a.I() * bitmapO.getHeight();
                        Point pointA = aaVar.a(nVar.f7184a.Q());
                        int i11 = (int) fH;
                        int i12 = (int) fI;
                        nVar.f7186c = new Point(pointA.x - i11, pointA.y - i12);
                        nVar.f7187d = new Point(pointA.x + (bitmapO.getWidth() - i11), pointA.y + (bitmapO.getHeight() - i12));
                        if (nVar.f7184a.F()) {
                            nVar.f7185b.setAlpha((int) (nVar.f7184a.G() * 255.0f));
                            Point point = nVar.f7186c;
                            canvas.drawBitmap(bitmapO, point.x, point.y, nVar.f7185b);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            sVar.f7204c.clear();
            Rect rect = new Rect(0, 0, aaVar.f7112f, aaVar.f7113g);
            synchronized (sVar.f7203b) {
                try {
                    for (n nVar2 : sVar.f7203b) {
                        if (Rect.intersects(rect, nVar2.c())) {
                            sVar.f7204c.add(nVar2);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            o oVar = this.f7164a;
            aa aaVar2 = this.f7167d;
            if (!oVar.f7190b || (location = oVar.f7192d) == null) {
                oVar.f7196h = null;
            } else {
                LatLng latLng = new LatLng(location.getLatitude(), oVar.f7192d.getLongitude());
                oVar.f7196h = aaVar2.a(latLng);
                if (oVar.f7192d.hasAccuracy()) {
                    int i13 = oVar.f7196h.y - aaVar2.a(new LatLng(latLng.latitude + bw.i(oVar.f7192d.getAccuracy()), latLng.longitude)).y;
                    oVar.f7191c.setStyle(Paint.Style.STROKE);
                    oVar.f7191c.setStrokeWidth(2.0f);
                    oVar.f7191c.setColor(oVar.f7189a.d(aj.f3328b));
                    Point point2 = oVar.f7196h;
                    float f9 = i13;
                    canvas.drawCircle(point2.x, point2.y, f9, oVar.f7191c);
                    oVar.f7191c.setStyle(Paint.Style.FILL);
                    oVar.f7191c.setColor(oVar.f7189a.d(aj.f3327a));
                    Point point3 = oVar.f7196h;
                    canvas.drawCircle(point3.x, point3.y, f9, oVar.f7191c);
                    oVar.f7191c.reset();
                }
                Matrix matrix = new Matrix();
                if (oVar.f7192d.hasBearing()) {
                    matrix.setRotate(oVar.f7192d.getBearing());
                    if (oVar.f7194f == null) {
                        oVar.f7194f = oVar.f7189a.k(al.f3354m);
                    }
                    bitmap = oVar.f7194f;
                } else {
                    if (oVar.f7193e == null) {
                        oVar.f7193e = oVar.f7189a.k(al.f3342a);
                    }
                    bitmap = oVar.f7193e;
                }
                com.google.android.libraries.navigation.internal.aad.s.j(bitmap);
                matrix.preTranslate(-(bitmap.getWidth() / 2), -(bitmap.getHeight() / 2));
                float fA = oVar.f7189a.a(ak.f3340i);
                matrix.postScale(fA / bitmap.getWidth(), fA / bitmap.getHeight());
                oVar.f7197i = fA / 2.0f;
                Point point4 = oVar.f7196h;
                matrix.postTranslate(point4.x, point4.y);
                canvas.drawBitmap(bitmap, matrix, oVar.f7191c);
            }
            s sVar2 = this.f7165b;
            ew ewVar = sVar2.f7206e;
            if (ewVar != null) {
                Bitmap bitmapO2 = ewVar.O();
                Rect rectP = ewVar.P();
                Bitmap bitmapA = ewVar.f6631b.f6670g.a(ewVar, canvas.getWidth(), canvas.getHeight());
                if (bitmapA != null) {
                    sVar2.f7209h = bitmapA.getWidth();
                    sVar2.f7210i = bitmapA.getHeight();
                    ewVar.f6634e.a();
                    float fJ = ewVar.J();
                    ewVar.f6634e.a();
                    float fK = ewVar.K();
                    Paint paint2 = new Paint();
                    sVar2.f7207f = (rectP.left + (fJ * bitmapO2.getWidth())) - (sVar2.f7209h / 2.0f);
                    float height3 = (rectP.top + (fK * bitmapO2.getHeight())) - sVar2.f7210i;
                    sVar2.f7208g = height3;
                    canvas.drawBitmap(bitmapA, sVar2.f7207f, height3, paint2);
                }
            }
        }
        co coVar = this.f7171h;
        coVar.invalidateRoot();
        if (coVar.f6440a != null) {
            for (int i14 = 0; i14 < coVar.f6440a.size(); i14++) {
                coVar.invalidateVirtualView(i14);
            }
        }
        boolean zP = this.f7165b.p();
        ew ewVarA = this.f7165b.a();
        if (ewVarA != null) {
            this.f7177n.e(true, ewVarA, false);
        } else if (zP) {
            this.f7177n.c();
        } else {
            this.f7177n.e(false, null, false);
        }
        bt btVar = this.f7179p;
        if (btVar != null) {
            try {
                btVar.a();
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i7, int i8, int i9, int i10) {
        Y(i7, i8);
        super.onSizeChanged(i7, i8, i9, i10);
        this.f7166c.b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return false;
        }
        this.f7168e.e(motionEvent);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void p() {
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return X(null);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void q() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void r() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void s() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void t() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void u() {
        com.google.android.libraries.navigation.internal.aad.p.e("resetMinMaxZoomPreference");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void v(boolean z6) {
        if (z6) {
            com.google.android.libraries.navigation.internal.aad.p.b("Map gestures");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void w(boolean z6) {
        if (z6) {
            com.google.android.libraries.navigation.internal.aad.p.b("Map gestures");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void x(boolean z6) {
        if (z6) {
            com.google.android.libraries.navigation.internal.aad.p.b("Map gestures");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void y(boolean z6) {
        if (z6) {
            com.google.android.libraries.navigation.internal.aad.p.b("Map gestures");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void z(boolean z6) {
        if (z6) {
            com.google.android.libraries.navigation.internal.aad.p.b("Map gestures");
        }
    }
}
