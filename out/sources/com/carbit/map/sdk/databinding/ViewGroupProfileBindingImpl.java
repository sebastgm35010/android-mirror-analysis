package com.carbit.map.sdk.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewGroupProfileBindingImpl extends ViewGroupProfileBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final ImageView mboundView4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline_left, 10);
        sparseIntArray.put(R.id.guideline_right, 11);
    }

    public ViewGroupProfileBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        RecyclerView.Adapter adapter = this.mColorAdapter;
        String str = this.mNickName;
        long j8 = 5 & j7;
        long j9 = 6 & j7;
        boolean z6 = j9 != 0 ? !TextUtils.isEmpty(str) : false;
        if (j9 != 0) {
            this.btnSave.setEnabled(z6);
            TextViewBindingAdapter.setText(this.tvGroupNickname, str);
        }
        if ((j7 & 4) != 0) {
            TextView textView = this.btnSave;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.save));
            TextView textView2 = this.btnSave;
            BackgroundBindingAdapter.setViewBackground(textView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView2, R.color.btn_disable_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSave.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnSave, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSave.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnSave, R.color.btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSave.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView3 = this.btnSave;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView3, ViewDataBinding.getColorFromResource(textView3, R.color.btn_disable_text), null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnSave, R.color.btn_text)), null, null, null);
            View view = this.line1;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.line2;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            ConstraintLayout constraintLayout = this.mboundView0;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageView imageView = this.mboundView4;
            ViewBindingAdapter.setBackground(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_enter));
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setTitle(toolbarView, toolbarView.getResources().getString(R.string.group_profile_title));
            TextView textView4 = this.tvGroupColorLabel;
            TextViewBindingAdapter.setText(textView4, textView4.getResources().getString(R.string.group_your_location_color));
            TextView textView5 = this.tvGroupColorLabel;
            textView5.setTextColor(ViewDataBinding.getColorFromResource(textView5, R.color.text_1_color));
            TextView textView6 = this.tvGroupNickname;
            textView6.setTextColor(ViewDataBinding.getColorFromResource(textView6, R.color.text_2_color));
            TextView textView7 = this.tvGroupNicknameLabel;
            TextViewBindingAdapter.setText(textView7, textView7.getResources().getString(R.string.group_nickname));
            TextView textView8 = this.tvGroupNicknameLabel;
            textView8.setTextColor(ViewDataBinding.getColorFromResource(textView8, R.color.text_1_color));
        }
        if (j8 != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.recycler, adapter);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupProfileBinding
    public void setColorAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mColorAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.colorAdapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupProfileBinding
    public void setNickName(@Nullable String str) {
        this.mNickName = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.nickName);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.colorAdapter == i7) {
            setColorAdapter((RecyclerView.Adapter) obj);
        } else {
            if (BR.nickName != i7) {
                return false;
            }
            setNickName((String) obj);
        }
        return true;
    }

    private ViewGroupProfileBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[9], (Guideline) objArr[10], (Guideline) objArr[11], (View) objArr[5], (View) objArr[8], (RecyclerView) objArr[7], (ToolbarView) objArr[1], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.btnSave.setTag(null);
        this.line1.setTag(null);
        this.line2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[4];
        this.mboundView4 = imageView;
        imageView.setTag(null);
        this.recycler.setTag(null);
        this.toolbar.setTag(null);
        this.tvGroupColorLabel.setTag(null);
        this.tvGroupNickname.setTag(null);
        this.tvGroupNicknameLabel.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
