package net.easyconn.carman.view;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class GridPageView extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Adapter f57879b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final DataSetObserver f57880f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f57881g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f57882h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f57883i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f57884j0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            GridPageView.this.c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            GridPageView.this.c();
        }
    }

    public GridPageView(Context context) {
        super(context);
        this.f57880f0 = new a();
        this.f57881g0 = 3;
        this.f57882h0 = 3;
        this.f57883i0 = 8;
        this.f57884j0 = 8;
    }

    private static void a(String str) {
        L.v("GridPageView", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.f57879b != null) {
            removeAllViewsInLayout();
            for (int i7 = 0; i7 < this.f57879b.getCount(); i7++) {
                addViewInLayout(this.f57879b.getView(i7, null, this), i7, new ViewGroup.LayoutParams(-2, -2));
            }
            requestLayout();
        }
    }

    private Rect d(int i7, int i8, int i9) {
        int i10 = this.f57881g0;
        int i11 = i7 % (this.f57882h0 * i10);
        int i12 = i11 % i10;
        int i13 = i11 / i10;
        Rect rect = new Rect();
        if (l2.x.a(getContext(), this)) {
            int i14 = (this.f57881g0 - i12) - 1;
            int i15 = this.f57883i0;
            rect.left = (i14 * (i8 + i15)) + i15;
        } else {
            int i16 = this.f57883i0;
            rect.left = (i12 * (i8 + i16)) + i16;
        }
        int i17 = this.f57884j0;
        int i18 = (i13 * (i9 + i17)) + i17;
        rect.top = i18;
        rect.right = rect.left + i8;
        rect.bottom = i18 + i9;
        L.d("GridPageView", "index: " + i7 + ", position: " + rect);
        return rect;
    }

    private void e() {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt != null && childAt.getVisibility() != 8) {
                Rect rectD = d(i7, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                childAt.layout(rectD.left, rectD.top, rectD.right, rectD.bottom);
            }
        }
    }

    private void f(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i8);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int i9 = this.f57881g0;
        int i10 = (paddingLeft - ((i9 + 1) * this.f57883i0)) / i9;
        int i11 = this.f57882h0;
        int i12 = (paddingTop - ((i11 + 1) * this.f57884j0)) / i11;
        if (getChildCount() > 0) {
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                if (childAt != null && childAt.getVisibility() != 8) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
                }
            }
        }
        a(String.format("measureGrid()-> width:%s height:%s validWidth:%s validHeight:%s colCount:%s rowCount:%s mHorizontalSpacing:%s mVerticalSpacing:%s childWidth:%s childHeight:%s", Integer.valueOf(size), Integer.valueOf(size2), Integer.valueOf(paddingLeft), Integer.valueOf(paddingTop), Integer.valueOf(this.f57881g0), Integer.valueOf(this.f57882h0), Integer.valueOf(this.f57883i0), Integer.valueOf(this.f57884j0), Integer.valueOf(i10), Integer.valueOf(i12)));
        setMeasuredDimension(size, size2);
    }

    public void g(int i7, int i8, int i9, int i10) {
        this.f57881g0 = i7;
        this.f57882h0 = i8;
        this.f57883i0 = i9;
        this.f57884j0 = i10;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f57880f0.onChanged();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        e();
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        f(i7, i8);
    }

    public void setAdapter(Adapter adapter) {
        Adapter adapter2 = this.f57879b;
        if (adapter2 != null) {
            adapter2.unregisterDataSetObserver(this.f57880f0);
            if (isAttachedToWindow()) {
                removeAllViewsInLayout();
            }
        }
        this.f57879b = adapter;
        if (adapter != null) {
            adapter.registerDataSetObserver(this.f57880f0);
            for (int i7 = 0; i7 < this.f57879b.getCount(); i7++) {
                addViewInLayout(this.f57879b.getView(i7, null, this), i7, new ViewGroup.LayoutParams(-2, -2));
            }
            requestLayout();
        }
    }

    public GridPageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57880f0 = new a();
        this.f57881g0 = 3;
        this.f57882h0 = 3;
        this.f57883i0 = 8;
        this.f57884j0 = 8;
    }

    public GridPageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57880f0 = new a();
        this.f57881g0 = 3;
        this.f57882h0 = 3;
        this.f57883i0 = 8;
        this.f57884j0 = 8;
    }
}
