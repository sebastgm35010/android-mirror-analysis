package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.PagerAdapter;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes8.dex */
public class ManagerAppLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ManagerAppPager f57929b;

    public ManagerAppLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getCurrentItem() {
        return this.f57929b.getCurrentItem();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        L.d("ManagerAppLayout", String.format("onSizeChanged() w:%s, h:%s, oldw:%s, oldh:%s", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10)));
    }

    public void setAdapter(@NonNull PagerAdapter pagerAdapter) {
        this.f57929b.setAdapter(pagerAdapter);
    }

    public void setCurrentItem(int i7) {
        this.f57929b.setCurrentItem(i7);
    }

    public ManagerAppLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        ManagerAppPager managerAppPager = new ManagerAppPager(context);
        this.f57929b = managerAppPager;
        addView(managerAppPager, new ViewGroup.LayoutParams(-1, -1));
        if (OrientationManager.get().isLand(getContext())) {
            if (OrientationManager.get().getMirrorRatio() >= 2.6666667f) {
                managerAppPager.setMinPageOffset(0.15f);
                return;
            } else {
                managerAppPager.setMinPageOffset(0.35f);
                return;
            }
        }
        if (OrientationManager.get().getMirrorRatio() <= 0.82191783f) {
            managerAppPager.setMinPageOffset(0.15f);
        } else {
            managerAppPager.setMinPageOffset(0.4f);
        }
    }
}
