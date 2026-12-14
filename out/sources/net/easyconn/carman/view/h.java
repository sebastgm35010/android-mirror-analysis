package net.easyconn.carman.view;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;

/* JADX INFO: loaded from: classes8.dex */
public class h extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f58277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Matrix f58278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BitmapShader f58279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f58280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ShapeDrawable f58281e;

    public h(Bitmap bitmap, float f7) {
        this.f58277a = bitmap;
        Bitmap bitmap2 = this.f58277a;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f58279c = new BitmapShader(bitmap2, tileMode, tileMode);
        this.f58278b = new Matrix();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f7, f7, f7, f7, 0.0f, 0.0f, 0.0f, 0.0f}, null, null));
        this.f58281e = shapeDrawable;
        this.f58280d = shapeDrawable.getPaint();
        this.f58281e.getPaint().setShader(this.f58279c);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float fMax = Math.max((bounds.width() * 1.0f) / this.f58277a.getWidth(), (bounds.height() * 1.0f) / this.f58277a.getHeight());
        this.f58278b.setScale(fMax, fMax);
        this.f58279c.setLocalMatrix(this.f58278b);
        ShapeDrawable shapeDrawable = this.f58281e;
        if (shapeDrawable != null) {
            shapeDrawable.setBounds(bounds);
            this.f58281e.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f58277a.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f58277a.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f58280d.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f58280d.setColorFilter(colorFilter);
    }
}
