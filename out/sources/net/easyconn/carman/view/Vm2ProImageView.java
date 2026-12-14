package net.easyconn.carman.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes8.dex */
public class Vm2ProImageView extends View {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static int f58171h0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58172b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f58173f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f58174g0;

    public Vm2ProImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(int i7, int i8) {
        this.f58172b = i7;
        this.f58173f0 = i8;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (i8 == 0) {
            i8 = getHeight();
        }
        layoutParams.height = i8;
        if (i7 == 0) {
            i7 = getWidth();
        }
        layoutParams.width = i7;
        setLayoutParams(layoutParams);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = this.f58173f0;
        if (height == 0) {
            height = getHeight();
        }
        int i7 = height / 2;
        int width = this.f58172b;
        if (width == 0) {
            width = getWidth();
        }
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(f58171h0);
        float f7 = i7;
        canvas.drawCircle(width / 2, f7, f7, paint);
    }

    public void setColor(int i7) {
        f58171h0 = i7;
    }

    public Vm2ProImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f58174g0 = ScreenUtils.dp2px(getContext(), 45);
    }
}
