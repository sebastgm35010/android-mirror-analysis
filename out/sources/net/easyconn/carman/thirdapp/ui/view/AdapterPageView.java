package net.easyconn.carman.thirdapp.ui.view;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import com.mapbox.search.result.SearchAddress;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import l2.x;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class AdapterPageView extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Adapter f57630b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final DataSetObserver f57631f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f57632g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f57633h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f57634i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f57635j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f57636k0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AdapterPageView.this.c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AdapterPageView.this.c();
        }
    }

    public AdapterPageView(Context context) {
        super(context);
        this.f57631f0 = new a();
        this.f57632g0 = 1;
        this.f57633h0 = 3;
        this.f57634i0 = 3;
        this.f57635j0 = 8;
        this.f57636k0 = 8;
    }

    private static void a(String str) {
        L.v("AdapterPageView", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.f57630b != null) {
            removeAllViews();
            for (int i7 = 0; i7 < this.f57630b.getCount(); i7++) {
                addView(this.f57630b.getView(i7, null, this));
            }
        }
    }

    private Rect d(int i7, int i8, int i9) {
        int i10 = this.f57633h0;
        int i11 = i7 % (this.f57634i0 * i10);
        int i12 = i11 % i10;
        int i13 = i11 / i10;
        Rect rect = new Rect();
        if (x.a(getContext(), this)) {
            int i14 = (this.f57633h0 - i12) - 1;
            int i15 = this.f57635j0;
            rect.left = (i14 * (i8 + i15)) + i15;
        } else {
            int i16 = this.f57635j0;
            rect.left = (i12 * (i8 + i16)) + i16;
        }
        int i17 = this.f57636k0;
        int i18 = (i13 * (i9 + i17)) + i17;
        rect.top = i18;
        rect.right = rect.left + i8;
        rect.bottom = i18 + i9;
        L.d("AdapterPageView", "index: " + i7 + ", position: " + rect);
        return rect;
    }

    private void e() {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight();
                int measuredWidth = childAt.getMeasuredWidth();
                Rect rectD = d(i7, measuredWidth, measuredHeight);
                childAt.layout(rectD.left, rectD.top, rectD.right, rectD.bottom);
                a(String.format("onLayout()-> child %s :[%s, %s, %s, %s]", Integer.valueOf(i7), Integer.valueOf(childAt.getLeft()), Integer.valueOf(childAt.getTop()), Integer.valueOf(childAt.getRight()), Integer.valueOf(childAt.getBottom())));
                L.d("AdapterPageView", "child size: " + measuredWidth + SearchAddress.SEPARATOR + measuredHeight);
            }
        }
    }

    private void f() {
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight();
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, paddingTop + measuredHeight);
                a(String.format("onLayout()-> child:[%s, %s, %s, %s]", Integer.valueOf(childAt.getLeft()), Integer.valueOf(childAt.getTop()), Integer.valueOf(childAt.getRight()), Integer.valueOf(childAt.getBottom())));
                paddingTop += measuredHeight + this.f57636k0;
            }
        }
    }

    private void g(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i8);
        if (getChildCount() > 0) {
            int measuredWidth = 0;
            int measuredHeight = 0;
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                View childAt = getChildAt(i9);
                if (childAt != null && childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
                    if (measuredWidth == 0 || measuredHeight == 0) {
                        measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                    }
                }
            }
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            int i10 = this.f57633h0;
            this.f57635j0 = (int) ((paddingLeft - (measuredWidth * i10)) / (i10 + 1));
            int i11 = this.f57634i0;
            this.f57636k0 = (int) ((paddingTop - (measuredHeight * i11)) / (i11 + 1));
        }
        a(String.format("measureGrid()-> mHorizontalSpacing:%s mVerticalSpacing:%s width:%s height:%s colCount:%s rowCount:%s", Integer.valueOf(this.f57635j0), Integer.valueOf(this.f57636k0), Integer.valueOf(size), Integer.valueOf(size2), Integer.valueOf(this.f57633h0), Integer.valueOf(this.f57634i0)));
        setMeasuredDimension(size, size2);
    }

    private void h(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i7);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int measuredHeight = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                childAt.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                i9++;
                measuredHeight += childAt.getMeasuredHeight();
            }
        }
        setMeasuredDimension(size, measuredHeight + getPaddingTop() + getPaddingBottom() + ((i9 - 1) * this.f57636k0));
    }

    public void i(int i7, int i8) {
        this.f57633h0 = i7;
        this.f57634i0 = i8;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f57631f0.onChanged();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        if (this.f57632g0 == 1) {
            e();
        } else {
            f();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        if (this.f57632g0 == 1) {
            g(i7, i8);
        } else {
            h(i7, i8);
        }
    }

    public void setAdapter(Adapter adapter) {
        Adapter adapter2 = this.f57630b;
        if (adapter2 != null) {
            adapter2.unregisterDataSetObserver(this.f57631f0);
            if (isAttachedToWindow()) {
                removeAllViews();
            }
        }
        this.f57630b = adapter;
        if (adapter != null) {
            adapter.registerDataSetObserver(this.f57631f0);
            if (isAttachedToWindow()) {
                for (int i7 = 0; i7 < this.f57630b.getCount(); i7++) {
                    addView(this.f57630b.getView(i7, null, this));
                }
            }
        }
    }

    public void setMode(int i7) {
        this.f57632g0 = i7;
        c();
    }

    public AdapterPageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57631f0 = new a();
        this.f57632g0 = 1;
        this.f57633h0 = 3;
        this.f57634i0 = 3;
        this.f57635j0 = 8;
        this.f57636k0 = 8;
    }

    public AdapterPageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57631f0 = new a();
        this.f57632g0 = 1;
        this.f57633h0 = 3;
        this.f57634i0 = 3;
        this.f57635j0 = 8;
        this.f57636k0 = 8;
    }
}
