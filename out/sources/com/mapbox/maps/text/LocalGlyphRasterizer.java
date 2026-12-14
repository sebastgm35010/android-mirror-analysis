package com.mapbox.maps.text;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes6.dex */
@Keep
class LocalGlyphRasterizer {

    @NonNull
    private final Canvas canvas;

    @NonNull
    private final FontMetrics fontMetrics;

    @NonNull
    private final GlyphMetrics glyphMetrics;

    @NonNull
    private final Paint paint;

    @NonNull
    private boolean useSystemFont;

    @NonNull
    private final float sdfScale = 2.0f;
    private final int borderSize = Math.round(6.0f);

    @NonNull
    private final Rect bounds = new Rect();

    @Keep
    private class FontMetrics {
        float ascender;
        float descender;
        int fontID;

        private FontMetrics() {
        }
    }

    @Keep
    private class GlyphMetrics {
        float advance;
        float ascender;
        float descender;
        Bitmap glyphBitmap;
        float height;
        float left;

        /* JADX INFO: renamed from: top, reason: collision with root package name */
        float f45180top;
        float width;

        private GlyphMetrics() {
        }
    }

    LocalGlyphRasterizer() {
        this.glyphMetrics = new GlyphMetrics();
        this.fontMetrics = new FontMetrics();
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        paint.setTextSize(48.0f);
        this.canvas = new Canvas();
        this.useSystemFont = false;
    }

    @WorkerThread
    protected FontMetrics getFontMetrics(String str, boolean z6) {
        if (this.useSystemFont) {
            this.paint.setTypeface(z6 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        } else {
            this.paint.setTypeface(Typeface.create(str, z6 ? 1 : 0));
        }
        Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
        this.fontMetrics.ascender = Math.abs(fontMetrics.top) / 2.0f;
        this.fontMetrics.descender = Math.abs(fontMetrics.bottom) / 2.0f;
        this.fontMetrics.fontID = this.paint.getTypeface().hashCode();
        return this.fontMetrics;
    }

    @WorkerThread
    protected GlyphMetrics getGlyphMetrics(char c7) {
        String strValueOf = String.valueOf(c7);
        this.paint.getTextBounds(strValueOf, 0, 1, this.bounds);
        GlyphMetrics glyphMetrics = this.glyphMetrics;
        Rect rect = this.bounds;
        glyphMetrics.left = rect.left / 2.0f;
        glyphMetrics.width = rect.width() / 2.0f;
        this.glyphMetrics.height = this.bounds.height() / 2.0f;
        this.glyphMetrics.f45180top = Math.abs(this.bounds.top) / 2.0f;
        this.glyphMetrics.advance = this.paint.measureText(strValueOf, 0, 1) / 2.0f;
        if (this.bounds.width() > 0 && this.bounds.height() > 0) {
            this.glyphMetrics.glyphBitmap = Bitmap.createBitmap(this.bounds.width() + (this.borderSize * 2), this.bounds.height() + (this.borderSize * 2), Bitmap.Config.ARGB_8888);
            this.canvas.setBitmap(this.glyphMetrics.glyphBitmap);
            int i7 = this.borderSize;
            Rect rect2 = this.bounds;
            float f7 = i7 - rect2.left;
            float f8 = i7 - rect2.top;
            this.canvas.drawColor(-1);
            this.canvas.drawText(strValueOf, f7, f8, this.paint);
        }
        return this.glyphMetrics;
    }

    void useSystemFont() {
        this.useSystemFont = true;
    }
}
