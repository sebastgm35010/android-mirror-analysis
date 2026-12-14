package net.easyconn.carman.common.avatar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class ClipView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54108b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Paint f54109f0;

    public ClipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f54108b = (int) getResources().getDimension(R.dimen.x100);
        int width = getWidth();
        int height = getHeight();
        int dimension = width - (this.f54108b * 2);
        if (dimension > width) {
            dimension = (int) (width - getResources().getDimension(R.dimen.x100));
            this.f54108b = (width - dimension) / 2;
        }
        this.f54109f0.setColor(921113);
        float f7 = width;
        float f8 = (height - dimension) / 2;
        canvas.drawRect(0.0f, 0.0f, f7, f8, this.f54109f0);
        float f9 = (height + dimension) / 2;
        canvas.drawRect(0.0f, f9, f7, height, this.f54109f0);
        canvas.drawRect(0.0f, f8, this.f54108b, f9, this.f54109f0);
        canvas.drawRect(dimension + this.f54108b, f8, f7, f9, this.f54109f0);
        this.f54109f0.setColor(-1);
        this.f54109f0.setStrokeWidth(2.0f);
        int i7 = this.f54108b;
        canvas.drawLine(i7, f8, width - i7, f8, this.f54109f0);
        int i8 = this.f54108b;
        canvas.drawLine(i8, f9, width - i8, f9, this.f54109f0);
        int i9 = this.f54108b;
        canvas.drawLine(i9, f8, i9, f9, this.f54109f0);
        int i10 = this.f54108b;
        canvas.drawLine(width - i10, f8, width - i10, f9, this.f54109f0);
    }

    public ClipView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f54109f0 = new Paint();
    }
}
