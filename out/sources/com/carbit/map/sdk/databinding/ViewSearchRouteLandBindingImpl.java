package com.carbit.map.sdk.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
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
import com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewSearchRouteLandBindingImpl extends ViewSearchRouteLandBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView2;

    @NonNull
    private final RecyclerView mboundView4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.map_view, 9);
        sparseIntArray.put(R.id.ll_router_mode, 10);
    }

    public ViewSearchRouteLandBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        Drawable drawable;
        String str;
        String name;
        Context context;
        int i7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mSelectByBike;
        RecyclerView.Adapter adapter = this.mAdapter;
        Boolean bool2 = this.mIsCollected;
        Boolean bool3 = this.mSelectByWalk;
        Boolean bool4 = this.mSelectByCar;
        SearchResultItem searchResultItem = this.mSearchRoute;
        Boolean bool5 = this.mShowImgRight;
        boolean zSafeUnbox = (j7 & 129) != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j8 = j7 & 132;
        if (j8 != 0) {
            boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(bool2);
            if (j8 != 0) {
                j7 |= zSafeUnbox2 ? 512L : 256L;
            }
            if (zSafeUnbox2) {
                context = this.toolbar.getContext();
                i7 = R.drawable.ic_btn_collect_selected;
            } else {
                context = this.toolbar.getContext();
                i7 = R.drawable.ic_btn_collect_normal;
            }
            drawable = AppCompatResources.getDrawable(context, i7);
        } else {
            drawable = null;
        }
        long j9 = j7 & 136;
        boolean zSafeUnbox3 = j9 != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        long j10 = j7 & 144;
        boolean zSafeUnbox4 = j10 != 0 ? ViewDataBinding.safeUnbox(bool4) : false;
        long j11 = j7 & 160;
        if (j11 == 0 || searchResultItem == null) {
            str = null;
            name = null;
        } else {
            String descriptionText = searchResultItem.getDescriptionText();
            name = searchResultItem.getName();
            str = descriptionText;
        }
        long j12 = j7 & 192;
        boolean zSafeUnbox5 = j12 != 0 ? ViewDataBinding.safeUnbox(bool5) : false;
        if ((129 & j7) != 0) {
            CommonBindingAdapter.selected(this.btnByBike, zSafeUnbox);
        }
        if ((128 & j7) != 0) {
            ImageButton imageButton = this.btnByBike;
            BackgroundBindingAdapter.setViewBackground(imageButton, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton, R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnByBike, R.color.router_type_select_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnByBike.getResources().getDimension(R.dimen.dp_6), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton2 = this.btnByBike;
            ImageViewBindingAdapter.setViewDrawable(imageButton2, AppCompatResources.getDrawable(imageButton2.getContext(), R.drawable.ic_route_by_bike_nor), null, null, null, null, null, AppCompatResources.getDrawable(this.btnByBike.getContext(), R.drawable.ic_route_by_bike_press), null, null);
            ImageButton imageButton3 = this.btnByCar;
            BackgroundBindingAdapter.setViewBackground(imageButton3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton3, R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnByCar, R.color.router_type_select_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnByCar.getResources().getDimension(R.dimen.dp_6), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton4 = this.btnByCar;
            ImageViewBindingAdapter.setViewDrawable(imageButton4, AppCompatResources.getDrawable(imageButton4.getContext(), R.drawable.ic_route_by_car_nor), null, null, null, null, null, AppCompatResources.getDrawable(this.btnByCar.getContext(), R.drawable.ic_route_by_car_press), null, null);
            ImageButton imageButton5 = this.btnByWalk;
            BackgroundBindingAdapter.setViewBackground(imageButton5, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton5, R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnByWalk, R.color.router_type_select_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnByWalk.getResources().getDimension(R.dimen.dp_6), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton6 = this.btnByWalk;
            ImageViewBindingAdapter.setViewDrawable(imageButton6, AppCompatResources.getDrawable(imageButton6.getContext(), R.drawable.ic_route_by_walk_nor), null, null, null, null, null, AppCompatResources.getDrawable(this.btnByWalk.getContext(), R.drawable.ic_route_by_walk_press), null, null);
            ConstraintLayout constraintLayout = this.mboundView0;
            ViewBindingAdapter.setBackground(constraintLayout, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)));
            View view = this.mboundView2;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            ConstraintLayout constraintLayout2 = this.rgRouterMode;
            ViewBindingAdapter.setBackground(constraintLayout2, AppCompatResources.getDrawable(constraintLayout2.getContext(), R.drawable.shape_route_by_bg));
            TextView textView = this.startNavi;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.go));
            TextView textView2 = this.startNavi;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.btn_text));
            TextView textView3 = this.startNavi;
            BackgroundBindingAdapter.setViewBackground(textView3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView3, R.color.btn_disable_bg)), 0, 0.0f, 0.0f, 0.0f, this.startNavi.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.startNavi, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.startNavi.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.startNavi, R.color.btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.startNavi.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ToolbarView toolbarView = this.toolbar;
            ViewBindingAdapter.setBackground(toolbarView, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(toolbarView, R.color.common_bg)));
        }
        if (j10 != 0) {
            CommonBindingAdapter.selected(this.btnByCar, zSafeUnbox4);
        }
        if (j9 != 0) {
            CommonBindingAdapter.selected(this.btnByWalk, zSafeUnbox3);
        }
        if ((130 & j7) != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.mboundView4, adapter);
        }
        if ((j7 & 132) != 0) {
            ToolbarViewAdapter.setImageRight(this.toolbar, drawable);
        }
        if (j12 != 0) {
            ToolbarViewAdapter.setShowImageRight(this.toolbar, zSafeUnbox5);
        }
        if (j11 != 0) {
            ToolbarViewAdapter.setSubTitle(this.toolbar, str);
            ToolbarViewAdapter.setTitle(this.toolbar, name);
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
            this.mDirtyFlags = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchRouteLandBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchRouteLandBinding
    public void setIsCollected(@Nullable Boolean bool) {
        this.mIsCollected = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.isCollected);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchRouteLandBinding
    public void setSearchRoute(@Nullable SearchResultItem searchResultItem) {
        this.mSearchRoute = searchResultItem;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.searchRoute);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchRouteLandBinding
    public void setSelectByBike(@Nullable Boolean bool) {
        this.mSelectByBike = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.select_by_bike);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchRouteLandBinding
    public void setSelectByCar(@Nullable Boolean bool) {
        this.mSelectByCar = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.select_by_car);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchRouteLandBinding
    public void setSelectByWalk(@Nullable Boolean bool) {
        this.mSelectByWalk = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.select_by_walk);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchRouteLandBinding
    public void setShowImgRight(@Nullable Boolean bool) {
        this.mShowImgRight = bool;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.show_img_right);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.select_by_bike == i7) {
            setSelectByBike((Boolean) obj);
        } else if (BR.adapter == i7) {
            setAdapter((RecyclerView.Adapter) obj);
        } else if (BR.isCollected == i7) {
            setIsCollected((Boolean) obj);
        } else if (BR.select_by_walk == i7) {
            setSelectByWalk((Boolean) obj);
        } else if (BR.select_by_car == i7) {
            setSelectByCar((Boolean) obj);
        } else if (BR.searchRoute == i7) {
            setSearchRoute((SearchResultItem) obj);
        } else {
            if (BR.show_img_right != i7) {
                return false;
            }
            setShowImgRight((Boolean) obj);
        }
        return true;
    }

    private ViewSearchRouteLandBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[7], (ImageButton) objArr[6], (ImageButton) objArr[8], (LinearLayout) objArr[10], (MapView) objArr[9], (ConstraintLayout) objArr[5], (TextView) objArr[3], (ToolbarView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.btnByBike.setTag(null);
        this.btnByCar.setTag(null);
        this.btnByWalk.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[2];
        this.mboundView2 = view2;
        view2.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[4];
        this.mboundView4 = recyclerView;
        recyclerView.setTag(null);
        this.rgRouterMode.setTag(null);
        this.startNavi.setTag(null);
        this.toolbar.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
