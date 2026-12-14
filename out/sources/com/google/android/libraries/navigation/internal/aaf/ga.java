package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.JointType;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.maps.android.data.kml.KmlPolygon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class ga extends com.google.android.libraries.navigation.internal.lr.s implements fo, fz {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PolygonOptions f6741b = new PolygonOptions();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.lg.l f6742c = new com.google.android.libraries.navigation.internal.lg.n(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f6743d = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public fq f6744a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final fp f6746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final hw f6747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f6748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f6749i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f6750j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6751k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f6752l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f6753m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6754n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private PatternItem[] f6757q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6758r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6759s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6760t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6761u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f6762v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6763w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6764x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.lg.l f6765y;

    public ga(PolygonOptions polygonOptions, fp fpVar, hw hwVar, com.google.android.libraries.navigation.internal.aad.z zVar) {
        new HashSet();
        com.google.android.libraries.navigation.internal.aad.s.k(polygonOptions, "PolygonOptions cannot be null.");
        com.google.android.libraries.navigation.internal.aad.s.k(fpVar, "OverlayManager cannot be null.");
        this.f6746f = fpVar;
        com.google.android.libraries.navigation.internal.aad.s.k(hwVar, "UsageLog cannot be null.");
        this.f6747g = hwVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "ThreadChecker cannot be null.");
        this.f6748h = zVar;
        this.f6745e = String.format(Locale.getDefault(), "pg%d", Integer.valueOf(f6743d.getAndIncrement()));
        this.f6765y = f6742c;
        ArrayList arrayList = new ArrayList();
        this.f6749i = arrayList;
        this.f6750j = new ArrayList();
        this.f6751k = false;
        this.f6752l = new ArrayList();
        this.f6753m = new ArrayList();
        this.f6754n = false;
        com.google.android.libraries.navigation.internal.aad.s.a(polygonOptions.getStrokeWidth() >= 0.0f, "stroke width is negative");
        this.f6759s = polygonOptions.getStrokeWidth();
        this.f6755o = polygonOptions.getStrokeColor();
        int strokeJointType = polygonOptions.getStrokeJointType();
        this.f6756p = strokeJointType;
        if (!JointType.a(strokeJointType)) {
            com.google.android.libraries.navigation.internal.aad.p.c(String.format("Unrecognized JointType value [%s] in %s, drawing DEFAULT JointType instead.", Integer.valueOf(strokeJointType), KmlPolygon.GEOMETRY_TYPE));
        }
        this.f6757q = PatternItem.b(polygonOptions.getStrokePattern());
        this.f6758r = polygonOptions.getFillColor();
        this.f6760t = polygonOptions.getZIndex();
        this.f6762v = polygonOptions.isVisible();
        this.f6761u = polygonOptions.isGeodesic();
        this.f6763w = polygonOptions.isClickable();
        arrayList.addAll(polygonOptions.getPoints());
        L(arrayList);
        Iterator<List<LatLng>> it = polygonOptions.getHoles().iterator();
        while (it.hasNext()) {
            ArrayList arrayList2 = new ArrayList(it.next());
            L(arrayList2);
            this.f6752l.add(arrayList2);
        }
        int strokeColor = polygonOptions.getStrokeColor();
        PolygonOptions polygonOptions2 = f6741b;
        if (strokeColor != polygonOptions2.getStrokeColor()) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_STROKE_COLOR);
        }
        if (polygonOptions.getStrokeWidth() != polygonOptions2.getStrokeWidth()) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_WIDTH);
        }
        if (polygonOptions.getFillColor() != polygonOptions2.getFillColor()) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_FILL_COLOR);
        }
        if (polygonOptions.getStrokeJointType() != polygonOptions2.getStrokeJointType()) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_STROKE_JOINT_TYPE);
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(polygonOptions.getStrokePattern(), polygonOptions2.getStrokePattern())) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_STROKE_PATTERN);
        }
        if (polygonOptions.isGeodesic() != polygonOptions2.isGeodesic()) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_GEODESIC);
        }
        if (polygonOptions.isVisible() != polygonOptions2.isVisible()) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_VISIBILITY);
        }
        if (polygonOptions.getZIndex() != polygonOptions2.getZIndex()) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_Z_INDEX);
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(polygonOptions.getHoles(), polygonOptions2.getHoles())) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_HOLES);
        }
        if (polygonOptions.isClickable() != polygonOptions2.isClickable()) {
            this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_CLICKABILITY);
        }
    }

    private static void L(List list) {
        com.google.android.libraries.navigation.internal.aad.s.k(list, "Null points");
        com.google.android.libraries.navigation.internal.aad.t.a(!list.isEmpty(), "List<LatLng> cannot be empty.");
        if (((LatLng) list.get(0)).equals(list.get(list.size() - 1))) {
            return;
        }
        list.add((LatLng) list.get(0));
    }

    private static void M(List list, int i7) {
        com.google.android.libraries.navigation.internal.aad.s.k(list, "Null holes");
        com.google.android.libraries.navigation.internal.aad.s.a(i7 >= 0, "Negative newNumHoles");
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 >= list.size()) {
                list.add(new ArrayList());
            } else if (list.get(i8) == null) {
                list.set(i8, new ArrayList());
            }
        }
        list.subList(i7, list.size()).clear();
    }

    private final void N(int i7) {
        synchronized (this) {
            try {
                if (this.f6764x) {
                    return;
                }
                com.google.android.libraries.navigation.internal.aeo.d.q();
                fq fqVar = this.f6744a;
                if (fqVar != null) {
                    fqVar.b(i7);
                } else {
                    com.google.android.libraries.navigation.internal.aeo.d.q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized int A() {
        return this.f6758r;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized int B() {
        return this.f6755o;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized int C() {
        return this.f6756p;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized void D(List list) {
        try {
            com.google.android.libraries.navigation.internal.aad.s.k(list, "Null outputHoles");
            if (this.f6761u && !this.f6754n) {
                M(this.f6753m, this.f6752l.size());
                for (int i7 = 0; i7 < this.f6752l.size(); i7++) {
                    bw.g((List) this.f6752l.get(i7), (List) this.f6753m.get(i7), new ArrayList());
                }
                this.f6754n = true;
            }
            List list2 = this.f6761u ? this.f6753m : this.f6752l;
            M(list, list2.size());
            for (int i8 = 0; i8 < list2.size(); i8++) {
                List list3 = (List) list.get(i8);
                list3.clear();
                list3.addAll((Collection) list2.get(i8));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized void E(List list) {
        try {
            com.google.android.libraries.navigation.internal.aad.s.k(list, "Null outputOutline");
            if (this.f6761u && !this.f6751k) {
                bw.g(this.f6749i, this.f6750j, new ArrayList());
                this.f6751k = true;
            }
            list.clear();
            list.addAll(this.f6761u ? this.f6750j : this.f6749i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final void F() {
        this.f6748h.a();
        fp fpVar = this.f6746f;
        com.google.android.libraries.navigation.internal.lq.bp bpVar = fpVar.f6708d;
        if (bpVar == null) {
            fpVar.f6710f.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_CLICK_WITHOUT_LISTENER);
            return;
        }
        try {
            ((com.google.android.gms.maps.m) bpVar).f3453a.onPolygonClick(new Polygon(this));
            fpVar.f6710f.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_CLICK_WITH_LISTENER);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fo
    public final void G() {
        synchronized (this) {
            try {
                if (this.f6764x) {
                    return;
                }
                this.f6765y = f6742c;
                this.f6764x = true;
                fq fqVar = this.f6744a;
                if (fqVar != null) {
                    fqVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized boolean H() {
        return this.f6763w;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final boolean I() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized boolean J() {
        return this.f6762v;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    @Nullable
    public final synchronized PatternItem[] K() {
        return this.f6757q;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final boolean V(com.google.android.libraries.navigation.internal.lr.t tVar) {
        return equals(tVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized boolean W() {
        this.f6748h.a();
        return H();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized boolean X() {
        this.f6748h.a();
        return this.f6761u;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized boolean Y() {
        this.f6748h.a();
        return J();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized float a() {
        this.f6748h.a();
        return y();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized float b() {
        this.f6748h.a();
        return z();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized int c() {
        this.f6748h.a();
        return A();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized int d() {
        this.f6748h.a();
        return B();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final int e() {
        this.f6748h.a();
        return C();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final int f() {
        return hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final com.google.android.libraries.navigation.internal.lg.l g() {
        this.f6748h.a();
        return this.f6765y;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final String h() {
        return this.f6745e;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized List i() {
        ArrayList arrayList;
        this.f6748h.a();
        arrayList = new ArrayList(this.f6752l.size());
        Iterator it = this.f6752l.iterator();
        while (it.hasNext()) {
            arrayList.add(new ArrayList((List) it.next()));
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final synchronized List j() {
        this.f6748h.a();
        return new ArrayList(this.f6749i);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    @Nullable
    public final List k() {
        this.f6748h.a();
        PatternItem[] patternItemArrK = K();
        if (patternItemArrK == null) {
            return null;
        }
        return new ArrayList(Arrays.asList(patternItemArrK));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void l() {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_REMOVE);
        G();
        this.f6746f.b(this);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void m(boolean z6) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_CLICKABILITY);
        synchronized (this) {
            this.f6763w = z6;
        }
        N(12);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void n(int i7) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_FILL_COLOR);
        synchronized (this) {
            this.f6758r = i7;
        }
        N(5);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void o(boolean z6) {
        boolean z7;
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_GEODESIC);
        synchronized (this) {
            try {
                if (this.f6761u != z6) {
                    this.f6761u = z6;
                    z7 = true;
                } else {
                    z7 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z7) {
            N(1);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void p(List list) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_HOLES);
        synchronized (this) {
            try {
                M(this.f6752l, list.size());
                for (int i7 = 0; i7 < list.size(); i7++) {
                    List list2 = (List) this.f6752l.get(i7);
                    list2.clear();
                    list2.addAll((List) list.get(i7));
                    L(list2);
                }
                this.f6754n = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        N(2);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void q(List list) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_SET_POINTS);
        synchronized (this) {
            try {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (this.f6749i.isEmpty()) {
                            break;
                        } else {
                            return;
                        }
                    }
                    double d7 = ((LatLng) it.next()).latitude;
                    if ((d7 <= 0.0d && d7 > -90.0d) || (d7 > 0.0d && d7 < 90.0d)) {
                        break;
                        break;
                    }
                }
                this.f6749i.clear();
                this.f6749i.addAll(list);
                L(this.f6749i);
                this.f6751k = false;
                N(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void r(int i7) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_STROKE_COLOR);
        synchronized (this) {
            this.f6755o = i7;
        }
        N(4);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void s(int i7) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_STROKE_JOINT_TYPE);
        synchronized (this) {
            this.f6756p = i7;
        }
        if (!JointType.a(i7)) {
            com.google.android.libraries.navigation.internal.aad.p.c(String.format("Unrecognized JointType value [%s] in %s, drawing DEFAULT JointType instead.", Integer.valueOf(i7), KmlPolygon.GEOMETRY_TYPE));
        }
        N(10);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void t(@Nullable List list) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_STROKE_PATTERN);
        synchronized (this) {
            this.f6757q = PatternItem.b(list);
        }
        N(11);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void u(float f7) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_WIDTH);
        com.google.android.libraries.navigation.internal.aad.s.a(f7 >= 0.0f, "stroke width is negative");
        synchronized (this) {
            this.f6759s = f7;
        }
        N(3);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void v(com.google.android.libraries.navigation.internal.lg.l lVar) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_SET_TAG);
        this.f6765y = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void w(boolean z6) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_VISIBILITY);
        synchronized (this) {
            this.f6762v = z6;
        }
        N(6);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.t
    public final void x(float f7) {
        this.f6748h.a();
        this.f6747g.c(com.google.android.libraries.navigation.internal.aav.b.POLYGON_Z_INDEX);
        synchronized (this) {
            this.f6760t = f7;
        }
        N(7);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized float y() {
        return this.f6759s;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fz
    public final synchronized float z() {
        return this.f6760t;
    }
}
