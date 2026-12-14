package com.carbit.map.sdk.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.TextView;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"AppCompatCustomView"})
public class AutoSizeTextView extends TextView {
    public AutoSizeTextView(Context context) {
        super(context);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        L.e("terra", "onDraw:  getMeasuredWidth() = " + getMeasuredWidth());
        if (getMeasuredWidth() == 0 || getLayout().getLineCount() <= 1) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        float lineWidth = 0.0f;
        for (int i7 = 0; i7 < getLayout().getLineCount(); i7++) {
            lineWidth = lineWidth + paddingLeft + paddingRight + getLayout().getLineWidth(i7);
        }
        setTextSize(0, getTextSize() * (getMeasuredWidth() / lineWidth));
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
    }

    public AutoSizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AutoSizeTextView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
