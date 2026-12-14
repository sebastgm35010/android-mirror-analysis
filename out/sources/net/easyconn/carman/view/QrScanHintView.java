package net.easyconn.carman.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.List;
import net.easyconn.carman.theme.dark.R;

/* JADX INFO: loaded from: classes8.dex */
public class QrScanHintView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f58096b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TextPaint f58097f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f58098g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Rect f58099h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private List f58100i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private String f58101j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f58102k0;

    public QrScanHintView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(Rect rect, List list, String str) {
        this.f58099h0 = rect;
        this.f58100i0 = list;
        this.f58101j0 = str;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        List list = this.f58100i0;
        if (list != null && list.size() > 0) {
            this.f58096b.setStyle(Paint.Style.FILL);
            this.f58096b.setColor(this.f58098g0);
            for (Rect rect : this.f58100i0) {
                if (rect != null && !rect.isEmpty()) {
                    canvas.drawRect(rect, this.f58096b);
                }
            }
        }
        Rect rect2 = this.f58099h0;
        if (rect2 == null || rect2.isEmpty()) {
            return;
        }
        this.f58096b.setStyle(Paint.Style.STROKE);
        this.f58096b.setColor(-1);
        this.f58096b.setStrokeWidth(TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics()));
        canvas.drawRect(this.f58099h0, this.f58096b);
        String str = this.f58101j0;
        if (str != null) {
            str.length();
        }
    }

    public QrScanHintView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f58096b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f58097f0 = textPaint;
        this.f58098g0 = Color.argb(48, 255, 255, 255);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(getResources().getDimension(R.dimen.t_4));
        textPaint.setARGB(255, 255, 255, 255);
        this.f58102k0 = TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
    }
}
