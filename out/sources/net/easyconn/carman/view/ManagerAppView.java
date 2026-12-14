package net.easyconn.carman.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.adapter.ManagerAppPagerAdapter;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PalaceGridSizeUtil;

/* JADX INFO: loaded from: classes8.dex */
public class ManagerAppView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewPager2 f57980b;

    public ManagerAppView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getCurrentItem() {
        return this.f57980b.getCurrentItem();
    }

    public void o(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f57980b.registerOnPageChangeCallback(onPageChangeCallback);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        L.d("ManagerAppView", String.format("onSizeChanged() w:%s, h:%s, oldw:%s, oldh:%s", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10)));
    }

    public m5.e p() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i7 = (measuredWidth - paddingLeft) - paddingRight;
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        Rect palaceGridSize = PalaceGridSizeUtil.getPalaceGridSize(getContext());
        int iWidth = palaceGridSize.width();
        int iHeight = palaceGridSize.height();
        int i8 = i7 / iWidth;
        int i9 = paddingTop / iHeight;
        int i10 = (i7 - (iWidth * i8)) / (i8 + 1);
        int i11 = (paddingTop - (iHeight * i9)) / (i9 + 1);
        L.d("ManagerAppView", String.format("initPage() validWidth:%s validHeight:%s itemWidth:%s, itemHeight:%s, colCount:%s, rowCount:%s, horizontalSpace:%s, verticalSpace:%s", Integer.valueOf(i7), Integer.valueOf(paddingTop), Integer.valueOf(iWidth), Integer.valueOf(iHeight), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11)));
        return new m5.e(i8, i9, i10, i11);
    }

    public List q(List list, int i7, int i8) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i9 = i7 * i8;
        int i10 = size / i9;
        if (size % i9 != 0) {
            i10++;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 0; i13 < i9; i13++) {
                if (i11 < size) {
                    arrayList2.add(list.get(i11));
                    i11++;
                }
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public void r(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f57980b.unregisterOnPageChangeCallback(onPageChangeCallback);
    }

    public void setAdapter(@NonNull ManagerAppPagerAdapter managerAppPagerAdapter) {
        this.f57980b.setAdapter(managerAppPagerAdapter);
    }

    public void setCurrentItem(int i7) {
        this.f57980b.setCurrentItem(i7);
    }

    public ManagerAppView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        ViewPager2 viewPager2 = new ViewPager2(context);
        this.f57980b = viewPager2;
        addView(viewPager2, new ViewGroup.LayoutParams(-1, -1));
    }
}
