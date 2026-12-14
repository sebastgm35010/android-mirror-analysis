package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewSavedDataBindingImpl extends ViewSavedDataBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView3;

    @NonNull
    private final View mboundView5;

    @NonNull
    private final View mboundView6;

    public ViewSavedDataBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mPlanSwitch;
        Boolean bool2 = this.mLogSwitch;
        RecyclerView.Adapter adapter = this.mDataAdapter;
        long j8 = 9 & j7;
        boolean zSafeUnbox = j8 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j9 = 10 & j7;
        boolean zSafeUnbox2 = j9 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j10 = 12 & j7;
        if ((j7 & 8) != 0) {
            ConstraintLayout constraintLayout = this.mboundView0;
            ViewBindingAdapter.setBackground(constraintLayout, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout, R.color.offline_common_bg)));
            View view = this.mboundView3;
            ViewBindingAdapter.setBackground(view, AppCompatResources.getDrawable(view.getContext(), R.drawable.ic_tab_selected));
            View view2 = this.mboundView5;
            ViewBindingAdapter.setBackground(view2, AppCompatResources.getDrawable(view2.getContext(), R.drawable.ic_tab_selected));
            View view3 = this.mboundView6;
            ViewBindingAdapter.setBackground(view3, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view3, R.color.line_bg)));
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setTitle(toolbarView, toolbarView.getResources().getString(R.string.saved_title));
            ToolbarView toolbarView2 = this.toolbar;
            ToolbarViewAdapter.setImageBack(toolbarView2, AppCompatResources.getDrawable(toolbarView2.getContext(), R.drawable.ic_closure_normal), AppCompatResources.getDrawable(this.toolbar.getContext(), R.drawable.ic_closure_pressed));
            TextView textView = this.tvLogs;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.saved_logs));
            TextView textView2 = this.tvLogs;
            BackgroundBindingAdapter.setViewBackground(textView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView2, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvLogs.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvLogs, R.color.tab_selected_half_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvLogs.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView3 = this.tvLogs;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView3, ViewDataBinding.getColorFromResource(textView3, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvLogs, R.color.tab_selected_text)));
            TextView textView4 = this.tvPlans;
            TextViewBindingAdapter.setText(textView4, textView4.getResources().getString(R.string.saved_plans));
            TextView textView5 = this.tvPlans;
            BackgroundBindingAdapter.setViewBackground(textView5, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView5, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvPlans.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvPlans, R.color.tab_selected_half_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvPlans.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView6 = this.tvPlans;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView6, ViewDataBinding.getColorFromResource(textView6, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvPlans, R.color.tab_selected_text)));
        }
        if (j9 != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView3, zSafeUnbox2);
            CommonBindingAdapter.selected(this.tvLogs, zSafeUnbox2);
        }
        if (j8 != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView5, zSafeUnbox);
            CommonBindingAdapter.selected(this.tvPlans, zSafeUnbox);
        }
        if (j10 != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.recyclerView, adapter);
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

    @Override // com.carbit.map.sdk.databinding.ViewSavedDataBinding
    public void setDataAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mDataAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.dataAdapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSavedDataBinding
    public void setLogSwitch(@Nullable Boolean bool) {
        this.mLogSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.logSwitch);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSavedDataBinding
    public void setPlanSwitch(@Nullable Boolean bool) {
        this.mPlanSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.planSwitch);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.planSwitch == i7) {
            setPlanSwitch((Boolean) obj);
        } else if (BR.logSwitch == i7) {
            setLogSwitch((Boolean) obj);
        } else {
            if (BR.dataAdapter != i7) {
                return false;
            }
            setDataAdapter((RecyclerView.Adapter) obj);
        }
        return true;
    }

    private ViewSavedDataBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[7], (ToolbarView) objArr[1], (TextView) objArr[2], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[3];
        this.mboundView3 = view2;
        view2.setTag(null);
        View view3 = (View) objArr[5];
        this.mboundView5 = view3;
        view3.setTag(null);
        View view4 = (View) objArr[6];
        this.mboundView6 = view4;
        view4.setTag(null);
        this.recyclerView.setTag(null);
        this.toolbar.setTag(null);
        this.tvLogs.setTag(null);
        this.tvPlans.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
