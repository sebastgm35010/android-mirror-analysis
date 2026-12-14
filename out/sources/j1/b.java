package j1;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Rect f48414k0 = new Rect();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ArrayList f48416f0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f48419i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Paint f48420j0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f48415b = new HashMap();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f48417g0 = 255;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected Rect f48418h0 = f48414k0;

    public b() {
        Paint paint = new Paint();
        this.f48420j0 = paint;
        paint.setColor(-1);
        this.f48420j0.setStyle(Paint.Style.FILL);
        this.f48420j0.setAntiAlias(true);
    }

    private void c() {
        if (this.f48419i0) {
            return;
        }
        this.f48416f0 = g();
        this.f48419i0 = true;
    }

    private boolean f() {
        Iterator it = this.f48416f0.iterator();
        if (it.hasNext()) {
            return ((ValueAnimator) it.next()).isStarted();
        }
        return false;
    }

    private void l() {
        for (int i7 = 0; i7 < this.f48416f0.size(); i7++) {
            ValueAnimator valueAnimator = (ValueAnimator) this.f48416f0.get(i7);
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = (ValueAnimator.AnimatorUpdateListener) this.f48415b.get(valueAnimator);
            if (animatorUpdateListener != null) {
                valueAnimator.addUpdateListener(animatorUpdateListener);
            }
            valueAnimator.start();
        }
    }

    private void m() {
        ArrayList<ValueAnimator> arrayList = this.f48416f0;
        if (arrayList != null) {
            for (ValueAnimator valueAnimator : arrayList) {
                if (valueAnimator != null && valueAnimator.isStarted()) {
                    valueAnimator.removeAllUpdateListeners();
                    valueAnimator.end();
                }
            }
        }
    }

    public void a(ValueAnimator valueAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f48415b.put(valueAnimator, animatorUpdateListener);
    }

    public abstract void b(Canvas canvas, Paint paint);

    public int d() {
        return this.f48418h0.height();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b(canvas, this.f48420j0);
    }

    public int e() {
        return this.f48418h0.width();
    }

    public abstract ArrayList g();

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f48417g0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    public void h() {
        invalidateSelf();
    }

    public void i(int i7) {
        this.f48420j0.setColor(i7);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Iterator it = this.f48416f0.iterator();
        if (it.hasNext()) {
            return ((ValueAnimator) it.next()).isRunning();
        }
        return false;
    }

    public void j(int i7, int i8, int i9, int i10) {
        this.f48418h0 = new Rect(i7, i8, i9, i10);
    }

    public void k(Rect rect) {
        j(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        k(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f48417g0 = i7;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        c();
        if (this.f48416f0 == null || f()) {
            return;
        }
        l();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
