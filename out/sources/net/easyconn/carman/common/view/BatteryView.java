package net.easyconn.carman.common.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.internal.view.SupportMenu;
import l2.h0;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class BatteryView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f55079b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f55080f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f55081g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f55082h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f55083i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f55084j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f55085k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f55086l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f55087m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f55088n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private float f55089o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Bitmap f55090p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Rect f55091q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Rect f55092r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private RectF f55093s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private float[] f55094t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Paint f55095u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private Paint f55096v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private Path f55097w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private b f55098x0;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f55099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BatteryView f55100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private BroadcastReceiver f55101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f55102d;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if ("android.intent.action.BATTERY_CHANGED".equalsIgnoreCase(intent.getAction())) {
                    b.this.a(intent.getIntExtra(HttpConstants.LEVEL, 0), intent.getIntExtra("scale", 100));
                    int intExtra = intent.getIntExtra("status", -1);
                    b.this.b(intExtra == 2 || intExtra == 5);
                }
            }
        }

        void a(float f7, float f8) {
            if (f7 < 0.0f) {
                return;
            }
            this.f55100b.setPower((int) ((f7 * 100.0f) / f8));
        }

        void b(boolean z6) {
            this.f55100b.setCharging(z6);
        }

        synchronized void c() {
            try {
                if (!this.f55102d) {
                    if (this.f55101c == null) {
                        a aVar = new a();
                        this.f55101c = aVar;
                        this.f55099a.registerReceiver(aVar, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    }
                    this.f55102d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized void d() {
            if (this.f55102d) {
                BroadcastReceiver broadcastReceiver = this.f55101c;
                if (broadcastReceiver != null) {
                    try {
                        this.f55099a.unregisterReceiver(broadcastReceiver);
                    } catch (Exception e7) {
                        L.e("BatteryView", "e = " + e7);
                    }
                    this.f55101c = null;
                }
                this.f55102d = false;
            }
        }

        private b(Context context, BatteryView batteryView) {
            this.f55099a = context;
            this.f55100b = batteryView;
        }
    }

    public BatteryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Canvas canvas) {
        this.f55096v0.setStyle(Paint.Style.STROKE);
        this.f55096v0.setStrokeWidth(this.f55082h0);
        this.f55096v0.setColor(h0.f53277a <= 19 ? SupportMenu.CATEGORY_MASK : this.f55087m0);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float f7 = this.f55080f0 + paddingLeft;
        float f8 = this.f55081g0 + paddingTop;
        float f9 = this.f55082h0 / 2.0f;
        float f10 = this.f55086l0;
        canvas.drawRoundRect(paddingLeft + f9, paddingTop + f9, f7 - f9, f8 - f9, f10, f10, this.f55096v0);
        Paint paint = this.f55096v0;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        RectF rectF = this.f55093s0;
        rectF.left = f7;
        float f11 = this.f55081g0;
        float f12 = this.f55085k0;
        float f13 = ((f11 - f12) / 2.0f) + paddingTop;
        rectF.top = f13;
        rectF.right = (this.f55084j0 / 2.0f) + f7;
        rectF.bottom = f13 + f12;
        this.f55097w0.reset();
        this.f55097w0.addRoundRect(this.f55093s0, this.f55094t0, Path.Direction.CW);
        canvas.drawPath(this.f55097w0, this.f55096v0);
        this.f55096v0.setStyle(style);
        float f14 = this.f55082h0;
        float f15 = this.f55083i0;
        float f16 = paddingLeft + f14 + f15;
        float f17 = this.f55086l0;
        canvas.drawRoundRect(f16, paddingTop + f14 + f15, f16 + ((int) ((((f7 - f14) - f15) - f16) * (h0.f53277a / 100.0f))), (f8 - f14) - f15, f17, f17, this.f55096v0);
        if (h0.f53278b) {
            canvas.drawBitmap(this.f55090p0, this.f55091q0, this.f55092r0, (Paint) null);
        }
    }

    private void b(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f55098x0.c();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f55098x0.d();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f55088n0 == 0) {
            a(canvas);
        } else {
            b(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        float paddingLeft;
        int paddingRight;
        float f7;
        float paddingTop;
        int paddingBottom;
        float f8;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode == 1073741824) {
            f7 = size;
        } else {
            if (this.f55088n0 == 0) {
                paddingLeft = getPaddingLeft() + this.f55080f0 + this.f55084j0;
                paddingRight = getPaddingRight();
            } else {
                paddingLeft = getPaddingLeft() + this.f55080f0;
                paddingRight = getPaddingRight();
            }
            f7 = paddingLeft + paddingRight;
        }
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        if (mode2 == 1073741824) {
            f8 = size2;
        } else {
            if (this.f55088n0 == 0) {
                paddingTop = getPaddingTop() + this.f55081g0;
                paddingBottom = getPaddingBottom();
            } else {
                paddingTop = getPaddingTop() + this.f55081g0 + this.f55085k0;
                paddingBottom = getPaddingBottom();
            }
            f8 = paddingTop + paddingBottom;
        }
        setMeasuredDimension((int) f7, (int) f8);
    }

    public void setBatteryColor(@ColorInt int i7) {
        this.f55087m0 = i7;
        invalidate();
    }

    public void setCharging(boolean z6) {
        h0.f53278b = z6;
        invalidate();
    }

    public void setPower(int i7) {
        h0.f53277a = i7;
        if (i7 < 0) {
            h0.f53277a = 0;
        }
        invalidate();
    }

    public BatteryView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55089o0 = 50.0f;
        this.f55091q0 = new Rect();
        this.f55092r0 = new Rect();
        this.f55093s0 = new RectF();
        this.f55097w0 = new Path();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BatteryView);
        this.f55087m0 = typedArrayObtainStyledAttributes.getColor(R.styleable.BatteryView_batteryColor, -1);
        this.f55088n0 = typedArrayObtainStyledAttributes.getInt(R.styleable.BatteryView_orientation, 0);
        this.f55079b = typedArrayObtainStyledAttributes.getFloat(R.styleable.BatteryView_scale, 0.4f);
        this.f55080f0 = typedArrayObtainStyledAttributes.getDimension(R.styleable.BatteryView_bodyWidth, TypedValue.applyDimension(1, 50.0f, displayMetrics) * this.f55079b);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.BatteryView_bodyHeight, TypedValue.applyDimension(1, 30.0f, displayMetrics) * this.f55079b);
        this.f55081g0 = dimension;
        float fMax = Math.max(this.f55080f0, dimension);
        float fMin = Math.min(this.f55080f0, this.f55081g0);
        this.f55084j0 = 0.14f * fMax;
        this.f55086l0 = fMax * 0.05f;
        this.f55085k0 = 0.618f * fMin;
        float f7 = fMin * 0.1f;
        this.f55082h0 = f7;
        this.f55083i0 = f7;
        typedArrayObtainStyledAttributes.recycle();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), net.easyconn.carman.theme.dark.R.drawable.battery_levin);
        this.f55090p0 = bitmapDecodeResource;
        Rect rect = this.f55091q0;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmapDecodeResource.getWidth();
        this.f55091q0.bottom = this.f55090p0.getHeight();
        this.f55092r0.left = (int) ((this.f55080f0 - this.f55090p0.getWidth()) / 2.0f);
        Rect rect2 = this.f55092r0;
        rect2.top = (int) (this.f55082h0 + this.f55083i0);
        rect2.right = rect2.left + this.f55090p0.getWidth();
        this.f55092r0.bottom = (int) ((this.f55081g0 - this.f55082h0) - this.f55083i0);
        Paint paint = new Paint(1);
        this.f55095u0 = paint;
        paint.setColor(Color.argb(96, 255, 34, 34));
        this.f55095u0.setStyle(Paint.Style.FILL);
        this.f55096v0 = new Paint(1);
        float f8 = this.f55086l0 * 2.0f;
        this.f55094t0 = new float[]{0.0f, 0.0f, f8, f8, f8, f8, 0.0f, 0.0f};
        this.f55098x0 = new b(x.a(), this);
    }
}
