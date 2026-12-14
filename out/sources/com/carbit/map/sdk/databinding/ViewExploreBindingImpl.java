package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.TextViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;

/* JADX INFO: loaded from: classes3.dex */
public class ViewExploreBindingImpl extends ViewExploreBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView12;

    @NonNull
    private final View mboundView14;

    @NonNull
    private final View mboundView15;

    @NonNull
    private final View mboundView2;

    @NonNull
    private final LinearLayout mboundView5;

    @NonNull
    private final View mboundView7;

    @NonNull
    private final View mboundView9;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.layout_refresh, 17);
    }

    public ViewExploreBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mPointSwitch;
        String str = this.mFilter;
        Boolean bool2 = this.mShowFilter;
        RecyclerView.Adapter adapter = this.mAdapter;
        Boolean bool3 = this.mTrackSwitch;
        long j8 = 33 & j7;
        boolean zSafeUnbox = j8 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j9 = 34 & j7;
        long j10 = 36 & j7;
        boolean zSafeUnbox2 = j10 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j11 = 40 & j7;
        long j12 = 48 & j7;
        boolean zSafeUnbox3 = j12 != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        if ((j7 & 32) != 0) {
            ConstraintLayout constraintLayout = this.mboundView0;
            ViewBindingAdapter.setBackground(constraintLayout, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout, R.color.offline_common_bg)));
            View view = this.mboundView12;
            ViewBindingAdapter.setBackground(view, AppCompatResources.getDrawable(view.getContext(), R.drawable.ic_tab_selected));
            View view2 = this.mboundView14;
            ViewBindingAdapter.setBackground(view2, AppCompatResources.getDrawable(view2.getContext(), R.drawable.ic_tab_selected));
            View view3 = this.mboundView15;
            ViewBindingAdapter.setBackground(view3, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view3, R.color.line_bg)));
            View view4 = this.mboundView2;
            ViewBindingAdapter.setBackground(view4, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view4, R.color.line_bg)));
            LinearLayout linearLayout = this.mboundView5;
            BackgroundBindingAdapter.setViewBackground(linearLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(linearLayout, R.color.offline_common_bg)), 0, 0.0f, 0.0f, 0.0f, this.mboundView5.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            View view5 = this.mboundView7;
            ViewBindingAdapter.setBackground(view5, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view5, R.color.line_bg)));
            View view6 = this.mboundView9;
            ViewBindingAdapter.setBackground(view6, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view6, R.color.line_bg)));
            ToolbarViewAdapter.showUnderLine(this.toolbar, false);
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setTitle(toolbarView, toolbarView.getResources().getString(R.string.explore_title));
            ToolbarView toolbarView2 = this.toolbar;
            ToolbarViewAdapter.setImageBack(toolbarView2, AppCompatResources.getDrawable(toolbarView2.getContext(), R.drawable.ic_closure_normal), AppCompatResources.getDrawable(this.toolbar.getContext(), R.drawable.ic_closure_pressed));
            TextView textView = this.tvFilter;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.text_1_color));
            TextView textView2 = this.tvFilter;
            TextViewBindingAdapter.drawableRight(textView2, AppCompatResources.getDrawable(textView2.getContext(), R.drawable.ic_down), null, null, null, null, null, null, Float.valueOf(this.tvFilter.getResources().getDimension(R.dimen.dp_21)), Float.valueOf(this.tvFilter.getResources().getDimension(R.dimen.dp_12)), Float.valueOf(this.tvFilter.getResources().getDimension(R.dimen.dp_6)));
            TextView textView3 = this.tvFilter;
            BackgroundBindingAdapter.setViewBackground(textView3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView3, R.color.line_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvFilter.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView4 = this.tvFilterLabel;
            androidx.databinding.adapters.TextViewBindingAdapter.setText(textView4, textView4.getResources().getString(R.string.filter));
            TextView textView5 = this.tvFilterLabel;
            textView5.setTextColor(ViewDataBinding.getColorFromResource(textView5, R.color.text_1_color));
            TextView textView6 = this.tvFilterLikes;
            androidx.databinding.adapters.TextViewBindingAdapter.setText(textView6, textView6.getResources().getString(R.string.filter_likes));
            TextView textView7 = this.tvFilterLikes;
            textView7.setTextColor(ViewDataBinding.getColorFromResource(textView7, R.color.text_1_color));
            TextView textView8 = this.tvFilterLikes;
            BackgroundBindingAdapter.setViewBackground(textView8, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView8, android.R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.tvFilterLikes.getResources().getDimension(R.dimen.dp_8), 0.0f, this.tvFilterLikes.getResources().getDimension(R.dimen.dp_8), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvFilterLikes, R.color.line_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.tvFilterLikes.getResources().getDimension(R.dimen.dp_8), 0.0f, this.tvFilterLikes.getResources().getDimension(R.dimen.dp_8), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView9 = this.tvFilterRating;
            androidx.databinding.adapters.TextViewBindingAdapter.setText(textView9, textView9.getResources().getString(R.string.filter_rating));
            TextView textView10 = this.tvFilterRating;
            textView10.setTextColor(ViewDataBinding.getColorFromResource(textView10, R.color.text_1_color));
            TextView textView11 = this.tvFilterRating;
            BackgroundBindingAdapter.setViewBackground(textView11, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView11, android.R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvFilterRating, R.color.line_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView12 = this.tvFilterTime;
            androidx.databinding.adapters.TextViewBindingAdapter.setText(textView12, textView12.getResources().getString(R.string.filter_time));
            TextView textView13 = this.tvFilterTime;
            textView13.setTextColor(ViewDataBinding.getColorFromResource(textView13, R.color.text_1_color));
            TextView textView14 = this.tvFilterTime;
            BackgroundBindingAdapter.setViewBackground(textView14, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView14, android.R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.tvFilterTime.getResources().getDimension(R.dimen.dp_8), 0.0f, this.tvFilterTime.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvFilterTime, R.color.line_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.tvFilterTime.getResources().getDimension(R.dimen.dp_8), 0.0f, this.tvFilterTime.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView15 = this.tvPoints;
            androidx.databinding.adapters.TextViewBindingAdapter.setText(textView15, textView15.getResources().getString(R.string.explore_points));
            TextView textView16 = this.tvPoints;
            BackgroundBindingAdapter.setViewBackground(textView16, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView16, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvPoints.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvPoints, R.color.tab_selected_half_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvPoints.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView17 = this.tvPoints;
            TextViewBindingAdapter.textColor(textView17, ViewDataBinding.getColorFromResource(textView17, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvPoints, R.color.tab_selected_text)));
            TextView textView18 = this.tvTracks;
            androidx.databinding.adapters.TextViewBindingAdapter.setText(textView18, textView18.getResources().getString(R.string.explore_tracks));
            TextView textView19 = this.tvTracks;
            BackgroundBindingAdapter.setViewBackground(textView19, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView19, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvTracks.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvTracks, R.color.tab_selected_half_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvTracks.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView20 = this.tvTracks;
            TextViewBindingAdapter.textColor(textView20, ViewDataBinding.getColorFromResource(textView20, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvTracks, R.color.tab_selected_text)));
        }
        if (j12 != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView12, zSafeUnbox3);
            CommonBindingAdapter.selected(this.tvTracks, zSafeUnbox3);
        }
        if (j8 != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView14, zSafeUnbox);
            CommonBindingAdapter.selected(this.tvPoints, zSafeUnbox);
        }
        if (j10 != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView5, zSafeUnbox2);
        }
        if (j11 != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.recyclerView, adapter);
        }
        if (j9 != 0) {
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.tvFilter, str);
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
            this.mDirtyFlags = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewExploreBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewExploreBinding
    public void setFilter(@Nullable String str) {
        this.mFilter = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.filter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewExploreBinding
    public void setPointSwitch(@Nullable Boolean bool) {
        this.mPointSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.pointSwitch);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewExploreBinding
    public void setShowFilter(@Nullable Boolean bool) {
        this.mShowFilter = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showFilter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewExploreBinding
    public void setTrackSwitch(@Nullable Boolean bool) {
        this.mTrackSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.trackSwitch);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.pointSwitch == i7) {
            setPointSwitch((Boolean) obj);
        } else if (BR.filter == i7) {
            setFilter((String) obj);
        } else if (BR.showFilter == i7) {
            setShowFilter((Boolean) obj);
        } else if (BR.adapter == i7) {
            setAdapter((RecyclerView.Adapter) obj);
        } else {
            if (BR.trackSwitch != i7) {
                return false;
            }
            setTrackSwitch((Boolean) obj);
        }
        return true;
    }

    private ViewExploreBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (SmartRefreshLayout) objArr[17], (RecyclerView) objArr[16], (ToolbarView) objArr[1], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[10], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[13], (TextView) objArr[11]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[12];
        this.mboundView12 = view2;
        view2.setTag(null);
        View view3 = (View) objArr[14];
        this.mboundView14 = view3;
        view3.setTag(null);
        View view4 = (View) objArr[15];
        this.mboundView15 = view4;
        view4.setTag(null);
        View view5 = (View) objArr[2];
        this.mboundView2 = view5;
        view5.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[5];
        this.mboundView5 = linearLayout;
        linearLayout.setTag(null);
        View view6 = (View) objArr[7];
        this.mboundView7 = view6;
        view6.setTag(null);
        View view7 = (View) objArr[9];
        this.mboundView9 = view7;
        view7.setTag(null);
        this.recyclerView.setTag(null);
        this.toolbar.setTag(null);
        this.tvFilter.setTag(null);
        this.tvFilterLabel.setTag(null);
        this.tvFilterLikes.setTag(null);
        this.tvFilterRating.setTag(null);
        this.tvFilterTime.setTag(null);
        this.tvPoints.setTag(null);
        this.tvTracks.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
