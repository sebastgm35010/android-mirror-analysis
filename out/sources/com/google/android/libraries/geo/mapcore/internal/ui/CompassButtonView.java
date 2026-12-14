package com.google.android.libraries.geo.mapcore.internal.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class CompassButtonView extends FrameLayout implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f4282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f4284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public gn f4287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f4288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f4289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f4290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f4291j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f4292k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Matrix f4293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Matrix f4294m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f4295n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f4296o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4297p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f4298q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f4299r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Drawable f4300s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4301t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4302u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4303v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ka.a f4304w;

    static {
        com.google.android.libraries.navigation.internal.mu.a.f(2.5d);
        com.google.android.libraries.navigation.internal.mu.a.f(0.8d);
    }

    public CompassButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4285d = 1;
        this.f4282a = a.OFF_IF_NORTH_UP_TOP_DOWN;
        this.f4283b = true;
        this.f4286e = 3;
        this.f4291j = 0.01f;
        this.f4292k = 0.01f;
        this.f4293l = new Matrix();
        this.f4294m = new Matrix();
        this.f4301t = -1;
        this.f4302u = -1;
        this.f4303v = -1;
        this.f4304w = com.google.android.libraries.navigation.internal.ka.a.SMALL;
    }

    private final void l() {
        int i7 = this.f4285d;
        if (i7 == 2) {
            return;
        }
        if (i7 == 1 && getVisibility() == 0) {
            return;
        }
        if (this.f4285d != 3) {
            animate().setDuration(true != this.f4283b ? 0L : 100L).setStartDelay(0L).alpha(1.0f).setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26774b).withStartAction(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.ui.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4311a.setVisibility(0);
                }
            }).withEndAction(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.ui.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4312a.f4285d = 1;
                }
            });
            this.f4285d = 2;
        } else {
            animate().cancel();
            setVisibility(0);
            setAlpha(1.0f);
            this.f4285d = 1;
        }
    }

    private final void m(boolean z6) {
        int i7;
        if (getVisibility() != 0 || (i7 = this.f4285d) == 4) {
            return;
        }
        if (z6 && i7 == 3) {
            return;
        }
        animate().setDuration(true != this.f4283b ? 0L : 500L).setStartDelay(true == z6 ? 1600L : 0L).alpha(0.0f).setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26775c).withStartAction(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.ui.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f4309a.f4285d = 4;
            }
        }).withEndAction(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                CompassButtonView compassButtonView = this.f4310a;
                compassButtonView.setVisibility(4);
                compassButtonView.f4285d = 1;
            }
        });
        this.f4285d = 3;
    }

    private static final boolean n(float f7) {
        return f7 < 0.5f || f7 > 359.5f;
    }

    public final void a(float f7, float f8) {
        if (n(f7)) {
            this.f4289h = 0.0f;
            this.f4290i = f8;
            b();
            return;
        }
        float f9 = this.f4289h;
        if (Math.abs(f7 - f9) < this.f4291j) {
            float f10 = f8 - this.f4290i;
            if (Math.abs(f10) < this.f4292k && f9 != 0.0f) {
                return;
            }
        }
        this.f4289h = f7;
        this.f4290i = f8;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    public final void b() {
        Drawable drawable;
        com.google.android.libraries.navigation.internal.qj.c.f33751b.f();
        int iOrdinal = this.f4282a.ordinal();
        if (iOrdinal == 0) {
            m(false);
        } else if (iOrdinal == 1) {
            l();
        } else if (iOrdinal == 2) {
            float f7 = this.f4290i;
            if (!n(this.f4289h) || f7 >= 0.5f) {
                l();
            } else {
                m(true);
            }
        }
        if (this.f4288g == null) {
            if (this.f4285d == 1 && getVisibility() != 0) {
                return;
            }
            ImageView imageView = new ImageView(getContext());
            this.f4288g = imageView;
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
            addView(this.f4288g, new FrameLayout.LayoutParams(-1, -1));
        }
        ImageView imageView2 = this.f4288g;
        ar.q(imageView2);
        int i7 = this.f4301t;
        if (i7 != -1) {
            if (i7 != 0) {
                this.f4298q = getContext().getResources().getDrawable(this.f4301t);
            } else {
                this.f4298q = null;
            }
            this.f4301t = -1;
        }
        int i8 = this.f4302u;
        if (i8 != -1) {
            if (i8 != 0) {
                this.f4299r = getContext().getResources().getDrawable(this.f4302u);
            } else {
                this.f4299r = null;
            }
            this.f4302u = -1;
        }
        int i9 = this.f4303v;
        if (i9 != -1) {
            if (i9 != 0) {
                setBackgroundResource(i9);
            } else {
                setBackground(null);
            }
            this.f4303v = -1;
        }
        boolean zN = n(this.f4289h);
        int i10 = this.f4286e;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        if (i11 == 0) {
            drawable = this.f4298q;
        } else if (i11 == 1) {
            drawable = this.f4299r;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException();
            }
            if (zN) {
                drawable = this.f4298q;
            } else {
                drawable = this.f4299r;
            }
        }
        imageView2.setImageDrawable(drawable);
        if (drawable == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (this.f4296o != width || this.f4297p != height) {
            this.f4293l.reset();
            this.f4293l.setRectToRect(new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()), new RectF(0.0f, 0.0f, width, height), Matrix.ScaleToFit.CENTER);
            this.f4296o = width;
            this.f4297p = height;
        }
        this.f4294m.set(this.f4293l);
        if (this.f4295n) {
            imageView2.setRotation(-this.f4289h);
        } else {
            this.f4294m.postRotate(-this.f4289h, width / 2.0f, height / 2.0f);
        }
        imageView2.setImageMatrix(this.f4294m);
    }

    public final void c(Float f7) {
        if (f7 != null) {
            this.f4289h = f7.floatValue();
        }
    }

    public final void d(ah ahVar) {
        this.f4299r = ahVar == null ? null : ahVar.a(getContext());
        b();
    }

    public final void e(ah ahVar) {
        this.f4298q = ahVar == null ? null : ahVar.a(getContext());
        b();
    }

    public final void f(ah ahVar) {
        this.f4300s = ahVar == null ? null : ahVar.a(getContext());
        b();
    }

    public final void g(com.google.android.libraries.navigation.internal.ka.a aVar) {
        if (aVar != null) {
            ar.k(false);
            if (this.f4304w == aVar) {
                return;
            }
            this.f4304w = aVar;
            b();
        }
    }

    public final void h() {
        b();
    }

    public final void i(Boolean bool) {
    }

    public final void j(boolean z6) {
        if (this.f4295n == z6) {
            return;
        }
        this.f4295n = z6;
        b();
    }

    public final void k(a aVar) {
        if (aVar != null) {
            setVisibilityMode(aVar);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), getContext().getString(com.google.android.libraries.navigation.internal.qa.e.f33213a)));
        Resources resources = getContext().getResources();
        int i7 = com.google.android.libraries.navigation.internal.qa.d.f33211a;
        int i8 = (int) this.f4289h;
        accessibilityNodeInfo.setContentDescription(resources.getQuantityString(i7, i8, Integer.valueOf(i8)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        if (z6) {
            b();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.ui.b
    public final void setBackgroundDrawableId(int i7) {
        this.f4303v = i7;
        if (i7 != -1) {
            b();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.ui.b
    public final void setNeedleDrawableId(int i7) {
        this.f4302u = i7;
        if (i7 != -1) {
            b();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.ui.b
    public final void setNorthDrawableId(int i7) {
        this.f4301t = i7;
        if (i7 != -1) {
            b();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.ui.b
    public final void setVisibilityMode(a aVar) {
        this.f4282a = aVar;
        this.f4283b = true;
        b();
    }
}
