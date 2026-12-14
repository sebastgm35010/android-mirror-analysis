package net.easyconn.custom.home;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class GridImageView extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58457b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f58458f0;

    public GridImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    /* JADX WARN: Code duplicated, block: B:14:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int childCount = getChildCount();
        int width = (getWidth() - 38) / 3;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            int i18 = i17 / 3;
            int i19 = i17 % 3;
            if (i19 == 0) {
                i11 = i19 * width;
                i12 = i19 + 1;
            } else {
                if (i19 == 1) {
                    i13 = (i19 * width) + (i19 * 7) + 12;
                } else {
                    i11 = (i19 * width) + (i19 * 7);
                    i12 = i19 - 1;
                }
                if (i18 == 0) {
                    i14 = i18 * width;
                    i15 = i18 + 1;
                } else {
                    if (i18 == 1) {
                        i16 = (i18 * width) + (i18 * 7) + 12;
                    } else {
                        i14 = (i18 * width) + (i18 * 7);
                        i15 = i18 - 1;
                    }
                    childAt.layout(i13, i16, i13 + width, i16 + width);
                    Log.d("GridImageView", "i=" + i17 + ",left=" + i13 + ",top=" + i16 + ",width=" + width + ",height=" + width);
                }
                i16 = i14 + (i15 * 12);
                childAt.layout(i13, i16, i13 + width, i16 + width);
                Log.d("GridImageView", "i=" + i17 + ",left=" + i13 + ",top=" + i16 + ",width=" + width + ",height=" + width);
            }
            i13 = i11 + (i12 * 12);
            if (i18 == 0) {
                i14 = i18 * width;
                i15 = i18 + 1;
            } else {
                if (i18 == 1) {
                    i16 = (i18 * width) + (i18 * 7) + 12;
                } else {
                    i14 = (i18 * width) + (i18 * 7);
                    i15 = i18 - 1;
                }
                childAt.layout(i13, i16, i13 + width, i16 + width);
                Log.d("GridImageView", "i=" + i17 + ",left=" + i13 + ",top=" + i16 + ",width=" + width + ",height=" + width);
            }
            i16 = i14 + (i15 * 12);
            childAt.layout(i13, i16, i13 + width, i16 + width);
            Log.d("GridImageView", "i=" + i17 + ",left=" + i13 + ",top=" + i16 + ",width=" + width + ",height=" + width);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        int size = (View.MeasureSpec.getSize(i7) - 38) / 3;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            measureChild(getChildAt(i9), View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i7), (size * 3) + 38);
    }

    public void setImages(List<Drawable> list) {
        removeAllViews();
        for (Drawable drawable : list) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            s5.b.a(imageView, getResources().getDimension(R.dimen.r_4));
            addView(imageView);
        }
    }

    public GridImageView(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public GridImageView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f58457b = 7;
        this.f58458f0 = 12;
    }
}
