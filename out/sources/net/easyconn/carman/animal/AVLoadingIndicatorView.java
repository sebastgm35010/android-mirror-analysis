package net.easyconn.carman.animal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class AVLoadingIndicatorView extends View {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final j1.a f53879r0 = new j1.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f53880b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f53881f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f53882g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f53883h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Runnable f53884i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Runnable f53885j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    int f53886k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    int f53887l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    int f53888m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f53889n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private j1.b f53890o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f53891p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f53892q0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AVLoadingIndicatorView.this.f53881f0 = false;
            AVLoadingIndicatorView.this.f53880b = -1L;
            AVLoadingIndicatorView.this.setVisibility(8);
            L.d("AVLoadingIndicatorView", "mDelayedHide: setVisibility(View.GONE)");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AVLoadingIndicatorView.this.f53882g0 = false;
            if (AVLoadingIndicatorView.this.f53883h0) {
                return;
            }
            AVLoadingIndicatorView.this.f53880b = System.currentTimeMillis();
            AVLoadingIndicatorView.this.setVisibility(0);
            L.d("AVLoadingIndicatorView", "mDelayedShow: setVisibility(View.VISIBLE)");
        }
    }

    public AVLoadingIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f53880b = -1L;
        this.f53881f0 = false;
        this.f53882g0 = false;
        this.f53883h0 = false;
        this.f53884i0 = new a();
        this.f53885j0 = new b();
        g(context, attributeSet, 0, R.style.AVLoadingIndicatorView);
    }

    private void g(Context context, AttributeSet attributeSet, int i7, int i8) {
        this.f53886k0 = 100;
        this.f53887l0 = 200;
        this.f53888m0 = 100;
        this.f53889n0 = 200;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AVLoadingIndicatorView, i7, i8);
        this.f53886k0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AVLoadingIndicatorView_minWidth, this.f53886k0);
        this.f53887l0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AVLoadingIndicatorView_maxWidth, this.f53887l0);
        this.f53888m0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AVLoadingIndicatorView_minHeight, this.f53888m0);
        this.f53889n0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AVLoadingIndicatorView_maxHeight, this.f53889n0);
        typedArrayObtainStyledAttributes.getString(R.styleable.AVLoadingIndicatorView_indicatorName);
        this.f53891p0 = typedArrayObtainStyledAttributes.getColor(R.styleable.AVLoadingIndicatorView_indicatorColor, -1);
        L.d("AVLoadingIndicatorView", "mMinWidth:" + this.f53886k0);
        if (this.f53890o0 == null) {
            setIndicator(f53879r0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void h() {
        removeCallbacks(this.f53884i0);
        removeCallbacks(this.f53885j0);
    }

    private void l(int i7, int i8) {
        int i9;
        int paddingRight = i7 - (getPaddingRight() + getPaddingLeft());
        int paddingTop = i8 - (getPaddingTop() + getPaddingBottom());
        j1.b bVar = this.f53890o0;
        if (bVar != null) {
            float intrinsicWidth = bVar.getIntrinsicWidth() / this.f53890o0.getIntrinsicHeight();
            float f7 = paddingRight;
            float f8 = paddingTop;
            float f9 = f7 / f8;
            int i10 = 0;
            if (intrinsicWidth == f9) {
                i9 = 0;
            } else if (f9 > intrinsicWidth) {
                int i11 = (int) (f8 * intrinsicWidth);
                int i12 = (paddingRight - i11) / 2;
                i10 = i12;
                paddingRight = i11 + i12;
                i9 = 0;
            } else {
                int i13 = (int) (f7 * (1.0f / intrinsicWidth));
                int i14 = (paddingTop - i13) / 2;
                int i15 = i13 + i14;
                i9 = i14;
                paddingTop = i15;
            }
            this.f53890o0.setBounds(i10, i9, paddingRight, paddingTop);
        }
    }

    private void m() {
        int[] drawableState = getDrawableState();
        j1.b bVar = this.f53890o0;
        if (bVar == null || !bVar.isStateful()) {
            return;
        }
        this.f53890o0.setState(drawableState);
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f7, float f8) {
        super.drawableHotspotChanged(f7, f8);
        j1.b bVar = this.f53890o0;
        if (bVar != null) {
            bVar.setHotspot(f7, f8);
        }
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m();
    }

    void e(Canvas canvas) {
        j1.b bVar = this.f53890o0;
        if (bVar != null) {
            int iSave = canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            bVar.draw(canvas);
            canvas.restoreToCount(iSave);
            if (this.f53892q0) {
                bVar.start();
                this.f53892q0 = false;
            }
        }
    }

    public void f() {
        this.f53883h0 = true;
        removeCallbacks(this.f53885j0);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f53880b;
        L.d("AVLoadingIndicatorView", "hide: diff=" + jCurrentTimeMillis);
        if (jCurrentTimeMillis >= 500 || this.f53880b == -1) {
            setVisibility(8);
            L.d("AVLoadingIndicatorView", "hide: setVisibility(View.GONE)");
        } else {
            if (this.f53881f0) {
                return;
            }
            postDelayed(this.f53884i0, 500 - jCurrentTimeMillis);
            this.f53881f0 = true;
        }
    }

    public j1.b getIndicator() {
        return this.f53890o0;
    }

    public void i() {
        this.f53880b = -1L;
        this.f53883h0 = false;
        removeCallbacks(this.f53884i0);
        L.d("AVLoadingIndicatorView", "show: mPostedShow=" + this.f53882g0);
        setVisibility(0);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (!verifyDrawable(drawable)) {
            super.invalidateDrawable(drawable);
            return;
        }
        Rect bounds = drawable.getBounds();
        int scrollX = getScrollX() + getPaddingLeft();
        int scrollY = getScrollY() + getPaddingTop();
        invalidate(bounds.left + scrollX, bounds.top + scrollY, bounds.right + scrollX, bounds.bottom + scrollY);
    }

    void j() {
        if (getVisibility() != 0) {
            return;
        }
        if (this.f53890o0 instanceof Animatable) {
            this.f53892q0 = true;
        }
        postInvalidate();
    }

    void k() {
        j1.b bVar = this.f53890o0;
        if (bVar instanceof Animatable) {
            bVar.stop();
            this.f53892q0 = false;
        }
        postInvalidate();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j();
        h();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        k();
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e(canvas);
    }

    @Override // android.view.View
    protected synchronized void onMeasure(int i7, int i8) {
        int iMax;
        int iMax2;
        try {
            j1.b bVar = this.f53890o0;
            if (bVar != null) {
                iMax2 = Math.max(this.f53886k0, Math.min(this.f53887l0, bVar.getIntrinsicWidth()));
                iMax = Math.max(this.f53888m0, Math.min(this.f53889n0, bVar.getIntrinsicHeight()));
            } else {
                iMax = 0;
                iMax2 = 0;
            }
            m();
            setMeasuredDimension(View.resolveSizeAndState(iMax2 + getPaddingLeft() + getPaddingRight(), i7, 0), View.resolveSizeAndState(iMax + getPaddingTop() + getPaddingBottom(), i8, 0));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        l(i7, i8);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 == 8 || i7 == 4) {
            k();
        } else {
            j();
        }
    }

    public void setIndicator(j1.b bVar) {
        j1.b bVar2 = this.f53890o0;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.setCallback(null);
                unscheduleDrawable(this.f53890o0);
            }
            this.f53890o0 = bVar;
            setIndicatorColor(this.f53891p0);
            if (bVar != null) {
                bVar.setCallback(this);
            }
            postInvalidate();
        }
    }

    public void setIndicatorColor(int i7) {
        this.f53891p0 = i7;
        this.f53890o0.i(i7);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        if (getVisibility() != i7) {
            super.setVisibility(i7);
            if (i7 == 8 || i7 == 4) {
                k();
            } else {
                j();
            }
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f53890o0 || super.verifyDrawable(drawable);
    }

    public void setIndicator(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (!str.contains(FileUtils.FILE_EXTENSION_SEPARATOR)) {
            sb.append(getClass().getPackage().getName());
            sb.append(".indicators");
            sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        }
        sb.append(str);
        try {
            setIndicator((j1.b) Class.forName(sb.toString()).newInstance());
        } catch (ClassNotFoundException unused) {
            Log.e("AVLoadingIndicatorView", "Didn't find your class , check the name again !");
        } catch (IllegalAccessException e7) {
            e7.printStackTrace();
        } catch (InstantiationException e8) {
            e8.printStackTrace();
        }
    }

    public AVLoadingIndicatorView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f53880b = -1L;
        this.f53881f0 = false;
        this.f53882g0 = false;
        this.f53883h0 = false;
        this.f53884i0 = new a();
        this.f53885j0 = new b();
        g(context, attributeSet, i7, R.style.AVLoadingIndicatorView);
    }
}
