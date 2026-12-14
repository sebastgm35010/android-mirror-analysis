package com.carbit.map.sdk.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ItemGroupMemberBindingImpl extends ItemGroupMemberBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    public ItemGroupMemberBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        boolean z6;
        String string;
        boolean zSafeUnbox3;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mMe;
        Boolean bool2 = this.mNoGps;
        String str = this.mNickName;
        Boolean bool3 = this.mSelected;
        long j8 = j7 & 19;
        boolean z7 = false;
        if (j8 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j8 != 0) {
                j7 = zSafeUnbox ? j7 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : j7 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
            }
        } else {
            zSafeUnbox = false;
        }
        long j9 = j7 & 27;
        if (j9 != 0) {
            zSafeUnbox2 = ViewDataBinding.safeUnbox(bool3);
            if (j9 != 0) {
                j7 = zSafeUnbox2 ? j7 | 1024 : j7 | 512;
            }
        } else {
            zSafeUnbox2 = false;
        }
        if ((j7 & 512) != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if ((j7 & 19) != 0) {
                j7 = zSafeUnbox ? j7 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : j7 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
            }
        }
        long j10 = j7 & 27;
        if (j10 != 0) {
            z6 = zSafeUnbox2 ? true : zSafeUnbox;
            if (j10 != 0) {
                j7 |= z6 ? 64L : 32L;
            }
        } else {
            z6 = false;
        }
        String str2 = null;
        if ((j7 & 2080) != 0) {
            zSafeUnbox3 = ViewDataBinding.safeUnbox(bool2);
            if ((j7 & PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) != 0) {
                j7 |= zSafeUnbox3 ? 256L : 128L;
            }
            if ((PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH & j7) != 0) {
                string = this.tvFollow.getResources().getString(zSafeUnbox3 ? R.string.group_gps_weak : R.string.group_following);
            } else {
                string = null;
            }
        } else {
            string = null;
            zSafeUnbox3 = false;
        }
        long j11 = j7 & 27;
        if (j11 != 0) {
            z7 = z6 ? true : zSafeUnbox3;
        }
        boolean z8 = z7;
        long j12 = 19 & j7;
        if (j12 != 0) {
            if (zSafeUnbox) {
                string = this.tvFollow.getResources().getString(R.string.group_me);
            }
            str2 = string;
        }
        if ((24 & j7) != 0) {
            CommonBindingAdapter.selected(this.ivAvatar, zSafeUnbox2);
        }
        if ((16 & j7) != 0) {
            ImageView imageView = this.ivAvatar;
            BackgroundBindingAdapter.setViewBackground(imageView, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView, android.R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, ViewDataBinding.getColorFromResource(this.ivAvatar, R.color.tab_selected_bg), this.ivAvatar.getResources().getDimension(R.dimen.dp_2), 0.0f, 0.0f, this.ivAvatar.getResources().getDimension(R.dimen.dp_29), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView = this.tvFollow;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.tab_selected_text));
            TextView textView2 = this.tvFollow;
            BackgroundBindingAdapter.setViewBackground(textView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView2, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvFollow.getResources().getDimension(R.dimen.dp_9), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView3 = this.tvNickname;
            textView3.setTextColor(ViewDataBinding.getColorFromResource(textView3, R.color.text_1_color));
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.tvFollow, str2);
        }
        if (j11 != 0) {
            CommonBindingAdapter.visibleOrGone(this.tvFollow, z8);
        }
        if ((j7 & 20) != 0) {
            TextViewBindingAdapter.setText(this.tvNickname, str);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ItemGroupMemberBinding
    public void setMe(@Nullable Boolean bool) {
        this.mMe = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.f1927me);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemGroupMemberBinding
    public void setNickName(@Nullable String str) {
        this.mNickName = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.nickName);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemGroupMemberBinding
    public void setNoGps(@Nullable Boolean bool) {
        this.mNoGps = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.noGps);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemGroupMemberBinding
    public void setSelected(@Nullable Boolean bool) {
        this.mSelected = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.selected);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.f1927me == i7) {
            setMe((Boolean) obj);
        } else if (BR.noGps == i7) {
            setNoGps((Boolean) obj);
        } else if (BR.nickName == i7) {
            setNickName((String) obj);
        } else {
            if (BR.selected != i7) {
                return false;
            }
            setSelected((Boolean) obj);
        }
        return true;
    }

    private ItemGroupMemberBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.ivAvatar.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvFollow.setTag(null);
        this.tvNickname.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
