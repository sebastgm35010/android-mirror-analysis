package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.maps.model.PinConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PinConfig f7019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fd f7020b = new fd();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private be f7021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Canvas f7022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f7023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f7024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f7025g;

    public u(PinConfig pinConfig) {
        this.f7019a = pinConfig;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.x
    public final Bitmap a(@NonNull be beVar) {
        this.f7021c = beVar;
        float fMax = Math.max(20, Math.min(640, beVar.m().densityDpi)) / 160.0f;
        this.f7025g = fMax;
        this.f7023e = Bitmap.createBitmap(Math.round(26.0f * fMax), Math.round(fMax * 37.0f), Bitmap.Config.ARGB_8888);
        this.f7024f = new Paint(1);
        this.f7022d = new Canvas(this.f7023e);
        this.f7024f.setColor(this.f7019a.getBorderColor());
        this.f7022d.drawPath(fd.a("M13 0C5.8175 0 0 5.77328 0 12.9181C0 20.5733 5.59 23.444 9.55499 30.0784C12.09 34.3207 11.3425 37 13 37C14.7225 37 13.975 34.2569 16.445 30.1422C20.085 23.8586 26 20.6052 26 12.9181C26 5.77328 20.1825 0 13 0Z", this.f7025g), this.f7024f);
        this.f7024f.setColor(this.f7019a.getBackgroundColor());
        this.f7022d.drawPath(fd.a("M13.0167 35C12.7836 35 12.7171 34.9346 12.3176 33.725C11.9848 32.6789 11.4854 31.0769 10.1873 29.1154C8.92233 27.1866 7.59085 25.6173 6.32594 24.1135C3.36339 20.5174 1 17.7057 1 12.6385C1.03329 6.19808 6.39251 1 13.0167 1C19.6408 1 25 6.23078 25 12.6385C25 17.7057 22.6699 20.55 19.6741 24.1462C18.4425 25.65 17.1443 27.2193 15.8793 29.1154C14.6144 31.0442 14.0818 32.6135 13.749 33.6596C13.3495 34.9346 13.2497 35 13.0167 35Z", this.f7025g), this.f7024f);
        PinConfig.Glyph glyph = this.f7019a.getGlyph();
        if (glyph.getBitmapDescriptor() != null) {
            z zVar = new z(this.f7021c);
            x xVar = (x) com.google.android.libraries.navigation.internal.lg.n.a(glyph.getBitmapDescriptor().f3454a);
            zVar.b(xVar);
            Bitmap bitmapA = zVar.a(xVar);
            this.f7022d.drawBitmap(bitmapA, (Rect) null, new RectF((this.f7025g * 13.0f) - (bitmapA.getWidth() / 2.0f), (this.f7025g * 13.0f) - (bitmapA.getHeight() / 2.0f), (this.f7025g * 13.0f) + (bitmapA.getWidth() / 2.0f), (this.f7025g * 13.0f) + (bitmapA.getHeight() / 2.0f)), (Paint) null);
        } else if (glyph.getText() != null) {
            String text = glyph.getText();
            this.f7024f.setColor(glyph.getTextColor());
            this.f7024f.setTextSize(this.f7025g * 12.0f);
            this.f7022d.drawText(text, Math.round((this.f7025g * 13.0f) - (this.f7024f.measureText(text) / 2.0f)), Math.round((this.f7025g * 13.0f) - ((this.f7024f.descent() + this.f7024f.ascent()) / 2.0f)), this.f7024f);
        } else {
            this.f7024f.setColor(this.f7019a.getGlyph().getGlyphColor());
            Canvas canvas = this.f7022d;
            float f7 = this.f7025g;
            float f8 = 13.0f * f7;
            canvas.drawCircle(f8, f8, f7 * 5.0f, this.f7024f);
        }
        return this.f7023e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        PinConfig pinConfig = ((u) obj).f7019a;
        return this.f7019a.getBackgroundColor() == pinConfig.getBackgroundColor() && this.f7019a.getBorderColor() == pinConfig.getBorderColor() && this.f7019a.getGlyph().equals(pinConfig.getGlyph());
    }

    public final int hashCode() {
        PinConfig.Glyph glyph = this.f7019a.getGlyph();
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7019a.getBackgroundColor()), Integer.valueOf(this.f7019a.getBorderColor()), glyph.getBitmapDescriptor(), glyph.getText(), Integer.valueOf(glyph.getGlyphColor())});
    }

    public final String toString() {
        PinConfig.Glyph glyph = this.f7019a.getGlyph();
        com.google.android.libraries.navigation.internal.aad.aj ajVarC = com.google.android.libraries.navigation.internal.aad.aj.f(this).c(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, this.f7019a.getBackgroundColor()).c("borderColor", this.f7019a.getBorderColor());
        ajVarC.g("glyphBitmapDescriptor", glyph.getBitmapDescriptor());
        ajVarC.g("glyphText", glyph.getText());
        return ajVarC.c("glyphColor", glyph.getGlyphColor()).toString();
    }
}
