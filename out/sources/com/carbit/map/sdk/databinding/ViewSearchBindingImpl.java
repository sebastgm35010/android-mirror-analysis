package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewSearchBindingImpl extends ViewSearchBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final Group mboundView8;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.pager, 10);
    }

    public ViewSearchBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Integer num = this.mTabSelected;
        Boolean bool = this.mShowRecycler;
        RecyclerView.Adapter adapter = this.mAdapter;
        long j8 = 9 & j7;
        boolean zSafeUnbox = false;
        if (j8 != 0) {
            int iSafeUnbox = ViewDataBinding.safeUnbox(num);
            z7 = iSafeUnbox == 0;
            z8 = iSafeUnbox == 2;
            z6 = iSafeUnbox == 1;
        } else {
            z6 = false;
            z7 = false;
            z8 = false;
        }
        long j9 = 10 & j7;
        if (j9 != 0) {
            boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(bool);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(!zSafeUnbox2));
            z9 = zSafeUnbox2;
        } else {
            z9 = false;
        }
        long j10 = 12 & j7;
        if ((j7 & 8) != 0) {
            ConstraintLayout constraintLayout = this.mboundView0;
            ViewBindingAdapter.setBackground(constraintLayout, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)));
            ToolbarViewAdapter.setImageRight(this.toolbar, true);
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setEditTextDrawableLeft(toolbarView, AppCompatResources.getDrawable(toolbarView.getContext(), R.drawable.ic_search), Float.valueOf(this.toolbar.getResources().getDimension(R.dimen.dp_21)), Float.valueOf(this.toolbar.getResources().getDimension(R.dimen.dp_21)), Float.valueOf(this.toolbar.getResources().getDimension(R.dimen.dp_8)));
            ToolbarView toolbarView2 = this.toolbar;
            ToolbarViewAdapter.setEditText(toolbarView2, null, toolbarView2.getResources().getString(R.string.search_edit_hint));
            TextView textView = this.tvCollect;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.search_favorite));
            TextView textView2 = this.tvCollect;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView2, ViewDataBinding.getColorFromResource(textView2, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvCollect, R.color.tab_selected_text)));
            TextView textView3 = this.tvHistory;
            TextViewBindingAdapter.setText(textView3, textView3.getResources().getString(R.string.search_history));
            TextView textView4 = this.tvHistory;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView4, ViewDataBinding.getColorFromResource(textView4, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvHistory, R.color.tab_selected_text)));
            TextView textView5 = this.tvNearby;
            TextViewBindingAdapter.setText(textView5, textView5.getResources().getString(R.string.search_nearby));
            TextView textView6 = this.tvNearby;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView6, ViewDataBinding.getColorFromResource(textView6, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvNearby, R.color.tab_selected_text)));
            View view = this.vCollect;
            BackgroundBindingAdapter.setViewBackground(view, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(view, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.vCollect.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.vCollect, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.vCollect.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            View view2 = this.vHistory;
            BackgroundBindingAdapter.setViewBackground(view2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(view2, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.vHistory.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.vHistory, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.vHistory.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            View view3 = this.vNearby;
            BackgroundBindingAdapter.setViewBackground(view3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(view3, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.vNearby.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.vNearby, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.vNearby.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
        }
        if (j9 != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView8, zSafeUnbox);
            CommonBindingAdapter.visibleOrGone(this.recycler, z9);
        }
        if (j10 != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.recycler, adapter);
        }
        if (j8 != 0) {
            CommonBindingAdapter.selected(this.tvCollect, z8);
            CommonBindingAdapter.selected(this.tvHistory, z7);
            CommonBindingAdapter.selected(this.tvNearby, z6);
            CommonBindingAdapter.selected(this.vCollect, z8);
            CommonBindingAdapter.selected(this.vHistory, z7);
            CommonBindingAdapter.selected(this.vNearby, z6);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchBinding
    public void setShowRecycler(@Nullable Boolean bool) {
        this.mShowRecycler = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.showRecycler);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchBinding
    public void setTabSelected(@Nullable Integer num) {
        this.mTabSelected = num;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.tabSelected);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.tabSelected == i7) {
            setTabSelected((Integer) obj);
        } else if (BR.showRecycler == i7) {
            setShowRecycler((Boolean) obj);
        } else {
            if (BR.adapter != i7) {
                return false;
            }
            setAdapter((RecyclerView.Adapter) obj);
        }
        return true;
    }

    private ViewSearchBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ViewPager2) objArr[10], (RecyclerView) objArr[9], (ToolbarView) objArr[1], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[6], (View) objArr[4], (View) objArr[2], (View) objArr[3]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[8];
        this.mboundView8 = group;
        group.setTag(null);
        this.recycler.setTag(null);
        this.toolbar.setTag(null);
        this.tvCollect.setTag(null);
        this.tvHistory.setTag(null);
        this.tvNearby.setTag(null);
        this.vCollect.setTag(null);
        this.vHistory.setTag(null);
        this.vNearby.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
