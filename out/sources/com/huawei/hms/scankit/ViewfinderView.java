package com.huawei.hms.scankit;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes5.dex */
public final class ViewfinderView extends View {
    private int[] A;
    private float[] B;
    private Rect C;
    private boolean D;
    Point E;
    private boolean F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f43604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextPaint f43605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f43606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f43607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f43608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f43609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f43610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f43611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f43612i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f43613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f43614k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f43615l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f43616m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f43617n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f43618o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f43619p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f43620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f43621r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f43622s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f43623t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f43624u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f43625v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Rect f43626w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43627x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ValueAnimator f43628y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Paint f43629z;

    public enum a {
        NONE(0),
        LINE(1),
        GRID(2);


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f43634e;

        a(int i7) {
            this.f43634e = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a b(int i7) {
            for (a aVar : values()) {
                if (aVar.f43634e == i7) {
                    return aVar;
                }
            }
            return LINE;
        }
    }

    public enum b {
        TOP(0),
        BOTTOM(1);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f43638d;

        b(int i7) {
            this.f43638d = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b b(int i7) {
            for (b bVar : values()) {
                if (bVar.f43638d == i7) {
                    return bVar;
                }
            }
            return TOP;
        }
    }

    public ViewfinderView(Context context) {
        this(context, null);
    }

    public static int b(Context context, int i7) {
        try {
            return context.getColor(i7);
        } catch (Resources.NotFoundException unused) {
            Log.e("ViewfinderView", "getColor: Resources.NotFoundException");
            return ViewCompat.MEASURED_SIZE_MASK;
        } catch (Exception unused2) {
            Log.e("ViewfinderView", "getColor: Exception");
            return ViewCompat.MEASURED_SIZE_MASK;
        }
    }

    private DisplayMetrics getDisplayMetrics() {
        return getResources().getDisplayMetrics();
    }

