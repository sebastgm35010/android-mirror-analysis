package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public final class ep extends com.google.android.libraries.navigation.internal.lq.t implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f6600f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f6601g = com.google.android.gms.maps.aj.f3331e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f6602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ew f6606e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final be f6607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ImageView f6608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ImageView f6609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LinkedList f6610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f6611l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final by f6612m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6613n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CameraPosition f6614o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f6615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f6616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f6617r;

    @VisibleForTesting
    public ep(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, be beVar, by byVar, boolean z6) {
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
        this.f6607h = beVar;
        this.f6602a = linearLayout;
        this.f6608i = imageView;
        this.f6609j = imageView2;
        this.f6612m = byVar;
        this.f6605d = z6;
        this.f6615p = beVar.e(com.google.android.gms.maps.ak.f3334c);
        this.f6616q = beVar.e(com.google.android.gms.maps.ak.f3333b);
        this.f6617r = beVar.e(com.google.android.gms.maps.ak.f3332a);
        this.f6610k = new LinkedList();
        linearLayout.setOrientation(0);
        linearLayout.setTag("GoogleMapToolbar");
        linearLayout.setVisibility(8);
        imageView.setImageDrawable(beVar.l(com.google.android.gms.maps.al.f3360s));
        imageView.setContentDescription(beVar.n(com.google.android.gms.maps.am.f3372h));
        imageView.setTag("GoogleMapOpenGmmButton");
        imageView2.setImageDrawable(beVar.l(com.google.android.gms.maps.al.f3359r));
        imageView2.setContentDescription(beVar.n(com.google.android.gms.maps.am.f3367c));
        imageView2.setTag("GoogleMapDirectionsButton");
        imageView2.setColorFilter(beVar.d(f6601g));
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        linearLayout.addView(imageView2);
        linearLayout.addView(imageView);
    }

    @VisibleForTesting
    static void b(View view, boolean z6) {
        TranslateAnimation translateAnimation;
        if (z6 == (view.getVisibility() == 0)) {
            return;
        }
        if (z6) {
            translateAnimation = new TranslateAnimation(2, true != g(view) ? 0.8f : -0.2f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setInterpolator(new DecelerateInterpolator());
            translateAnimation.setDuration(300L);
        } else {
            translateAnimation = new TranslateAnimation(1, 0.0f, 2, true != g(view) ? 0.8f : -0.2f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setInterpolator(new AccelerateInterpolator());
            translateAnimation.setDuration(300L);
        }
        view.startAnimation(translateAnimation);
    }

    private final void f(ImageView imageView, int i7) {
        imageView.setBackground(this.f6607h.l(i7));
        Drawable background = imageView.getBackground();
        imageView.setLayoutParams(new LinearLayout.LayoutParams(background.getIntrinsicWidth(), background.getIntrinsicHeight()));
        if (i7 == com.google.android.gms.maps.al.f3347f) {
            imageView.setPadding(this.f6616q, 0, this.f6615p, this.f6617r);
        } else if (i7 == com.google.android.gms.maps.al.f3343b) {
            imageView.setPadding(this.f6615p, 0, this.f6616q, this.f6617r);
        } else {
            imageView.setPadding(0, 0, 0, this.f6617r);
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER);
    }

    private static boolean g(View view) {
        return view.getLayoutDirection() == 1;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.u
    public final void a(CameraPosition cameraPosition) {
        ew ewVar;
        int i7;
        this.f6614o = cameraPosition;
        if (this.f6605d || (ewVar = this.f6606e) == null) {
            return;
        }
        fc fcVar = ewVar.f6631b;
        Point pointA = fcVar.f6672i.c().e().a(ewVar.g());
        View viewB = fcVar.f6672i.b();
        int i8 = pointA.x;
        if (i8 < 0 || i8 >= viewB.getWidth() || (i7 = pointA.y) < 0 || i7 >= viewB.getHeight()) {
            c();
        }
    }

    public final void c() {
        this.f6606e = null;
        if (!this.f6605d) {
            b(this.f6602a, false);
        }
        this.f6611l = false;
        this.f6602a.setVisibility(8);
    }

    public final void d() {
        if (this.f6611l && this.f6604c && this.f6603b) {
            if (!this.f6605d) {
                b(this.f6602a, true);
            }
            this.f6602a.setVisibility(0);
        }
    }

    public final void e(boolean z6, @Nullable ew ewVar, boolean z7) {
        this.f6611l = true;
        if (this.f6603b) {
            this.f6609j.setVisibility(true != z6 ? 8 : 0);
            this.f6608i.setVisibility(0);
            this.f6606e = ewVar;
            this.f6613n = z7;
            this.f6610k.clear();
            if (z6) {
                this.f6610k.add(this.f6609j);
            }
            this.f6610k.add(this.f6608i);
            int size = this.f6610k.size();
            if (size == 1) {
                f((ImageView) this.f6610k.get(0), com.google.android.gms.maps.al.f3348g);
            } else {
                for (int i7 = 0; i7 < size; i7++) {
                    ImageView imageView = (ImageView) this.f6610k.get(i7);
                    if (i7 == 0) {
                        f(imageView, g(this.f6602a) ? com.google.android.gms.maps.al.f3347f : com.google.android.gms.maps.al.f3343b);
                    } else if (i7 == size - 1) {
                        f(imageView, g(this.f6602a) ? com.google.android.gms.maps.al.f3343b : com.google.android.gms.maps.al.f3347f);
                    } else {
                        f(imageView, com.google.android.gms.maps.al.f3344c);
                    }
                }
            }
            d();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f6608i) {
            this.f6612m.a(this.f6614o, this.f6606e, this.f6613n);
            return;
        }
        if (view == this.f6609j) {
            by byVar = this.f6612m;
            ew ewVar = this.f6606e;
            byVar.c();
            byVar.f6380a.c(com.google.android.libraries.navigation.internal.aav.b.INTENT_DIRECTIONS);
            LatLng latLngG = ewVar == null ? null : ewVar.g();
            if (latLngG == null) {
                return;
            }
            byVar.b("https://maps.google.com/maps?saddr=&daddr=" + latLngG.latitude + "," + latLngG.longitude);
        }
    }
}
