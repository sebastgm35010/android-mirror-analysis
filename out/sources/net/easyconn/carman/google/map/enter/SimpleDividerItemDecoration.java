package net.easyconn.carman.google.map.enter;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public class SimpleDividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f55330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55334e;

    public SimpleDividerItemDecoration(int i7, int i8, int i9, int i10) {
        this.f55334e = i7;
        this.f55331b = i8;
        this.f55332c = i9;
        this.f55333d = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int paddingLeft = recyclerView.getPaddingLeft() + this.f55332c;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - this.f55333d;
        Paint paint = new Paint();
        this.f55330a = paint;
        paint.setColor(Color.parseColor("#33999999"));
        for (int i7 = 0; i7 < recyclerView.getChildCount(); i7++) {
            int bottom = recyclerView.getChildAt(i7).getBottom();
            canvas.drawRect(paddingLeft, bottom, width, this.f55331b + bottom, this.f55330a);
        }
    }
}
