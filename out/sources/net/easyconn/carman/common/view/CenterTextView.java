package net.easyconn.carman.common.view;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes7.dex */
public class CenterTextView extends TextView {
    private Context context;
    private StaticLayout staticLayout;
    private TextPaint textPaint;

    public CenterTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
    }

    private void initView() {
        TextPaint textPaint = new TextPaint(1);
        this.textPaint = textPaint;
        textPaint.setFakeBoldText(true);
        this.textPaint.setTextSize(getTextSize());
        this.textPaint.setColor(getCurrentTextColor());
        this.staticLayout = new StaticLayout(getText(), this.textPaint, getWidth(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.staticLayout.draw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        initView();
    }
}
