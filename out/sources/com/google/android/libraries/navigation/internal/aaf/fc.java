package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.yc.ka;
import com.google.android.libraries.navigation.internal.yc.kb;
import com.google.android.libraries.navigation.internal.yc.kc;
import com.google.android.libraries.navigation.internal.yc.kj;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class fc implements com.google.android.libraries.navigation.internal.lq.u, com.google.android.libraries.navigation.internal.lq.at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6664a = "fc";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aad.z f6668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.bf f6669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final cz f6670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ep f6671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ec f6672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6673j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final z f6675l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final hw f6676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final fb f6677n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lq.bd f6678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lq.al f6679p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lq.ap f6680q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lq.an f6681r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ac f6682s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6674k = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6665b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f6666c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f6667d = new ConcurrentHashMap();

    public fc(fb fbVar, cz czVar, z zVar, com.google.android.libraries.navigation.internal.aad.z zVar2, hw hwVar, ep epVar, ec ecVar, ac acVar) {
        com.google.android.libraries.navigation.internal.yc.bo.d(8, "expectedKeys");
        ka kaVar = new ka();
        com.google.android.libraries.navigation.internal.yc.bo.d(2, "expectedValuesPerKey");
        new kj(new kc(kaVar).f40098a.a(), new kb());
        this.f6673j = true;
        this.f6677n = fbVar;
        this.f6670g = czVar;
        this.f6675l = zVar;
        this.f6668e = zVar2;
        this.f6676m = hwVar;
        this.f6671h = epVar;
        this.f6672i = ecVar;
        this.f6682s = acVar;
        this.f6678o = null;
        this.f6669f = null;
        this.f6679p = null;
        this.f6680q = null;
        this.f6681r = null;
    }

    private final void q() {
        TreeSet treeSet = new TreeSet(new Comparator() { // from class: com.google.android.libraries.navigation.internal.aaf.ex
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ew ewVar = (ew) obj;
                ew ewVar2 = (ew) obj2;
                return ewVar.c() == ewVar2.c() ? Long.compare(ewVar.f6636g, ewVar2.f6636g) : Float.compare(ewVar.c(), ewVar2.c());
            }
        });
        treeSet.addAll(this.f6667d.keySet());
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            View view = (View) this.f6667d.get((ew) it.next());
            if (view != null) {
                view.bringToFront();
            }
        }
    }

    private static final Point r(gd gdVar, ew ewVar) {
        return gdVar.a(ewVar.g());
    }

    @Override // com.google.android.libraries.navigation.internal.lq.u
    public final void a(CameraPosition cameraPosition) throws RemoteException {
        View view;
        for (Map.Entry entry : this.f6667d.entrySet()) {
            ew ewVar = (ew) entry.getKey();
            if (ewVar.N() == 1 && (view = (View) entry.getValue()) != null) {
                Point pointR = r(this.f6682s.e(), ewVar);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                float fH = ewVar.H() * view.getMeasuredWidth();
                float fI = ewVar.I() * view.getMeasuredHeight();
                int i7 = (int) fH;
                layoutParams.leftMargin = pointR.x - i7;
                int i8 = (int) fI;
                layoutParams.topMargin = pointR.y - i8;
                view.setLayoutParams(layoutParams);
                view.setAlpha(ewVar.G());
                float fL = ewVar.L();
                if (fL != 0.0f) {
                    view.setPivotX(i7);
                    view.setPivotY(i8);
                    view.setRotation(fL);
                }
            }
        }
        Iterator it = this.f6666c.keySet().iterator();
        while (it.hasNext()) {
            o((ew) it.next());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.at
    public final void aG(com.google.android.libraries.navigation.internal.lr.n nVar) throws RemoteException {
        boolean z6 = this.f6673j;
        if (z6 == ((dv) nVar).f6541a) {
            return;
        }
        this.f6673j = !z6;
        for (final ew ewVar : this.f6665b.keySet()) {
            com.google.android.libraries.navigation.internal.aad.ah.a().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.fa
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6662a.d(ewVar, 1);
                }
            });
        }
    }

    @Nullable
    final ev b(ew ewVar) {
        ev evVar = (ev) this.f6665b.get(ewVar);
        if (evVar != null) {
            return evVar;
        }
        com.google.android.libraries.navigation.internal.aad.p.f(f6664a, 6);
        return null;
    }

    public final ew c(MarkerOptions markerOptions) {
        this.f6668e.a();
        com.google.android.libraries.navigation.internal.aad.t.a(markerOptions.getPosition() != null, "latlng cannot be null - a position is required.");
        ew ewVar = new ew(String.format(Locale.getDefault(), "m%d", Integer.valueOf(this.f6674k)), markerOptions, this, this.f6675l, this.f6668e, this.f6676m);
        ewVar.f6636g = SystemClock.elapsedRealtimeNanos();
        this.f6674k++;
        Objects.equals(this.f6672i.j(), "P");
        com.google.android.libraries.navigation.internal.aeo.d.o();
        ev evVarB = this.f6677n.b(ewVar);
        ewVar.f6635f = evVarB;
        evVarB.d();
        this.f6665b.put(ewVar, evVarB);
        if (ewVar.N() == 1) {
            q();
        }
        return ewVar;
    }

    public final void d(ew ewVar, int i7) {
        com.google.android.libraries.navigation.internal.aeo.d.o();
        ev evVarB = b(ewVar);
        if (evVarB != null) {
            evVarB.h(i7);
        } else {
            com.google.android.libraries.navigation.internal.aeo.d.o();
        }
        if (ewVar.Y()) {
            return;
        }
        if (ewVar.N() == 1 && i7 == 11) {
            q();
        }
        if (this.f6666c.containsKey(ewVar)) {
            o(ewVar);
        }
    }

    public final void e(ew ewVar) {
        ((ev) this.f6665b.get(ewVar)).e();
        View view = (View) this.f6666c.get(ewVar);
        if (view != null) {
            view.setVisibility(0);
            o(ewVar);
        }
        com.google.android.libraries.navigation.internal.lq.bf bfVar = this.f6669f;
        if (bfVar != null) {
            try {
                ((com.google.android.gms.maps.a) bfVar).f3307a.onMarkerDragEnd(new Marker(ewVar));
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
        if (this.f6667d.get(ewVar) != null) {
            q();
        }
    }

    public final void f(ew ewVar) {
        this.f6668e.a();
        if (this.f6679p == null) {
            this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_INFO_WINDOW_CLICK_WITHOUT_LISTENER);
            return;
        }
        this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_INFO_WINDOW_CLICK_WITH_LISTENER);
        try {
            ((com.google.android.gms.maps.b) this.f6679p).f3429a.onInfoWindowClick(new Marker(ewVar));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void g(ew ewVar) {
        View view;
        if (this.f6673j && (view = (View) this.f6666c.get(ewVar)) != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
            this.f6666c.remove(ewVar);
        }
        if (this.f6681r == null) {
            this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_INFO_WINDOW_CLOSE_WITHOUT_LISTENER);
            return;
        }
        this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_INFO_WINDOW_CLOSE_WITH_LISTENER);
        try {
            ((com.google.android.gms.maps.d) this.f6681r).f3444a.onInfoWindowClose(new Marker(ewVar));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void h(ew ewVar) {
        if (this.f6680q == null) {
            this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_INFO_WINDOW_LONG_CLICK_WITHOUT_LISTENER);
            return;
        }
        this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_INFO_WINDOW_LONG_CLICK_WITH_LISTENER);
        try {
            ((com.google.android.gms.maps.c) this.f6680q).f3443a.onInfoWindowLongClick(new Marker(ewVar));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void i(@Nullable com.google.android.libraries.navigation.internal.lq.bd bdVar) {
        this.f6668e.a();
        this.f6678o = bdVar;
    }

    public final void j(@Nullable com.google.android.libraries.navigation.internal.lq.bf bfVar) {
        this.f6668e.a();
        this.f6669f = bfVar;
    }

    public final void k(@Nullable com.google.android.libraries.navigation.internal.lq.al alVar) {
        this.f6668e.a();
        this.f6679p = alVar;
    }

    public final void l(@Nullable com.google.android.libraries.navigation.internal.lq.an anVar) {
        this.f6668e.a();
        this.f6681r = anVar;
    }

    public final void m(@Nullable com.google.android.libraries.navigation.internal.lq.ap apVar) {
        this.f6668e.a();
        this.f6680q = apVar;
    }

    public final void n(ew ewVar, boolean z6) {
        ev evVarB = b(ewVar);
        if (evVarB != null) {
            evVarB.j(z6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:36:0x0131  */
    /* JADX WARN: Code duplicated, block: B:39:0x014c  */
    public final boolean o(final ew ewVar) {
        View view;
        int height;
        int width;
        Point pointR;
        FrameLayout.LayoutParams layoutParams;
        double radians;
        int iSin;
        int i7;
        if (this.f6673j) {
            ViewParent parent = this.f6672i.b().getParent();
            if (!(parent instanceof FrameLayout)) {
                throw new IllegalStateException("Map container must be a FrameLayout for native view markers to work");
            }
            FrameLayout frameLayout = (FrameLayout) parent;
            if (this.f6667d.isEmpty()) {
                Iterator it = this.f6666c.values().iterator();
                while (it.hasNext()) {
                    frameLayout.removeView((View) it.next());
                }
                this.f6666c.clear();
                return false;
            }
            View view2 = (View) this.f6666c.get(ewVar);
            View viewB = this.f6670g.b(ewVar);
            if (view2 != null) {
                boolean z6 = ewVar.Y() || !ewVar.F() || viewB == null;
                if (z6 || view2 != viewB) {
                    frameLayout.removeView(view2);
                    this.f6666c.remove(ewVar);
                    if (!z6) {
                        if (viewB != null) {
                            viewB.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.navigation.internal.aaf.ey
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    this.f6654a.f(ewVar);
                                }
                            });
                            viewB.setLongClickable(true);
                            viewB.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.android.libraries.navigation.internal.aaf.ez
                                @Override // android.view.View.OnLongClickListener
                                public final boolean onLongClick(View view3) {
                                    this.f6656a.h(ewVar);
                                    return true;
                                }
                            });
                            this.f6666c.clear();
                            this.f6666c.put(ewVar, viewB);
                            view = (View) this.f6667d.get(ewVar);
                            if (view != null) {
                                height = view.getMeasuredHeight();
                                width = view.getMeasuredWidth();
                            } else {
                                Bitmap bitmapO = ewVar.O();
                                height = bitmapO.getHeight();
                                width = bitmapO.getWidth();
                            }
                            pointR = r(this.f6682s.e(), ewVar);
                            layoutParams = new FrameLayout.LayoutParams(-2, -2);
                            double d7 = width;
                            int iH = pointR.x - ((int) ((((double) ewVar.H()) - 0.5d) * d7));
                            float f7 = height;
                            int I = pointR.y - ((int) (ewVar.I() * f7));
                            double dJ = ewVar.J();
                            float fK = f7 * ewVar.K();
                            radians = Math.toRadians(ewVar.L());
                            iSin = I + ((int) fK);
                            i7 = iH + ((int) ((dJ - 0.5d) * d7));
                            if (radians != 0.0d) {
                                double dCos = ((double) (i7 - pointR.x)) * Math.cos(radians);
                                double dSin = ((double) (iSin - pointR.y)) * Math.sin(radians);
                                int i8 = pointR.x;
                                iSin = (int) ((((double) (i7 - i8)) * Math.sin(radians)) + (((double) (iSin - pointR.y)) * Math.cos(radians)) + ((double) pointR.y));
                                i7 = (int) ((dCos - dSin) + ((double) i8));
                            }
                            layoutParams.leftMargin = i7 - (viewB.getMeasuredWidth() / 2);
                            layoutParams.topMargin = iSin - viewB.getMeasuredHeight();
                            viewB.setLayoutParams(layoutParams);
                            if (viewB.getParent() == null) {
                                frameLayout.addView(viewB, layoutParams);
                            }
                            viewB.bringToFront();
                            return true;
                        }
                    }
                } else if (viewB != null) {
                    viewB.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.navigation.internal.aaf.ey
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            this.f6654a.f(ewVar);
                        }
                    });
                    viewB.setLongClickable(true);
                    viewB.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.android.libraries.navigation.internal.aaf.ez
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view3) {
                            this.f6656a.h(ewVar);
                            return true;
                        }
                    });
                    this.f6666c.clear();
                    this.f6666c.put(ewVar, viewB);
                    view = (View) this.f6667d.get(ewVar);
                    if (view != null) {
                        height = view.getMeasuredHeight();
                        width = view.getMeasuredWidth();
                    } else {
                        Bitmap bitmapO2 = ewVar.O();
                        height = bitmapO2.getHeight();
                        width = bitmapO2.getWidth();
                    }
                    pointR = r(this.f6682s.e(), ewVar);
                    layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    double d8 = width;
                    int iH2 = pointR.x - ((int) ((((double) ewVar.H()) - 0.5d) * d8));
                    float f8 = height;
                    int I2 = pointR.y - ((int) (ewVar.I() * f8));
                    double dJ2 = ewVar.J();
                    float fK2 = f8 * ewVar.K();
                    radians = Math.toRadians(ewVar.L());
                    iSin = I2 + ((int) fK2);
                    i7 = iH2 + ((int) ((dJ2 - 0.5d) * d8));
                    if (radians != 0.0d) {
                        double dCos2 = ((double) (i7 - pointR.x)) * Math.cos(radians);
                        double dSin2 = ((double) (iSin - pointR.y)) * Math.sin(radians);
                        int i9 = pointR.x;
                        iSin = (int) ((((double) (i7 - i9)) * Math.sin(radians)) + (((double) (iSin - pointR.y)) * Math.cos(radians)) + ((double) pointR.y));
                        i7 = (int) ((dCos2 - dSin2) + ((double) i9));
                    }
                    layoutParams.leftMargin = i7 - (viewB.getMeasuredWidth() / 2);
                    layoutParams.topMargin = iSin - viewB.getMeasuredHeight();
                    viewB.setLayoutParams(layoutParams);
                    if (viewB.getParent() == null) {
                        frameLayout.addView(viewB, layoutParams);
                    }
                    viewB.bringToFront();
                    return true;
                }
            } else if (viewB != null) {
                viewB.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.navigation.internal.aaf.ey
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        this.f6654a.f(ewVar);
                    }
                });
                viewB.setLongClickable(true);
                viewB.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.android.libraries.navigation.internal.aaf.ez
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view3) {
                        this.f6656a.h(ewVar);
                        return true;
                    }
                });
                this.f6666c.clear();
                this.f6666c.put(ewVar, viewB);
                view = (View) this.f6667d.get(ewVar);
                if (view != null) {
                    height = view.getMeasuredHeight();
                    width = view.getMeasuredWidth();
                } else {
                    Bitmap bitmapO3 = ewVar.O();
                    height = bitmapO3.getHeight();
                    width = bitmapO3.getWidth();
                }
                pointR = r(this.f6682s.e(), ewVar);
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
                double d9 = width;
                int iH3 = pointR.x - ((int) ((((double) ewVar.H()) - 0.5d) * d9));
                float f9 = height;
                int I3 = pointR.y - ((int) (ewVar.I() * f9));
                double dJ3 = ewVar.J();
                float fK3 = f9 * ewVar.K();
                radians = Math.toRadians(ewVar.L());
                iSin = I3 + ((int) fK3);
                i7 = iH3 + ((int) ((dJ3 - 0.5d) * d9));
                if (radians != 0.0d) {
                    double dCos3 = ((double) (i7 - pointR.x)) * Math.cos(radians);
                    double dSin3 = ((double) (iSin - pointR.y)) * Math.sin(radians);
                    int i10 = pointR.x;
                    iSin = (int) ((((double) (i7 - i10)) * Math.sin(radians)) + (((double) (iSin - pointR.y)) * Math.cos(radians)) + ((double) pointR.y));
                    i7 = (int) ((dCos3 - dSin3) + ((double) i10));
                }
                layoutParams.leftMargin = i7 - (viewB.getMeasuredWidth() / 2);
                layoutParams.topMargin = iSin - viewB.getMeasuredHeight();
                viewB.setLayoutParams(layoutParams);
                if (viewB.getParent() == null) {
                    frameLayout.addView(viewB, layoutParams);
                }
                viewB.bringToFront();
                return true;
            }
        }
        return false;
    }

    public final boolean p(ew ewVar) {
        String strR;
        this.f6668e.a();
        com.google.android.libraries.navigation.internal.lq.bd bdVar = this.f6678o;
        if (bdVar != null) {
            try {
                if (((com.google.android.gms.maps.z) bdVar).f3610a.onMarkerClick(new Marker(ewVar))) {
                    this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_CLICK_WITH_INTERRUPTING_LISTENER);
                    return true;
                }
                this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_CLICK_WITH_LISTENER);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            if (com.google.android.libraries.navigation.internal.aeo.ae.c()) {
                View viewB = this.f6672i.b();
                int i7 = co.f6438b;
                if (com.google.android.libraries.navigation.internal.aad.x.a(ewVar.j())) {
                    strR = !com.google.android.libraries.navigation.internal.aad.x.a(ewVar.R()) ? ewVar.R() : "";
                } else {
                    strR = co.a(ewVar);
                }
                viewB.announceForAccessibility(strR);
            }
            this.f6676m.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_CLICK_WITHOUT_LISTENER);
        }
        com.google.android.libraries.navigation.internal.aeo.d.m();
        if (!ewVar.f6639j) {
            ewVar.f6634e.a();
            ewVar.f6633d.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_SHOW_INFO_BUBBLE);
            ewVar.f6631b.n(ewVar, false);
        }
        ep epVar = this.f6671h;
        boolean z6 = this.f6677n.c().size() > 1;
        if (!epVar.f6605d) {
            epVar.e(true, ewVar, z6);
        }
        return false;
    }
}
