package net.easyconn.carman.system.view;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class AlignTextView extends TextView {
    private boolean alignOnlyOneLine;

    public AlignTextView(Context context) {
        this(context, null);
    }

    private void drawScaledText(Canvas canvas, String str, float f7, float f8) {
        if (str.length() < 1) {
            return;
        }
        float paddingLeft = getPaddingLeft();
        boolean z6 = str.charAt(str.length() - 1) == '\n';
        int length = str.length() - 1;
        if (z6 || length == 0) {
            canvas.drawText(str, paddingLeft, f7, getPaint());
            return;
        }
        float measuredWidth = (((getMeasuredWidth() - f8) - getPaddingLeft()) - getPaddingRight()) / length;
        for (int i7 = 0; i7 < str.length(); i7++) {
            String strValueOf = String.valueOf(str.charAt(i7));
            float desiredWidth = Layout.getDesiredWidth(strValueOf, getPaint());
            canvas.drawText(strValueOf, paddingLeft, f7, getPaint());
            paddingLeft += desiredWidth + measuredWidth;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        CharSequence text = getText();
        if (!(text instanceof String)) {
            super.onDraw(canvas);
            return;
        }
        String str = (String) text;
        Layout layout = getLayout();
        for (int i7 = 0; i7 < layout.getLineCount(); i7++) {
            int lineBaseline = layout.getLineBaseline(i7) + getPaddingTop();
            int lineStart = layout.getLineStart(i7);
            int lineEnd = layout.getLineEnd(i7);
            if (this.alignOnlyOneLine && layout.getLineCount() == 1) {
                drawScaledText(canvas, str.substring(lineStart, lineEnd), lineBaseline, Layout.getDesiredWidth(str, lineStart, lineEnd, getPaint()));
            } else {
                if (i7 == layout.getLineCount() - 1) {
                    canvas.drawText(str.substring(lineStart), getPaddingLeft(), lineBaseline, getPaint());
                    return;
                }
                drawScaledText(canvas, str.substring(lineStart, lineEnd), lineBaseline, Layout.getDesiredWidth(str, lineStart, lineEnd, getPaint()));
            }
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i7) {
        super.setTextColor(i7);
        getPaint().setColor(i7);
    }

    public AlignTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlignTextView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.alignOnlyOneLine = false;
        setTextColor(getCurrentTextColor());
    }
}