    public void a(com.huawei.hms.scankit.aiscan.common.z zVar) {
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f43628y;
        if (valueAnimator != null) {
            valueAnimator.pause();
            this.f43628y.removeAllListeners();
            this.f43628y.cancel();
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        if (this.F) {
            canvas.save();
            String str = Build.DEVICE;
            a(canvas, "HWTAH".equals(str) || str.equals("HWTAH-C"));
            canvas.restore();
        }
        a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f43619p = i7;
        this.f43620q = i8;
        a();
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ViewfinderView);
        this.f43606c = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_scankit_maskColor, b(context, R.color.scankit_viewfinder_mask));
        this.f43607d = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_scankit_frameColor, b(context, R.color.scankit_viewfinder_frame));
        this.f43609f = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_scankit_cornerColor, b(context, R.color.scankit_viewfinder_corner));
        this.f43608e = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_scankit_laserColor, b(context, R.color.scankit_viewfinder_lasers));
        this.f43610g = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_scankit_resultPointColor, b(context, R.color.scankit_viewfinder_result_point_color));
        this.f43613j = typedArrayObtainStyledAttributes.getString(R.styleable.ViewfinderView_scankit_labelText);
        this.f43614k = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_scankit_labelTextColor, b(context, R.color.scankit_viewfinder_text_color));
        this.f43615l = typedArrayObtainStyledAttributes.getDimension(R.styleable.ViewfinderView_scankit_labelTextSize, TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()));
        this.f43611h = typedArrayObtainStyledAttributes.getDimension(R.styleable.ViewfinderView_scankit_labelTextPadding, TypedValue.applyDimension(1, 24.0f, getResources().getDisplayMetrics()));
        this.f43612i = b.b(typedArrayObtainStyledAttributes.getInt(R.styleable.ViewfinderView_scankit_labelTextLocation, 0));
        this.f43618o = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ViewfinderView_scankit_showResultPoint, false);
        this.f43621r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ViewfinderView_scankit_frameWidth, 0);
        this.f43622s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ViewfinderView_scankit_frameHeight, 0);
        this.f43623t = a.b(typedArrayObtainStyledAttributes.getInt(R.styleable.ViewfinderView_scankit_laserStyle, a.LINE.f43634e));
        this.f43624u = typedArrayObtainStyledAttributes.getInt(R.styleable.ViewfinderView_scankit_gridColumn, 20);
        this.f43625v = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.ViewfinderView_scankit_gridHeight, TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics()));
        this.F = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ViewfinderView_scankit_line_anim, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f43604a = new Paint(1);
        this.f43605b = new TextPaint(1);
        this.f43627x = a(context, 136);
        this.f43620q = getDisplayMetrics().heightPixels;
        this.f43619p = getDisplayMetrics().widthPixels;
    }

    public ViewfinderView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f43616m = 0;
        this.f43617n = 0;
        this.f43626w = new Rect();
        this.f43629z = new Paint();
        this.A = new int[]{Color.parseColor("#FFFFFFFF"), Color.parseColor("#72FFFFFF"), Color.parseColor("#58FFFFFF"), Color.parseColor("#40FFFFFF"), Color.parseColor("#28FFFFFF"), Color.parseColor("#13FFFFFF"), Color.parseColor("#00FFFFFF")};
        this.B = new float[]{0.0f, 0.5f, 0.6f, 0.7f, 0.8f, 0.9f, 1.0f};
        this.D = true;
        this.F = true;
        a(context, attributeSet);
    }

    private void a(Canvas canvas, boolean z6) {
        this.f43604a.setStyle(Paint.Style.FILL);
        this.f43604a.setColor(this.f43608e);
        if (!BinderC0661r.f44644b && !z6) {
            Rect rect = this.f43626w;
            rect.left = 0;
            int i7 = this.f43616m;
            rect.top = i7;
            rect.bottom = i7 + this.f43627x;
            rect.right = this.f43619p;
        } else {
            Rect rect2 = this.f43626w;
            int i8 = this.f43619p / 2;
            rect2.left = i8 - 540;
            int i9 = this.f43616m;
            rect2.top = i9;
            rect2.bottom = i9 + this.f43627x;
            rect2.right = i8 + 540;
        }
        int i10 = this.f43619p / 2;
        float f7 = i10;
        float f8 = this.f43626w.bottom + 500;
        this.f43604a.setShader(new RadialGradient(f7, f8, 690, this.A, this.B, Shader.TileMode.CLAMP));
        this.f43604a.setStrokeWidth(10.0f);
        Rect rect3 = this.f43626w;
        float f9 = rect3.left;
        float f10 = rect3.bottom;
        canvas.drawLine(f9, f10, rect3.right, f10, this.f43604a);
        canvas.clipRect(this.f43626w);
        canvas.drawCircle(f7, f8, i10 + 200, this.f43604a);
    }

    public void a() {
        if (BinderC0661r.f44644b) {
            this.f43617n = this.f43620q;
        } else {
            this.f43617n = this.f43620q - a(getContext(), 139);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.f43617n - this.f43627x);
        this.f43628y = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(3000L);
        this.f43628y.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f43628y.setRepeatMode(1);
        this.f43628y.setRepeatCount(-1);
        this.f43628y.addUpdateListener(new G(this));
        this.f43628y.start();
    }

    public void a(Rect rect, boolean z6, Point point) {
        this.D = z6;
        this.E = point;
        if (this.C == null) {
            this.C = rect;
            invalidate();
        }
    }

    public static int a(Context context, int i7) {
        return (int) ((i7 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void a(Canvas canvas) {
        Point point;
        int i7;
        int i8;
        int i9;
        if (this.C == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.D) {
            Point point2 = this.E;
            point = new Point(point2.y, point2.x);
        } else {
            Point point3 = this.E;
            point = new Point(point3.x, point3.y);
        }
        int i10 = point.x;
        float f7 = width / i10;
        int i11 = point.y;
        float f8 = height / i11;
        int i12 = (int) (((double) i11) * 0.1d);
        int i13 = (int) ((((double) i10) * 0.15d) / 2.0d);
        RectF rectF = new RectF();
        if (this.D) {
            if (f7 > f8) {
                i8 = (int) (point.y * f7);
                canvas.translate(0.0f, (height / 2) - (i8 / 2));
                i9 = width;
            } else {
                i7 = (int) (point.x * f8);
                canvas.translate((width / 2) - (i7 / 2), 0.0f);
                i9 = i7;
                i8 = height;
            }
        } else if (f7 > f8) {
            i8 = (int) (point.y * f7);
            canvas.translate(0.0f, (height / 2) - (i8 / 2));
            i9 = width;
        } else {
            i7 = (int) (point.x * f8);
            canvas.translate((width / 2) - (i7 / 2), 0.0f);
            i9 = i7;
            i8 = height;
        }
        Rect rect = this.C;
        float f9 = rect.left + i13;
        float f10 = point.x;
        float f11 = (rect.right + i13) / f10;
        float f12 = rect.top + i12;
        float f13 = point.y;
        float f14 = f12 / f13;
        float f15 = (rect.bottom + i12) / f13;
        float f16 = i9;
        float f17 = (f9 / f10) * f16;
        rectF.left = f17;
        float f18 = f11 * f16;
        rectF.right = f18;
        float f19 = i8;
        float f20 = f14 * f19;
        rectF.top = f20;
        float f21 = f15 * f19;
        rectF.bottom = f21;
        float f22 = (f17 + f18) / 2.0f;
        float f23 = (f20 + f21) / 2.0f;
        this.f43629z.setStyle(Paint.Style.FILL);
        this.f43629z.setColor(-1);
        canvas.drawCircle(f22, f23, ((int) (((double) (getDisplayMetrics().density * 24.0f)) + 0.5d)) / 2, this.f43629z);
        this.f43629z.setColor(Color.parseColor("#007DFF"));
        canvas.drawCircle(f22, f23, ((int) (((double) (getDisplayMetrics().density * 22.0f)) + 0.5d)) / 2, this.f43629z);
        if (this.D) {
            if (f7 > f8) {
                canvas.translate(0.0f, (i8 / 2) - (height / 2));
                return;
            } else {
                canvas.translate((i9 / 2) - (width / 2), 0.0f);
                return;
            }
        }
        if (f7 > f8) {
            canvas.translate(0.0f, (i8 / 2) - (height / 2));
        } else {
            canvas.translate((i9 / 2) - (width / 2), 0.0f);
        }
    }
}
