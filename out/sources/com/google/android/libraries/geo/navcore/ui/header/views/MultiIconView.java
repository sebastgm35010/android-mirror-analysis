package com.google.android.libraries.geo.navcore.ui.header.views;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MultiIconView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f5417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f5419c;

    public MultiIconView(Context context) {
        super(context);
        this.f5419c = new ArrayList();
    }

    private static int a(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i7);
        int mode = View.MeasureSpec.getMode(i7);
        if (mode == 0) {
            size = ViewCompat.MEASURED_SIZE_MASK;
        }
        if (size <= i8 || mode == 1073741824) {
            return size >= i8 ? size : 16777216 | size;
        }
        return i8;
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        if (this.f5419c.isEmpty()) {
            return;
        }
        canvas.translate(this.f5417a, this.f5418b);
        int size = this.f5419c.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            canvas.save();
            g gVar = (g) this.f5419c.get(size);
            canvas.translate(gVar.f5482c, gVar.f5483d);
            if (gVar.f5484e) {
                canvas.scale(-1.0f, 1.0f);
            }
            canvas.translate(-gVar.f5481b, -gVar.f5480a.getIntrinsicHeight());
            gVar.f5480a.setColorFilter(gVar.f5485f);
            gVar.f5480a.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i7, int i8) {
        int i9;
        int i10;
        if (this.f5419c.isEmpty()) {
            setMeasuredDimension(a(i7, 0), a(i8, 0));
            return;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MIN_VALUE;
        for (g gVar : this.f5419c) {
            int intrinsicWidth = gVar.f5480a.getIntrinsicWidth();
            int intrinsicHeight = gVar.f5480a.getIntrinsicHeight();
            int i15 = gVar.f5482c;
            if (gVar.f5484e) {
                i9 = i15 + gVar.f5481b;
                i10 = i9 - intrinsicWidth;
            } else {
                int i16 = i15 - gVar.f5481b;
                i9 = intrinsicWidth + i16;
                i10 = i16;
            }
            if (i10 < i12) {
                i12 = i10;
            }
            if (i9 > i11) {
                i11 = i9;
            }
            int i17 = gVar.f5483d;
            int i18 = i17 - intrinsicHeight;
            if (i18 < i13) {
                i13 = i18;
            }
            if (i17 > i14) {
                i14 = i17;
            }
        }
        int paddingLeft = i12 - getPaddingLeft();
        int paddingRight = i11 + getPaddingRight();
        int paddingTop = i13 - getPaddingTop();
        int paddingBottom = i14 + getPaddingBottom();
        int i19 = paddingRight - paddingLeft;
        int iA = a(i7, i19);
        this.f5417a = (-paddingLeft) + Math.round(((iA & ViewCompat.MEASURED_SIZE_MASK) - i19) * 0.5f);
        int iA2 = a(i8, paddingBottom - paddingTop);
        this.f5418b = (-paddingBottom) + (16777215 & iA2);
        setMeasuredDimension(iA, iA2);
    }

    public final void setIcons(List<g> list) {
        this.f5419c = list;
        invalidate();
        requestLayout();
    }

    public final void setIconsFromProvider$ar$class_merging(d dVar) {
        if (dVar != null) {
            dVar.a(this);
        } else {
            int i7 = er.f39868d;
            setIcons(lr.f40142a);
        }
    }

    public MultiIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5419c = new ArrayList();
    }
}
