package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.JointType;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.StrokeStyle;
import com.google.android.gms.maps.model.StyleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class gc extends com.google.android.libraries.navigation.internal.lr.u implements fo {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PolylineOptions f6766b = new PolylineOptions();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.lg.l f6767c = new com.google.android.libraries.navigation.internal.lg.n(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f6768d = new AtomicInteger(0);
    private final List A;
    private final List B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public gb f6769a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final fp f6771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final z f6772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final hw f6773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f6774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f6775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f6776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f6777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f6778m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6779n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private as f6780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private as f6781p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6782q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final hp f6783r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private PatternItem[] f6784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6785t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6786u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f6787v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6788w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.lg.l f6789x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f6790y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List f6791z;

    public gc(PolylineOptions polylineOptions, fp fpVar, z zVar, hw hwVar, com.google.android.libraries.navigation.internal.aad.z zVar2) {
        com.google.android.libraries.navigation.internal.aad.s.k(polylineOptions, "PolylineOptions cannot be null.");
        com.google.android.libraries.navigation.internal.aad.s.k(fpVar, "overlayManager cannot be null.");
        this.f6771f = fpVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "bitmapManager cannot be null.");
        this.f6772g = zVar;
        com.google.android.libraries.navigation.internal.aad.s.k(hwVar, "UsageLog cannot be null.");
        this.f6773h = hwVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar2, "ThreadChecker cannot be null.");
        this.f6774i = zVar2;
        this.f6770e = String.format(Locale.ENGLISH, "pl%d", Integer.valueOf(f6768d.getAndIncrement()));
        this.f6789x = f6767c;
        ArrayList arrayList = new ArrayList();
        this.f6775j = arrayList;
        this.f6776k = new ArrayList();
        this.f6777l = new ArrayList();
        this.f6778m = new ArrayList();
        boolean z6 = false;
        this.f6779n = false;
        com.google.android.libraries.navigation.internal.aad.s.a(polylineOptions.getWidth() >= 0.0f, "line width is negative");
        as asVarB = as.b(polylineOptions.getStartCap(), zVar);
        this.f6780o = asVarB;
        if (!Cap.b(asVarB.a())) {
            com.google.android.libraries.navigation.internal.aad.p.c(String.format("Skipping unrecognized %s cap type for %s, drawing TYPE_BUTT instead.", TtmlNode.START, "Polyline"));
        }
        as asVarB2 = as.b(polylineOptions.getEndCap(), zVar);
        this.f6781p = asVarB2;
        if (!Cap.b(asVarB2.a())) {
            com.google.android.libraries.navigation.internal.aad.p.c(String.format("Skipping unrecognized %s cap type for %s, drawing TYPE_BUTT instead.", TtmlNode.END, "Polyline"));
        }
        int jointType = polylineOptions.getJointType();
        this.f6782q = jointType;
        if (!JointType.a(jointType)) {
            com.google.android.libraries.navigation.internal.aad.p.c(String.format("Unrecognized JointType value [%s] in %s, drawing DEFAULT JointType instead.", Integer.valueOf(jointType), "Polyline"));
        }
        this.f6784s = PatternItem.b(polylineOptions.getPattern());
        this.f6786u = polylineOptions.getZIndex();
        this.f6787v = polylineOptions.isGeodesic();
        this.f6788w = polylineOptions.isClickable();
        StrokeStyle.Builder builderColorBuilder = StrokeStyle.colorBuilder(polylineOptions.getColor());
        builderColorBuilder.f3581d = polylineOptions.isVisible();
        builderColorBuilder.f3578a = polylineOptions.getWidth();
        this.f6783r = new hp(builderColorBuilder.build(), zVar);
        arrayList.addAll(polylineOptions.getPoints());
        this.f6790y = new ArrayList();
        this.A = new ArrayList();
        this.f6791z = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.B = arrayList2;
        arrayList2.addAll(polylineOptions.a());
        R();
        int color = polylineOptions.getColor();
        PolylineOptions polylineOptions2 = f6766b;
        if (color != polylineOptions2.getColor()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_COLOR);
        }
        if (polylineOptions.getWidth() != polylineOptions2.getWidth()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_WIDTH);
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(polylineOptions.getStartCap(), polylineOptions2.getStartCap())) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_START_CAP);
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(polylineOptions.getEndCap(), polylineOptions2.getEndCap())) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_END_CAP);
        }
        if (polylineOptions.getJointType() != polylineOptions2.getJointType()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_JOINT_TYPE);
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(polylineOptions.getPattern(), polylineOptions2.getPattern())) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_PATTERN);
        }
        if (polylineOptions.isGeodesic() != polylineOptions2.isGeodesic()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_GEODESIC);
        }
        if (polylineOptions.isVisible() != polylineOptions2.isVisible()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_VISIBILITY);
        }
        if (polylineOptions.getZIndex() != polylineOptions2.getZIndex()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_Z_INDEX);
        }
        if (polylineOptions.isClickable() != polylineOptions2.isClickable()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_CLICKABILITY);
        }
        if (polylineOptions.a().isEmpty()) {
            return;
        }
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SPANS);
        boolean z7 = false;
        boolean z8 = false;
        for (StyleSpan styleSpan : polylineOptions.a()) {
            Pair pairA = styleSpan.getStyle().a();
            if (!z6 && !((Integer) pairA.first).equals(pairA.second)) {
                this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SPANS_GRADIENT);
                z6 = true;
            }
            if (!z7 && styleSpan.getSegments() != Math.floor(styleSpan.getSegments())) {
                this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SPANS_FRACTIONAL);
                z7 = true;
            }
            if (!z8 && styleSpan.getStyle().getStamp() != null) {
                this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SPANS_STAMP);
                z8 = true;
            }
        }
    }

    private final synchronized Pair P(double d7, double d8, int i7) {
        double d9;
        int i8;
        d9 = d7 + d8;
        try {
            if (d9 < 0.9999999999d) {
                T(i7, d9);
            } else {
                if (d9 < 1.0000000001d) {
                    i7++;
                    S(i7);
                } else {
                    if (d8 != 0.0d) {
                        i7++;
                        d7 -= 1.0d - d8;
                        S(i7);
                        d8 = 0.0d;
                    }
                    int i9 = 0;
                    while (true) {
                        i8 = (int) d7;
                        if (i9 >= i8 || i7 >= this.f6775j.size() - 1) {
                            break;
                        }
                        i7++;
                        S(i7);
                        i9++;
                    }
                    if (i7 != this.f6775j.size() - 1) {
                        double d10 = d7 - ((double) i8);
                        if (d10 > 1.0E-10d) {
                            T(i7, d10);
                            d9 = d10;
                        }
                    } else {
                        d9 = d8;
                    }
                }
                d9 = 0.0d;
            }
        } catch (Throwable th) {
            throw th;
        }
        return new Pair(Integer.valueOf(i7), Double.valueOf(d9));
    }

    private static void Q(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gz gzVar = ((hp) it.next()).f6930b;
            if (gzVar != null) {
                gzVar.f6860c.c(gzVar.f6861d);
            }
        }
    }

    private final synchronized void R() {
        this.f6790y.clear();
        this.A.clear();
        this.f6776k.clear();
        this.f6777l.clear();
        if (this.B.isEmpty()) {
            this.f6776k.addAll(this.f6775j);
            this.f6777l.addAll(this.f6775j);
            return;
        }
        S(0);
        int iIntValue = 0;
        double dDoubleValue = 0.0d;
        for (int i7 = 0; i7 < this.B.size(); i7++) {
            StyleSpan styleSpan = (StyleSpan) this.B.get(i7);
            this.A.add(new hp(styleSpan.getStyle(), this.f6772g));
            if (i7 == this.B.size() - 1) {
                while (true) {
                    iIntValue++;
                    if (iIntValue >= this.f6775j.size()) {
                        break;
                    } else {
                        S(iIntValue);
                    }
                }
            } else {
                Pair pairP = P(styleSpan.getSegments(), dDoubleValue, iIntValue);
                iIntValue = ((Integer) pairP.first).intValue();
                dDoubleValue = ((Double) pairP.second).doubleValue();
                if (iIntValue == this.f6775j.size() - 1) {
                    break;
                }
                this.f6790y.add(Integer.valueOf(this.f6776k.size() - 1));
            }
        }
    }

    private final synchronized void S(int i7) {
        this.f6776k.add((LatLng) this.f6775j.get(i7));
        this.f6777l.add((LatLng) this.f6775j.get(i7));
    }

    private final synchronized void T(int i7, double d7) {
        try {
            LatLng latLng = (LatLng) this.f6775j.get(i7);
            LatLng latLng2 = (LatLng) this.f6775j.get(i7 + 1);
            com.google.android.libraries.navigation.internal.aah.c cVarB = com.google.android.libraries.navigation.internal.aah.c.b(latLng.latitude, latLng.longitude);
            com.google.android.libraries.navigation.internal.aah.c cVarB2 = com.google.android.libraries.navigation.internal.aah.c.b(latLng2.latitude, latLng2.longitude);
            int i8 = cVarB.f7098a;
            int i9 = cVarB2.f7098a;
            if (Math.abs(i8 - i9) > 536870912) {
                if (i8 < i9) {
                    cVarB.f7098a = i8 + 1073741824;
                } else {
                    cVarB2.f7098a = i9 + 1073741824;
                }
            }
            List list = this.f6776k;
            float f7 = (float) d7;
            com.google.android.libraries.navigation.internal.aah.c cVar = new com.google.android.libraries.navigation.internal.aah.c();
            int i10 = cVarB2.f7098a;
            int i11 = cVarB.f7098a;
            cVar.f7098a = ((int) ((i10 - i11) * f7)) + i11;
            int i12 = cVarB2.f7099b;
            int i13 = cVarB.f7099b;
            cVar.f7099b = ((int) (f7 * (i12 - i13))) + i13;
            list.add(cVar.a());
            this.f6777l.add(bw.e(latLng, latLng2, d7));
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void U(int i7) {
        synchronized (this) {
            try {
                if (this.f6785t) {
                    return;
                }
                gb gbVar = this.f6769a;
                if (gbVar != null) {
                    gbVar.b(i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final boolean A(com.google.android.libraries.navigation.internal.lr.v vVar) {
        return equals(vVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final synchronized boolean B() {
        this.f6774i.a();
        return N();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final synchronized boolean C() {
        this.f6774i.a();
        return this.f6787v;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final boolean D() {
        return J().e();
    }

    public final synchronized float E() {
        return this.f6786u;
    }

    public final synchronized int F() {
        return this.f6782q;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fo
    public final void G() {
        synchronized (this) {
            try {
                if (this.f6785t) {
                    return;
                }
                this.f6789x = f6767c;
                this.f6785t = true;
                this.f6780o.d();
                this.f6781p.d();
                Q(this.A);
                gb gbVar = this.f6769a;
                if (gbVar != null) {
                    gbVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized as H() {
        return this.f6781p;
    }

    public final synchronized as I() {
        return this.f6780o;
    }

    public final synchronized hp J() {
        this.f6774i.a();
        if (this.A.size() == 1) {
            return (hp) com.google.android.libraries.navigation.internal.yc.go.e(this.A);
        }
        return this.f6783r;
    }

    public final synchronized List K() {
        if (this.A.isEmpty()) {
            return Arrays.asList(this.f6783r);
        }
        return new ArrayList(this.A);
    }

    public final synchronized void L(List list, List list2) {
        try {
            com.google.android.libraries.navigation.internal.aad.s.k(list, "Null outputPoints");
            com.google.android.libraries.navigation.internal.aad.s.k(list2, "Null outputLineBreaks");
            list.clear();
            list2.clear();
            if (this.f6787v && !this.f6779n) {
                ArrayList arrayList = new ArrayList();
                bw.g(this.f6777l, this.f6778m, arrayList);
                this.f6791z.clear();
                Iterator it = this.f6790y.iterator();
                while (it.hasNext()) {
                    this.f6791z.add((Integer) arrayList.get(((Integer) it.next()).intValue()));
                }
                this.f6779n = true;
            }
            list.addAll(this.f6787v ? this.f6778m : this.f6776k);
            list2.addAll(this.f6787v ? this.f6791z : this.f6790y);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void M() {
        this.f6774i.a();
        fp fpVar = this.f6771f;
        com.google.android.libraries.navigation.internal.lq.br brVar = fpVar.f6709e;
        if (brVar == null) {
            fpVar.f6710f.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_CLICK_WITHOUT_LISTENER);
            return;
        }
        try {
            ((com.google.android.gms.maps.n) brVar).f3598a.onPolylineClick(new Polyline(this));
            fpVar.f6710f.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_CLICK_WITH_LISTENER);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final synchronized boolean N() {
        return this.f6788w;
    }

    @Nullable
    public final synchronized PatternItem[] O() {
        return this.f6784s;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final synchronized float a() {
        return J().a();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final synchronized float b() {
        this.f6774i.a();
        return E();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final synchronized int c() {
        return J().b();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final int d() {
        this.f6774i.a();
        return F();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final int e() {
        return hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final com.google.android.libraries.navigation.internal.lg.l f() {
        this.f6774i.a();
        return this.f6789x;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final Cap g() {
        this.f6774i.a();
        return H().f6258a;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final Cap h() {
        this.f6774i.a();
        return I().f6258a;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final String i() {
        return this.f6770e;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    @Nullable
    public final List j() {
        this.f6774i.a();
        PatternItem[] patternItemArrO = O();
        if (patternItemArrO == null) {
            return null;
        }
        return new ArrayList(Arrays.asList(patternItemArrO));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final synchronized List k() {
        this.f6774i.a();
        return new ArrayList(this.f6775j);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final synchronized List l() {
        this.f6774i.a();
        return new ArrayList(this.B);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void m() {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_REMOVE);
        G();
        this.f6771f.b(this);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void n(boolean z6) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_CLICKABILITY);
        synchronized (this) {
            this.f6788w = z6;
        }
        U(12);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void o(int i7) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_COLOR);
        synchronized (this) {
            this.f6783r.f6929a.b(i7);
        }
        U(4);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void p(Cap cap) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_END_CAP);
        com.google.android.libraries.navigation.internal.aad.s.k(cap, "clientEndCap");
        synchronized (this) {
            this.f6781p.d();
            this.f6781p = as.b(cap, this.f6772g);
        }
        if (!Cap.b(cap.f3460a)) {
            com.google.android.libraries.navigation.internal.aad.p.c(String.format("Skipping unrecognized %s cap type for %s, drawing TYPE_BUTT instead.", TtmlNode.END, "Polyline"));
        }
        U(9);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void q(boolean z6) {
        boolean z7;
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_GEODESIC);
        synchronized (this) {
            try {
                if (this.f6787v != z6) {
                    this.f6787v = z6;
                    z7 = true;
                } else {
                    z7 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z7) {
            U(0);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void r(int i7) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_JOINT_TYPE);
        synchronized (this) {
            this.f6782q = i7;
        }
        if (!JointType.a(i7)) {
            com.google.android.libraries.navigation.internal.aad.p.c(String.format("Unrecognized JointType value [%s] in %s, drawing DEFAULT JointType instead.", Integer.valueOf(i7), "Polyline"));
        }
        U(10);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void s(@Nullable List list) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_PATTERN);
        synchronized (this) {
            this.f6784s = PatternItem.b(list);
        }
        U(11);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void t(List list) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SET_POINTS);
        synchronized (this) {
            this.f6775j.clear();
            this.f6775j.addAll(list);
            R();
            this.f6779n = false;
        }
        U(0);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void u(List list) {
        int i7;
        this.f6774i.a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        synchronized (this) {
            try {
                arrayList.addAll(this.B);
                arrayList2.addAll(this.A);
                this.B.clear();
                hp hpVarJ = J();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    StyleSpan styleSpan = (StyleSpan) it.next();
                    List list2 = this.B;
                    StrokeStyle.Builder builder = new StrokeStyle.Builder(styleSpan.getStyle());
                    builder.f3578a = hpVarJ.a();
                    builder.f3581d = hpVarJ.e();
                    list2.add(new StyleSpan(builder.build(), styleSpan.getSegments()));
                }
                R();
                this.f6779n = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SPANS_CHANGED);
        if (arrayList.size() != list.size()) {
            this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SPANS_COUNT_CHANGED);
        } else {
            boolean z6 = false;
            boolean z7 = false;
            for (i7 = 0; i7 < list.size(); i7++) {
                StyleSpan styleSpan2 = (StyleSpan) arrayList.get(i7);
                StyleSpan styleSpan3 = (StyleSpan) list.get(i7);
                if (!z6 && !styleSpan2.getStyle().a().equals(styleSpan3.getStyle().a())) {
                    this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SPANS_COLOR_CHANGED);
                    z6 = true;
                }
                if (!z7 && Math.abs(styleSpan2.getSegments() - styleSpan3.getSegments()) > 1.0E-10d) {
                    this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SPANS_SEGMENTS_CHANGED);
                    z7 = true;
                }
            }
        }
        U(13);
        Q(arrayList2);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void v(Cap cap) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_START_CAP);
        com.google.android.libraries.navigation.internal.aad.s.k(cap, "clientStartCap");
        synchronized (this) {
            this.f6780o.d();
            this.f6780o = as.b(cap, this.f6772g);
        }
        if (!Cap.b(cap.f3460a)) {
            com.google.android.libraries.navigation.internal.aad.p.c(String.format("Skipping unrecognized %s cap type for %s, drawing TYPE_BUTT instead.", TtmlNode.START, "Polyline"));
        }
        U(8);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void w(com.google.android.libraries.navigation.internal.lg.l lVar) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_SET_TAG);
        this.f6789x = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void x(boolean z6) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_VISIBILITY);
        synchronized (this) {
            try {
                this.f6783r.c(z6);
                for (int i7 = 0; i7 < this.A.size(); i7++) {
                    ((hp) this.A.get(i7)).c(z6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        U(6);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void y(float f7) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_WIDTH);
        com.google.android.libraries.navigation.internal.aad.s.a(f7 >= 0.0f, "line width is negative");
        synchronized (this) {
            try {
                this.f6783r.d(f7);
                for (int i7 = 0; i7 < this.A.size(); i7++) {
                    ((hp) this.A.get(i7)).d(f7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        U(3);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.v
    public final void z(float f7) {
        this.f6774i.a();
        this.f6773h.c(com.google.android.libraries.navigation.internal.aav.b.POLYLINE_Z_INDEX);
        synchronized (this) {
            this.f6786u = f7;
        }
        U(7);
    }
}
