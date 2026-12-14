package com.google.android.apps.gmm.base.views.textview;

import android.content.Context;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ConstrainedTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2358a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f2359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextPaint f2361d;

    public ConstrainedTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2359b = f2358a;
        this.f2360c = -1.0f;
        this.f2361d = new TextPaint();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected final void onMeasure(int i7, int i8) {
        int iCeil;
        int iCeil2;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        if (mode == 1073741824) {
            if (mode2 == 1073741824) {
                super.onMeasure(i7, i8);
                return;
            }
            mode = 1073741824;
        }
        if (this.f2360c > 0.0f) {
            this.f2361d.set(getPaint());
            this.f2361d.setTextSize(this.f2360c);
            iCeil = ((int) Math.ceil(Layout.getDesiredWidth(getText(), this.f2361d))) + getPaddingLeft() + getPaddingRight();
            Paint.FontMetrics fontMetrics = this.f2361d.getFontMetrics();
            iCeil2 = ((int) Math.ceil(fontMetrics.bottom - fontMetrics.top)) + getPaddingTop() + getPaddingBottom();
        } else {
            iCeil = Integer.MAX_VALUE;
            iCeil2 = Integer.MAX_VALUE;
        }
        b.a();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(Integer.MAX_VALUE, size) : Integer.MAX_VALUE;
        int iMin2 = Math.min(iCeil2, size2);
        int iMin3 = Math.min(iCeil, iMin);
        if (mode != 1073741824) {
            i7 = View.MeasureSpec.makeMeasureSpec(iMin3, 1073741824);
        }
        if (mode2 != 1073741824) {
            i8 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
        }
        super.onMeasure(i7, i8);
    }

    public ConstrainedTextView(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.f2359b = f2358a;
        this.f2360c = -1.0f;
        this.f2361d = new TextPaint();
    }
}
