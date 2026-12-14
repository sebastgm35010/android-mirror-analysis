package com.google.android.apps.gmm.base.views.linear;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import com.google.android.libraries.navigation.internal.f.j;
import com.google.android.libraries.navigation.internal.yc.hu;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final class CircularMaskedLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f2313d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Paint f2314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f2315f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f2316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2318c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f2319g;

    static {
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        f2314e = paint;
        f2315f = new hu().c().f();
    }

    public CircularMaskedLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private final void a(int i7, int i8) {
        this.f2319g = new Rect(getPaddingLeft(), getPaddingTop(), i7 - getPaddingRight(), i8 - getPaddingBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getWidth() == 0) {
            getWidth();
            getHeight();
            return;
        }
        if (this.f2319g == null) {
            a(getWidth(), getHeight());
        }
        canvas.drawBitmap((Bitmap) f2315f.computeIfAbsent(Integer.valueOf(getWidth()), new Function() { // from class: com.google.android.apps.gmm.base.views.linear.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i7 = CircularMaskedLinearLayout.f2313d;
                int iIntValue = ((Integer) obj).intValue();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue, Bitmap.Config.ARGB_8888);
                Paint paint = new Paint(1);
                paint.setAlpha(255);
                float f7 = iIntValue;
                new Canvas(bitmapCreateBitmap).drawOval(new RectF(0.0f, 0.0f, f7, f7), paint);
                return bitmapCreateBitmap;
            }
        }), (Rect) null, this.f2319g, f2314e);
        if (this.f2317b != 0) {
            int width = getWidth();
            Bitmap bitmap = this.f2316a;
            if (bitmap == null || bitmap.getWidth() < width) {
                int i7 = this.f2317b;
                int i8 = this.f2318c;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(1);
                paint.setColor(i7);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(i8);
                int i9 = width - i8;
                float f7 = width / 2;
                canvas2.drawCircle(f7, f7, (float) (((double) (i9 / 2)) + 0.5d), paint);
                this.f2316a = bitmapCreateBitmap;
            }
            canvas.drawBitmap(this.f2316a, (Rect) null, this.f2319g, new Paint());
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        a(i7, i8);
    }

    public CircularMaskedLinearLayout(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        setLayerType(2, null);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, j.f24319k, i7, 0);
        this.f2317b = typedArrayObtainStyledAttributes.getColor(j.f24320l, 0);
        this.f2318c = getResources().getDimensionPixelSize(com.google.android.libraries.navigation.internal.f.c.f24225a);
        typedArrayObtainStyledAttributes.recycle();
    }
}
