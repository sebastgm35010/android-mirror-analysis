package net.easyconn.carman.utils;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class RadioGroupUtil {
    private OnViewSelected onViewSelected;
    private View selectedView;
    private final View[] views;

    public interface OnViewSelected {
        void onViewSelected(View view, boolean z6);
    }

    public RadioGroupUtil(View... viewArr) {
        this.views = viewArr;
        init();
    }

    private void init() {
        for (View view : this.views) {
            view.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.utils.c1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f57712b.onClick(view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        refreshSelectedView(view, true);
    }

    private void refreshSelectedView(View view, boolean z6) {
        View view2 = this.selectedView;
        if (view2 == view) {
            return;
        }
        if (view2 != null) {
            view2.setSelected(false);
        }
        if (view != null) {
            view.setSelected(true);
        }
        this.selectedView = view;
        OnViewSelected onViewSelected = this.onViewSelected;
        if (onViewSelected != null) {
            onViewSelected.onViewSelected(view, z6);
        }
    }

    public View getView(int i7) {
        return this.views[i7];
    }

    public View[] getViews() {
        return this.views;
    }

    public int indexOf(View view) {
        View[] viewArr = this.views;
        for (int i7 = 0; i7 < viewArr.length; i7++) {
            if (viewArr[i7] == view) {
                return i7;
            }
        }
        return -1;
    }

    public void removeSelected() {
        View view = this.selectedView;
        if (view != null) {
            view.setSelected(false);
        }
        this.selectedView = null;
    }

    public void selectedView(@NonNull View view) {
        refreshSelectedView(view, false);
    }

    public void setOnViewSelected(OnViewSelected onViewSelected) {
        this.onViewSelected = onViewSelected;
    }

    public void selectedView(int i7) {
        refreshSelectedView(this.views[i7], false);
    }

    public RadioGroupUtil(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        this.views = new View[childCount];
        for (int i7 = 0; i7 < childCount; i7++) {
            this.views[i7] = viewGroup.getChildAt(i7);
        }
        init();
    }

    public RadioGroupUtil(View view, @IdRes int... iArr) {
        this.views = new View[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            this.views[i7] = view.findViewById(iArr[i7]);
        }
        init();
    }
}
