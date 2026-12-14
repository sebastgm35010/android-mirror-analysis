package com.huawei.hms.scankit.drawable;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.huawei.hms.scankit.R;
import com.huawei.hms.scankit.p.Qc;
import com.huawei.hms.scankit.p.Rc;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public class ScanDrawable extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f43834a = {13625597, 357325};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Interpolator f43835b = new a(0.4f, 0.0f, 0.4f, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Interpolator f43836c = new a(0.4f, 0.0f, 0.7f, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Interpolator f43837d = new a(0.25f, 0.0f, 0.4f, 1.0f);
    private AnimatorSet A;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ValueAnimator f43838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ValueAnimator f43839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f43840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f43841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f43842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ColorMatrix f43843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Matrix f43844k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Rect f43845l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Rect f43846m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f43847n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f43848o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f43849p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f43850q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f43851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f43852s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f43853t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f43854u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Qc f43855v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f43856w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f43857x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Bitmap f43858y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Bitmap f43859z;

    public ScanDrawable() {
        this.f43838e = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f43839f = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f43840g = new Matrix();
        this.f43841h = new Paint();
        this.f43842i = new Paint();
        this.f43843j = new ColorMatrix();
        this.f43844k = new Matrix();
        this.f43845l = new Rect();
        this.f43846m = new Rect();
        this.f43847n = new Rect();
        this.f43848o = new Rect();
        this.f43851r = 0.5f;
        this.f43852s = false;
        this.f43853t = 0.0f;
        this.f43857x = true;
        this.A = new AnimatorSet();
        d();
    }

    private void e() {
        this.f43838e.setInterpolator(new LinearInterpolator());
        this.f43838e.setRepeatMode(2);
        this.f43838e.setRepeatCount(-1);
        this.f43838e.setDuration(500L);
        this.f43838e.setStartDelay(200L);
        this.f43838e.addListener(new d(this));
    }

    private void f() {
        this.f43839f.setDuration(2000L);
        this.f43839f.setInterpolator(new LinearInterpolator());
        this.f43839f.setRepeatCount(-1);
        this.f43839f.setRepeatMode(2);
        this.f43839f.addUpdateListener(new b(this));
        this.f43839f.addListener(new c(this));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!isRunning() || canvas == null) {
            Log.w("ScanDrawable", "animator is not running or canvas is null.");
            return;
        }
        if (this.f43852s) {
            int i7 = this.f43854u;
            this.f43846m.set(0, i7, getBounds().right, ((int) (this.f43850q * this.f43853t * 0.5f)) + i7);
            int i8 = this.f43854u;
            this.f43847n.set(0, i8, getBounds().right, ((int) (this.f43850q * this.f43853t)) + i8);
        } else {
            int i9 = this.f43854u;
            this.f43846m.set(0, i9, getBounds().right, i9 - ((int) ((this.f43850q * this.f43853t) * 0.5f)));
            int i10 = this.f43854u;
            this.f43847n.set(0, i10, getBounds().right, i10 - ((int) (this.f43850q * this.f43853t)));
        }
        a(canvas, this.f43847n);
        b(canvas);
        a(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (resources == null || xmlPullParser == null || attributeSet == null) {
            Log.e("ScanDrawable", "resources, xmlPullParser or attributeSet is null when inflating drawable");
        } else {
            a(resources);
            super.inflate(resources, xmlPullParser, attributeSet, theme);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (rect == null) {
            Log.e("ScanDrawable", "on bounds change: bounds is null!");
        } else {
            super.onBoundsChange(rect);
            a(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isRunning()) {
            Log.i("ScanDrawable", "start failed, animator is running");
            return;
        }
        this.f43852s = false;
        this.f43857x = true;
        a(getBounds());
        this.A.start();
        Log.i("ScanDrawable", "start scan animator success");
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (!isRunning()) {
            Log.i("ScanDrawable", "stop failed, animator is not running");
            return;
        }
        this.A.end();
        this.f43855v = null;
        Log.i("ScanDrawable", "stop scan animator success");
    }

    private void d() {
        f();
        e();
        AnimatorSet animatorSet = new AnimatorSet();
        this.A = animatorSet;
        animatorSet.playTogether(this.f43839f, this.f43838e);
    }

    private void b(Canvas canvas) {
        Qc qc = this.f43855v;
        if (qc == null) {
            Log.e("ScanDrawable", "drawParticle failed, mParticle is null");
        } else {
            qc.a(canvas, this.f43846m);
        }
    }

    private void a(Resources resources) {
        if (resources == null) {
            Log.e("ScanDrawable", "resources is null when init drawable");
            return;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.scankit_scan_light);
        this.f43859z = Bitmap.createBitmap(bitmapDecodeResource.getWidth() * 2, bitmapDecodeResource.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setBitmap(this.f43859z);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.MIRROR;
        paint.setShader(new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        canvas.drawRect(0.0f, 0.0f, bitmapDecodeResource.getWidth() * 2, bitmapDecodeResource.getHeight() * 2, paint);
        this.f43858y = BitmapFactory.decodeResource(resources, R.drawable.scankit_scan_tail);
        this.f43856w = resources.getDisplayMetrics().density;
    }

    private void a(Rect rect) {
        if (rect.height() == 0) {
            Log.d("ScanDrawable", "initBounds bounds is null");
            return;
        }
        this.f43848o.set(rect);
        this.f43848o.inset(0, (int) (rect.height() * 0.1f));
        this.f43849p = (int) (rect.height() * 0.18f);
        this.f43850q = (int) (rect.height() * 0.36f);
        Rect rect2 = new Rect(rect);
        rect2.inset((int) (rect.width() * 0.2f), 0);
        float f7 = this.f43856w;
        int iWidth = (int) ((f7 != 0.0f ? 0.001f / (f7 * f7) : 0.001f) * rect2.width() * rect2.height());
        this.f43855v = new Qc(new Rc(iWidth, 500L).a(0.33f, 1.0f).a(0, -1, 0L, 100L, new LinearInterpolator()).a(-1, 0, 400L, 500L, new LinearInterpolator()), rect2, iWidth, this.f43856w * 2.0f, f43834a);
    }

    public ScanDrawable(Resources resources) {
        this();
        a(resources);
    }

    private void a(Canvas canvas, Rect rect) {
        Bitmap bitmap = this.f43858y;
        if (bitmap != null && bitmap.getWidth() != 0 && this.f43858y.getHeight() != 0) {
            this.f43840g.setScale(rect.width() / this.f43858y.getWidth(), rect.height() / this.f43858y.getHeight());
            this.f43840g.postTranslate(rect.left, rect.top);
            canvas.drawBitmap(this.f43858y, this.f43840g, this.f43841h);
            this.f43840g.reset();
            return;
        }
        Log.e("ScanDrawable", "dawTail failed, input bitmap is null");
    }

    private void a(Canvas canvas) {
        Bitmap bitmap = this.f43859z;
        if (bitmap != null && bitmap.getWidth() != 0 && this.f43859z.getHeight() != 0) {
            float fFloatValue = (this.f43853t * 0.5f) + (((Float) this.f43838e.getAnimatedValue()).floatValue() * this.f43851r);
            float f7 = (1.5f - fFloatValue) * 0.05f;
            float f8 = f7 + 1.0f;
            this.f43843j.set(new float[]{1.0f, f7, f7, f7, 0.0f, f7, f8, f7, f7, 0.0f, f7, f7, f8, f7, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
            this.f43842i.setColorFilter(new ColorMatrixColorFilter(this.f43843j));
            int i7 = (int) (this.f43849p * ((fFloatValue * 0.2f) + 0.4f));
            if (this.f43852s) {
                int i8 = this.f43854u;
                this.f43845l.set(0, i8 + i7, getBounds().right, i8 - i7);
            } else {
                int i9 = this.f43854u;
                this.f43845l.set(0, i9 - i7, getBounds().right, i9 + i7);
            }
            this.f43844k.setScale(this.f43845l.width() / this.f43859z.getWidth(), this.f43845l.height() / this.f43859z.getHeight());
            Matrix matrix = this.f43844k;
            Rect rect = this.f43845l;
            matrix.postTranslate(rect.left, rect.top);
            canvas.drawBitmap(this.f43859z, this.f43844k, this.f43842i);
            this.f43844k.reset();
            return;
        }
        Log.e("ScanDrawable", "drawLight failed, light bitmap is null");
    }
}
