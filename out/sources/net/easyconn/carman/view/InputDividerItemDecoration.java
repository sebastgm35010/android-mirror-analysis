package net.easyconn.carman.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public class InputDividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f57919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f57922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f57923e;

    public InputDividerItemDecoration(int i7, int i8, int i9, int i10) {
        this.f57923e = i7;
        this.f57920b = i8;
        this.f57921c = i9;
        this.f57922d = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int paddingLeft = recyclerView.getPaddingLeft() + this.f57921c;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - this.f57922d;
        Paint paint = new Paint();
        this.f57919a = paint;
        paint.setColor(Color.parseColor("#33999999"));
        for (int i7 = 0; i7 < recyclerView.getChildCount(); i7++) {
            int bottom = recyclerView.getChildAt(i7).getBottom();
            canvas.drawRect(paddingLeft, bottom, width, this.f57920b + bottom, this.f57919a);
        }
    }
}
