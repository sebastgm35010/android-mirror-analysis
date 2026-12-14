package net.easyconn.custom.home.palace_grid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes8.dex */
public class ShadeTittleTextView extends AppCompatTextView {
    private final Paint borderPaint;
    private final RectF rect;

    public ShadeTittleTextView(@NonNull Context context) {
        this(context, null);
    }

    private int dip2px_r3() {
        return (int) ((getResources().getDisplayMetrics().density * 8.0f) + 0.5f);
    }

    private void initRectF(String str) {
        TextPaint paint = getPaint();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f7 = fontMetrics.descent - fontMetrics.ascent;
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0.0f || measuredHeight <= 0.0f) {
            return;
        }
        float fMeasureText = paint.measureText(str);
        float paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        if (fMeasureText > paddingLeft) {
            fMeasureText = paddingLeft;
        }
        float paddingLeft2 = ((measuredWidth - fMeasureText) / 2.0f) - getPaddingLeft();
        float paddingTop = ((measuredHeight - f7) / 2.0f) - getPaddingTop();
        this.rect.set(paddingLeft2, paddingTop, fMeasureText + paddingLeft2 + (getPaddingRight() * 2), f7 + paddingTop + (getPaddingBottom() * 2));
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getText() != null && getText().length() > 0) {
            initRectF(getText().toString());
            canvas.drawRoundRect(this.rect, dip2px_r3(), dip2px_r3(), this.borderPaint);
        }
        super.onDraw(canvas);
    }

    public void setBorderColor(int i7) {
        this.borderPaint.setColor(i7);
        postInvalidate();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        postInvalidate();
    }

    public ShadeTittleTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadeTittleTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Paint paint = new Paint(1);
        this.borderPaint = paint;
        paint.setColor(-16776961);
        paint.setStyle(Paint.Style.FILL);
        this.rect = new RectF();
    }
}
