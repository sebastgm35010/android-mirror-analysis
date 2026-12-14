package com.carbit.map.sdk.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.enums.DistanceUnitType;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.SkinType;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ViewSettingBindingImpl extends ViewSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final Group mboundView11;

    @NonNull
    private final Group mboundView15;

    @NonNull
    private final Group mboundView19;

    @NonNull
    private final Group mboundView23;

    @NonNull
    private final Group mboundView33;

    @NonNull
    private final Group mboundView39;

    @NonNull
    private final Group mboundView45;

    @NonNull
    private final Group mboundView49;

    @NonNull
    private final Group mboundView53;

    @NonNull
    private final Group mboundView7;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cl_root, 54);
        sparseIntArray.put(R.id.guideline_left, 55);
        sparseIntArray.put(R.id.guideline_center, 56);
        sparseIntArray.put(R.id.guideline_right, 57);
        sparseIntArray.put(R.id.v_rights, 58);
        sparseIntArray.put(R.id.v_update, 59);
        sparseIntArray.put(R.id.v_about, 60);
        sparseIntArray.put(R.id.vg_next, 61);
    }

    public ViewSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 62, sIncludes, sViewsWithIds));
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x022b  */
    /* JADX WARN: Code duplicated, block: B:130:0x022f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0231  */
    /* JADX WARN: Code duplicated, block: B:133:0x0237  */
    /* JADX WARN: Code duplicated, block: B:134:0x023b  */
    /* JADX WARN: Code duplicated, block: B:140:0x024f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x0259  */
    /* JADX WARN: Code duplicated, block: B:146:0x025d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x025f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0267  */
    /* JADX WARN: Code duplicated, block: B:150:0x026b  */
    /* JADX WARN: Code duplicated, block: B:156:0x027f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0287 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0289  */
    /* JADX WARN: Code duplicated, block: B:162:0x028d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x028f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0295  */
    /* JADX WARN: Code duplicated, block: B:166:0x0299  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:175:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:179:0x02bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x02be  */
    /* JADX WARN: Code duplicated, block: B:183:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:187:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:194:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:195:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:198:0x0304  */
    /* JADX WARN: Code duplicated, block: B:199:0x11fd  */
    /* JADX WARN: Code duplicated, block: B:202:0x1209  */
    /* JADX WARN: Code duplicated, block: B:204:0x1210  */
    /* JADX WARN: Code duplicated, block: B:207:0x1222  */
    /* JADX WARN: Code duplicated, block: B:210:0x124c  */
    /* JADX WARN: Code duplicated, block: B:213:0x1257  */
    /* JADX WARN: Code duplicated, block: B:216:0x1262  */
    /* JADX WARN: Code duplicated, block: B:219:0x126d  */
    /* JADX WARN: Code duplicated, block: B:222:0x1278  */
    /* JADX WARN: Code duplicated, block: B:225:0x1283  */
    /* JADX WARN: Code duplicated, block: B:228:0x1290  */
    /* JADX WARN: Code duplicated, block: B:231:0x129d  */
    /* JADX WARN: Code duplicated, block: B:234:0x12aa  */
    /* JADX WARN: Code duplicated, block: B:237:0x12b7  */
    /* JADX WARN: Code duplicated, block: B:240:0x12c4  */
    /* JADX WARN: Code duplicated, block: B:243:0x12d1  */
    /* JADX WARN: Code duplicated, block: B:246:0x12e0  */
    /* JADX WARN: Code duplicated, block: B:249:0x12ef  */
    /* JADX WARN: Code duplicated, block: B:252:0x12fc  */
    /* JADX WARN: Code duplicated, block: B:255:0x131b  */
    /* JADX WARN: Code duplicated, block: B:258:0x132a  */
    /* JADX WARN: Code duplicated, block: B:261:0x1337  */
    /* JADX WARN: Code duplicated, block: B:268:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        long j8;
        boolean z17;
        long j9;
        boolean z18;
        long j10;
        boolean z19;
        long j11;
        boolean z20;
        boolean z21;
        long j12;
        boolean z22;
        boolean z23;
        boolean z24;
        long j13;
        long j14;
        long j15;
        long j16;
        boolean z25;
        boolean z26;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        MapStyle mapStyle = this.mMapStyle;
        Boolean bool = this.mShowDistanceUnit;
        Boolean bool2 = this.mShowRights;
        Boolean bool3 = this.mShowChangeSkin;
        Boolean bool4 = this.mShowVoice;
        String str = this.mTitle;
        DistanceUnitType distanceUnitType = this.mDistanceUnit;
        Boolean bool5 = this.mTrafficSwitch;
        Boolean bool6 = this.mShow3D;
        String str2 = this.mRightsLabel;
        Boolean bool7 = this.mShowAutoTrack;
        SkinType skinType = this.mSkinType;
        Boolean bool8 = this.mMap3DSwitch;
        Boolean bool9 = this.mAutoTrackSwitch;
        RecyclerView.Adapter adapter = this.mAdapter;
        String str3 = this.mRightsTime;
        Boolean bool10 = this.mShowUpdate;
        Boolean bool11 = this.mShowAbout;
        Boolean bool12 = this.mVoiceSwitch;
        Boolean bool13 = this.mShowMapStyle;
        Boolean bool14 = this.mShowTraffic;
        long j17 = j7 & 2621441;
        boolean z27 = false;
        if (j17 != 0) {
            if ((j7 & 2097153) != 0) {
                z26 = mapStyle == MapStyle.SATELLITE;
                z25 = mapStyle == MapStyle.OUTDOORS;
            } else {
                z25 = false;
                z26 = false;
            }
            z6 = mapStyle == MapStyle.DEFAULT;
            if (j17 != 0) {
                j7 = z6 ? j7 | 536870912 : j7 | 268435456;
            }
            z8 = z25;
            z7 = z26;
        } else {
            bool14 = bool14;
            z6 = false;
            z7 = false;
            z8 = false;
        }
        boolean zSafeUnbox = (j7 & 2097154) != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        boolean zSafeUnbox2 = (j7 & 2097156) != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        boolean zSafeUnbox3 = (j7 & 2097160) != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        boolean zSafeUnbox4 = (j7 & 2097168) != 0 ? ViewDataBinding.safeUnbox(bool4) : false;
        if ((j7 & 2097216) != 0) {
            boolean z28 = distanceUnitType == DistanceUnitType.METRIC;
            boolean z29 = distanceUnitType == DistanceUnitType.AUTOMATIC;
            z11 = distanceUnitType == DistanceUnitType.IMPERIAL;
            z10 = z28;
            z9 = z29;
        } else {
            z9 = false;
            z10 = false;
            z11 = false;
        }
        boolean zSafeUnbox5 = (j7 & 2097280) != 0 ? ViewDataBinding.safeUnbox(bool5) : false;
        boolean zSafeUnbox6 = (j7 & 2097408) != 0 ? ViewDataBinding.safeUnbox(bool6) : false;
        boolean zSafeUnbox7 = (j7 & 2098176) != 0 ? ViewDataBinding.safeUnbox(bool7) : false;
        if ((j7 & 2099200) != 0) {
            boolean z30 = skinType == SkinType.AUTOMATIC;
            boolean z31 = skinType == SkinType.DARK;
            z12 = skinType == SkinType.LIGHT;
            z13 = z30;
            z14 = z31;
        } else {
            z12 = false;
            z13 = false;
            z14 = false;
        }
        boolean zSafeUnbox8 = (j7 & 2101248) != 0 ? ViewDataBinding.safeUnbox(bool8) : false;
        boolean zSafeUnbox9 = (j7 & 2105344) != 0 ? ViewDataBinding.safeUnbox(bool9) : false;
        boolean zSafeUnbox10 = (j7 & 2162688) != 0 ? ViewDataBinding.safeUnbox(bool10) : false;
        boolean zSafeUnbox11 = (j7 & 2228224) != 0 ? ViewDataBinding.safeUnbox(bool11) : false;
        boolean zSafeUnbox12 = (j7 & 2359296) != 0 ? ViewDataBinding.safeUnbox(bool12) : false;
        boolean zSafeUnbox13 = (j7 & 2621440) != 0 ? ViewDataBinding.safeUnbox(bool13) : false;
        boolean zSafeUnbox14 = (j7 & 3145728) != 0 ? ViewDataBinding.safeUnbox(bool14) : false;
        if ((j7 & 268435456) != 0) {
            z15 = zSafeUnbox10;
            if (mapStyle == MapStyle.BLUE) {
                z16 = true;
            }
            j8 = j7 & 2621441;
            if (j8 != 0) {
                if (z6) {
                    z16 = true;
                }
                if (j8 != 0) {
                    if (z16) {
                        j16 = 134217728;
                    } else {
                        j16 = 67108864;
                    }
                    j7 |= j16;
                }
            } else {
                z16 = false;
            }
            if ((j7 & 67108864) == 0 && mapStyle == MapStyle.BRIGHT) {
                z17 = true;
            } else {
                z17 = false;
            }
            j9 = j7 & 2621441;
            if (j9 != 0) {
                if (z16) {
                    z17 = true;
                }
                if (j9 != 0) {
                    if (z17) {
                        j15 = 2147483648L;
                    } else {
                        j15 = TwinSpaceCacheUtils.STORAGE_UNIT_G;
                    }
                    j7 |= j15;
                }
            } else {
                z17 = false;
            }
            if ((j7 & TwinSpaceCacheUtils.STORAGE_UNIT_G) == 0 && mapStyle == MapStyle.GOLDEN) {
                z18 = true;
            } else {
                z18 = false;
            }
            j10 = j7 & 2621441;
            if (j10 != 0) {
                if (z17) {
                    z18 = true;
                }
                if (j10 != 0) {
                    if (z18) {
                        j14 = 33554432;
                    } else {
                        j14 = 16777216;
                    }
                    j7 |= j14;
                }
            } else {
                z18 = false;
            }
            if ((j7 & 16777216) == 0 && mapStyle == MapStyle.PINK) {
                z19 = true;
            } else {
                z19 = false;
            }
            j11 = j7 & 2621441;
            if (j11 != 0) {
                z24 = z18 ? true : z19;
                if (j11 != 0) {
                    if (z24) {
                        j13 = 8388608;
                    } else {
                        j13 = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
                    }
                    j7 |= j13;
                }
                z20 = z24;
            } else {
                z20 = false;
            }
            if ((j7 & 8388608) != 0) {
                zSafeUnbox13 = ViewDataBinding.safeUnbox(bool13);
            }
            z21 = zSafeUnbox13;
            j12 = j7 & 2621441;
            if (j12 != 0 && z20) {
                z27 = z21;
            }
            z22 = zSafeUnbox;
            z23 = z27;
            if ((j7 & 2101248) != 0) {
                CommonBindingAdapter.selected(this.iv3dSwitch, zSafeUnbox8);
            }
            if ((j7 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) != 0) {
                ImageView imageView = this.iv3dSwitch;
                BackgroundBindingAdapter.setViewBackground(imageView, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.iv3dSwitch.getContext(), R.drawable.ic_switch_on));
                ImageView imageView2 = this.ivAboutArrow;
                ViewBindingAdapter.setBackground(imageView2, AppCompatResources.getDrawable(imageView2.getContext(), R.drawable.ic_enter));
                ImageView imageView3 = this.ivAutoTrackSwitch;
                BackgroundBindingAdapter.setViewBackground(imageView3, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView3.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.ivAutoTrackSwitch.getContext(), R.drawable.ic_switch_on));
                ImageView imageView4 = this.ivRightsArrow;
                ViewBindingAdapter.setBackground(imageView4, AppCompatResources.getDrawable(imageView4.getContext(), R.drawable.ic_enter));
                ImageView imageView5 = this.ivStyleArrow;
                ImageViewBindingAdapter.setImageDrawable(imageView5, AppCompatResources.getDrawable(imageView5.getContext(), R.drawable.ic_up_arrow));
                ImageView imageView6 = this.ivStyleSatellite;
                ImageViewBindingAdapter.setImageDrawable(imageView6, AppCompatResources.getDrawable(imageView6.getContext(), R.drawable.img_satellite));
                ImageView imageView7 = this.ivStyleSatellite;
                BackgroundBindingAdapter.setViewBackground(imageView7, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView7, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.ivStyleSatellite.getResources().getDimension(R.dimen.dp_12), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                ImageView imageView8 = this.ivStyleStreet;
                ImageViewBindingAdapter.setImageDrawable(imageView8, AppCompatResources.getDrawable(imageView8.getContext(), R.drawable.img_default));
                ImageView imageView9 = this.ivStyleStreet;
                BackgroundBindingAdapter.setViewBackground(imageView9, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView9, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.ivStyleStreet.getResources().getDimension(R.dimen.dp_12), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                ImageView imageView10 = this.ivStyleTerrain;
                ImageViewBindingAdapter.setImageDrawable(imageView10, AppCompatResources.getDrawable(imageView10.getContext(), R.drawable.img_terrain));
                ImageView imageView11 = this.ivStyleTerrain;
                BackgroundBindingAdapter.setViewBackground(imageView11, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView11, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.ivStyleTerrain.getResources().getDimension(R.dimen.dp_12), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                ImageView imageView12 = this.ivTrafficSwitch;
                BackgroundBindingAdapter.setViewBackground(imageView12, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView12.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.ivTrafficSwitch.getContext(), R.drawable.ic_switch_on));
                ImageView imageView13 = this.ivUpdateArrow;
                ViewBindingAdapter.setBackground(imageView13, AppCompatResources.getDrawable(imageView13.getContext(), R.drawable.ic_enter));
                ImageView imageView14 = this.ivVoiceSwitch;
                BackgroundBindingAdapter.setViewBackground(imageView14, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView14.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.ivVoiceSwitch.getContext(), R.drawable.ic_switch_on));
                ConstraintLayout constraintLayout = this.mboundView0;
                ViewBindingAdapter.setBackground(constraintLayout, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)));
                RecyclerView recyclerView = this.rvMapStyle;
                BackgroundBindingAdapter.setViewBackground(recyclerView, 0, null, ViewDataBinding.getColorFromResource(recyclerView, R.color.line_bg), this.rvMapStyle.getResources().getDimension(R.dimen.dp_1_5), 0.0f, 0.0f, this.rvMapStyle.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                TextView textView = this.tvAbout;
                TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.setting_about));
                TextView textView2 = this.tvAbout;
                textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.text_1_color));
                TextView textView3 = this.tvAutoTrackTitle;
                TextViewBindingAdapter.setText(textView3, textView3.getResources().getString(R.string.auto_track_label));
                TextView textView4 = this.tvAutoTrackTitle;
                textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.text_1_color));
                TextView textView5 = this.tvDistanceUnitAutomatic;
                TextViewBindingAdapter.setText(textView5, textView5.getResources().getString(R.string.distance_unit_automatic));
                TextView textView6 = this.tvDistanceUnitAutomatic;
                BackgroundBindingAdapter.setViewBackground(textView6, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView6, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitAutomatic.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitAutomatic, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitAutomatic.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                TextView textView7 = this.tvDistanceUnitAutomatic;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView7, ViewDataBinding.getColorFromResource(textView7, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitAutomatic, R.color.tab_selected_text)));
                TextView textView8 = this.tvDistanceUnitKm;
                TextViewBindingAdapter.setText(textView8, textView8.getResources().getString(R.string.distance_unit_metric));
                TextView textView9 = this.tvDistanceUnitKm;
                BackgroundBindingAdapter.setViewBackground(textView9, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView9, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitKm.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitKm, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitKm.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                TextView textView10 = this.tvDistanceUnitKm;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView10, ViewDataBinding.getColorFromResource(textView10, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitKm, R.color.tab_selected_text)));
                TextView textView11 = this.tvDistanceUnitMi;
                TextViewBindingAdapter.setText(textView11, textView11.getResources().getString(R.string.distance_unit_imperial));
                TextView textView12 = this.tvDistanceUnitMi;
                BackgroundBindingAdapter.setViewBackground(textView12, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView12, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitMi.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitMi, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitMi.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                TextView textView13 = this.tvDistanceUnitMi;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView13, ViewDataBinding.getColorFromResource(textView13, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitMi, R.color.tab_selected_text)));
                TextView textView14 = this.tvDistanceUnitTitle;
                TextViewBindingAdapter.setText(textView14, textView14.getResources().getString(R.string.distance_unit_label));
                TextView textView15 = this.tvDistanceUnitTitle;
                textView15.setTextColor(ViewDataBinding.getColorFromResource(textView15, R.color.text_1_color));
                TextView textView16 = this.tvMap3dTitle;
                TextViewBindingAdapter.setText(textView16, textView16.getResources().getString(R.string.three_label));
                TextView textView17 = this.tvMap3dTitle;
                textView17.setTextColor(ViewDataBinding.getColorFromResource(textView17, R.color.text_1_color));
                TextView textView18 = this.tvMapStyleTitle;
                TextViewBindingAdapter.setText(textView18, textView18.getResources().getString(R.string.map_type_label));
                TextView textView19 = this.tvMapStyleTitle;
                textView19.setTextColor(ViewDataBinding.getColorFromResource(textView19, R.color.text_1_color));
                TextView textView20 = this.tvMapTrafficTitle;
                TextViewBindingAdapter.setText(textView20, textView20.getResources().getString(R.string.traffic_label));
                TextView textView21 = this.tvMapTrafficTitle;
                textView21.setTextColor(ViewDataBinding.getColorFromResource(textView21, R.color.text_1_color));
                TextView textView22 = this.tvMapVoiceTitle;
                TextViewBindingAdapter.setText(textView22, textView22.getResources().getString(R.string.voice_label));
                TextView textView23 = this.tvMapVoiceTitle;
                textView23.setTextColor(ViewDataBinding.getColorFromResource(textView23, R.color.text_1_color));
                TextView textView24 = this.tvRightsEndLabel;
                textView24.setTextColor(ViewDataBinding.getColorFromResource(textView24, R.color.text_1_color));
                TextView textView25 = this.tvRightsEndTime;
                textView25.setTextColor(ViewDataBinding.getColorFromResource(textView25, R.color.text_2_color));
                TextView textView26 = this.tvRightsPay;
                TextViewBindingAdapter.setText(textView26, textView26.getResources().getString(R.string.rights_pay));
                TextView textView27 = this.tvRightsPay;
                textView27.setTextColor(ViewDataBinding.getColorFromResource(textView27, R.color.text_2_color));
                TextView textView28 = this.tvSkinAutomatic;
                TextViewBindingAdapter.setText(textView28, textView28.getResources().getString(R.string.skin_automatic));
                TextView textView29 = this.tvSkinAutomatic;
                BackgroundBindingAdapter.setViewBackground(textView29, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView29, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinAutomatic.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinAutomatic, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinAutomatic.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                TextView textView30 = this.tvSkinAutomatic;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView30, ViewDataBinding.getColorFromResource(textView30, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinAutomatic, R.color.tab_selected_text)));
                TextView textView31 = this.tvSkinDay;
                TextViewBindingAdapter.setText(textView31, textView31.getResources().getString(R.string.skin_day));
                TextView textView32 = this.tvSkinDay;
                BackgroundBindingAdapter.setViewBackground(textView32, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView32, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinDay.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinDay, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinDay.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                TextView textView33 = this.tvSkinDay;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView33, ViewDataBinding.getColorFromResource(textView33, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinDay, R.color.tab_selected_text)));
                TextView textView34 = this.tvSkinNight;
                TextViewBindingAdapter.setText(textView34, textView34.getResources().getString(R.string.skin_night));
                TextView textView35 = this.tvSkinNight;
                BackgroundBindingAdapter.setViewBackground(textView35, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView35, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinNight.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinNight, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinNight.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
                TextView textView36 = this.tvSkinNight;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView36, ViewDataBinding.getColorFromResource(textView36, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinNight, R.color.tab_selected_text)));
                TextView textView37 = this.tvSkinTitle;
                TextViewBindingAdapter.setText(textView37, textView37.getResources().getString(R.string.skin_mode_label));
                TextView textView38 = this.tvSkinTitle;
                textView38.setTextColor(ViewDataBinding.getColorFromResource(textView38, R.color.text_1_color));
                TextView textView39 = this.tvStyleSatellite;
                TextViewBindingAdapter.setText(textView39, textView39.getResources().getString(R.string.satellite_label));
                TextView textView40 = this.tvStyleSatellite;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView40, ViewDataBinding.getColorFromResource(textView40, R.color.text_1_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvStyleSatellite, R.color.tab_selected_bg)));
                TextView textView41 = this.tvStyleStreet;
                TextViewBindingAdapter.setText(textView41, textView41.getResources().getString(R.string.default_label));
                TextView textView42 = this.tvStyleStreet;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView42, ViewDataBinding.getColorFromResource(textView42, R.color.text_1_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvStyleStreet, R.color.tab_selected_bg)));
                TextView textView43 = this.tvStyleTerrain;
                TextViewBindingAdapter.setText(textView43, textView43.getResources().getString(R.string.terrain_label));
                TextView textView44 = this.tvStyleTerrain;
                com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView44, ViewDataBinding.getColorFromResource(textView44, R.color.text_1_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvStyleTerrain, R.color.tab_selected_bg)));
                TextView textView45 = this.tvUpdate;
                TextViewBindingAdapter.setText(textView45, textView45.getResources().getString(R.string.setting_update));
                TextView textView46 = this.tvUpdate;
                textView46.setTextColor(ViewDataBinding.getColorFromResource(textView46, R.color.text_1_color));
                View view = this.v3dTitle;
                ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
                View view2 = this.vAboutLine;
                ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
                View view3 = this.vAutoTrack;
                ViewBindingAdapter.setBackground(view3, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view3, R.color.line_bg)));
                View view4 = this.vDistanceLine;
                ViewBindingAdapter.setBackground(view4, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view4, R.color.line_bg)));
                View view5 = this.vRightsLine;
                ViewBindingAdapter.setBackground(view5, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view5, R.color.line_bg)));
                View view6 = this.vSkinLine;
                ViewBindingAdapter.setBackground(view6, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view6, R.color.line_bg)));
                View view7 = this.vTrafficTitle;
                ViewBindingAdapter.setBackground(view7, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view7, R.color.line_bg)));
                View view8 = this.vUpdateLine;
                ViewBindingAdapter.setBackground(view8, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view8, R.color.line_bg)));
                View view9 = this.vVoiceTitle;
                ViewBindingAdapter.setBackground(view9, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view9, R.color.line_bg)));
            }
            if ((j7 & 2105344) != 0) {
                CommonBindingAdapter.selected(this.ivAutoTrackSwitch, zSafeUnbox9);
            }
            if (j12 != 0) {
                CommonBindingAdapter.visibleOrGone(this.ivStyleArrow, z23);
                CommonBindingAdapter.visibleOrGone(this.rvMapStyle, z23);
            }
            if ((j7 & 2097153) != 0) {
                boolean z32 = z7;
                CommonBindingAdapter.selected(this.ivStyleSatellite, z32);
                CommonBindingAdapter.selected(this.ivStyleStreet, z20);
                boolean z33 = z8;
                CommonBindingAdapter.selected(this.ivStyleTerrain, z33);
                CommonBindingAdapter.selected(this.tvStyleSatellite, z32);
                CommonBindingAdapter.selected(this.tvStyleStreet, z20);
                CommonBindingAdapter.selected(this.tvStyleTerrain, z33);
            }
            if ((j7 & 2097280) != 0) {
                CommonBindingAdapter.selected(this.ivTrafficSwitch, zSafeUnbox5);
            }
            if ((j7 & 2359296) != 0) {
                CommonBindingAdapter.selected(this.ivVoiceSwitch, zSafeUnbox12);
            }
            if ((j7 & 2097168) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView11, zSafeUnbox4);
            }
            if ((j7 & 3145728) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView15, zSafeUnbox14);
            }
            if ((j7 & 2097408) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView19, zSafeUnbox6);
            }
            if ((j7 & 2098176) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView23, zSafeUnbox7);
            }
            if ((j7 & 2621440) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView33, z21);
            }
            if ((j7 & 2097160) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView39, zSafeUnbox3);
            }
            if ((j7 & 2097154) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView45, z22);
            }
            if ((j7 & 2162688) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView49, z15);
            }
            if ((j7 & 2228224) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView53, zSafeUnbox11);
            }
            if ((j7 & 2097156) != 0) {
                CommonBindingAdapter.visibleOrGone(this.mboundView7, zSafeUnbox2);
            }
            if ((2113536 & j7) != 0) {
                RecyclerViewBindingAdapter.setAdapter(this.rvMapStyle, adapter);
            }
            if ((2097184 & j7) != 0) {
                ToolbarViewAdapter.setTitle(this.toolbar, str);
            }
            if ((j7 & 2097216) != 0) {
                CommonBindingAdapter.selected(this.tvDistanceUnitAutomatic, z9);
                CommonBindingAdapter.selected(this.tvDistanceUnitKm, z10);
                CommonBindingAdapter.selected(this.tvDistanceUnitMi, z11);
            }
            if ((2097664 & j7) != 0) {
                TextViewBindingAdapter.setText(this.tvRightsEndLabel, str2);
            }
            if ((2129920 & j7) != 0) {
                TextViewBindingAdapter.setText(this.tvRightsEndTime, str3);
            }
            if ((j7 & 2099200) != 0) {
                CommonBindingAdapter.selected(this.tvSkinAutomatic, z13);
                CommonBindingAdapter.selected(this.tvSkinDay, z12);
                CommonBindingAdapter.selected(this.tvSkinNight, z14);
            }
        }
        z15 = zSafeUnbox10;
        z16 = false;
        j8 = j7 & 2621441;
        if (j8 != 0) {
            if (z6) {
                z16 = true;
            }
            if (j8 != 0) {
                if (z16) {
                    j16 = 134217728;
                } else {
                    j16 = 67108864;
                }
                j7 |= j16;
            }
        } else {
            z16 = false;
        }
        if ((j7 & 67108864) == 0) {
            z17 = false;
        } else {
            z17 = false;
        }
        j9 = j7 & 2621441;
        if (j9 != 0) {
            if (z16) {
                z17 = true;
            }
            if (j9 != 0) {
                if (z17) {
                    j15 = 2147483648L;
                } else {
                    j15 = TwinSpaceCacheUtils.STORAGE_UNIT_G;
                }
                j7 |= j15;
            }
        } else {
            z17 = false;
        }
        if ((j7 & TwinSpaceCacheUtils.STORAGE_UNIT_G) == 0) {
            z18 = false;
        } else {
            z18 = false;
        }
        j10 = j7 & 2621441;
        if (j10 != 0) {
            if (z17) {
                z18 = true;
            }
            if (j10 != 0) {
                if (z18) {
                    j14 = 33554432;
                } else {
                    j14 = 16777216;
                }
                j7 |= j14;
            }
        } else {
            z18 = false;
        }
        if ((j7 & 16777216) == 0) {
            z19 = false;
        } else {
            z19 = false;
        }
        j11 = j7 & 2621441;
        if (j11 != 0) {
            if (z18) {
            }
            if (j11 != 0) {
                if (z24) {
                    j13 = 8388608;
                } else {
                    j13 = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
                }
                j7 |= j13;
            }
            z20 = z24;
        } else {
            z20 = false;
        }
        if ((j7 & 8388608) != 0) {
            zSafeUnbox13 = ViewDataBinding.safeUnbox(bool13);
        }
        z21 = zSafeUnbox13;
        j12 = j7 & 2621441;
        if (j12 != 0) {
            z27 = z21;
        }
        z22 = zSafeUnbox;
        z23 = z27;
        if ((j7 & 2101248) != 0) {
            CommonBindingAdapter.selected(this.iv3dSwitch, zSafeUnbox8);
        }
        if ((j7 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) != 0) {
            ImageView imageView15 = this.iv3dSwitch;
            BackgroundBindingAdapter.setViewBackground(imageView15, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView15.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.iv3dSwitch.getContext(), R.drawable.ic_switch_on));
            ImageView imageView16 = this.ivAboutArrow;
            ViewBindingAdapter.setBackground(imageView16, AppCompatResources.getDrawable(imageView16.getContext(), R.drawable.ic_enter));
            ImageView imageView17 = this.ivAutoTrackSwitch;
            BackgroundBindingAdapter.setViewBackground(imageView17, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView17.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.ivAutoTrackSwitch.getContext(), R.drawable.ic_switch_on));
            ImageView imageView18 = this.ivRightsArrow;
            ViewBindingAdapter.setBackground(imageView18, AppCompatResources.getDrawable(imageView18.getContext(), R.drawable.ic_enter));
            ImageView imageView19 = this.ivStyleArrow;
            ImageViewBindingAdapter.setImageDrawable(imageView19, AppCompatResources.getDrawable(imageView19.getContext(), R.drawable.ic_up_arrow));
            ImageView imageView20 = this.ivStyleSatellite;
            ImageViewBindingAdapter.setImageDrawable(imageView20, AppCompatResources.getDrawable(imageView20.getContext(), R.drawable.img_satellite));
            ImageView imageView21 = this.ivStyleSatellite;
            BackgroundBindingAdapter.setViewBackground(imageView21, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView21, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.ivStyleSatellite.getResources().getDimension(R.dimen.dp_12), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageView imageView22 = this.ivStyleStreet;
            ImageViewBindingAdapter.setImageDrawable(imageView22, AppCompatResources.getDrawable(imageView22.getContext(), R.drawable.img_default));
            ImageView imageView23 = this.ivStyleStreet;
            BackgroundBindingAdapter.setViewBackground(imageView23, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView23, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.ivStyleStreet.getResources().getDimension(R.dimen.dp_12), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageView imageView110 = this.ivStyleTerrain;
            ImageViewBindingAdapter.setImageDrawable(imageView110, AppCompatResources.getDrawable(imageView110.getContext(), R.drawable.img_terrain));
            ImageView imageView111 = this.ivStyleTerrain;
            BackgroundBindingAdapter.setViewBackground(imageView111, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView111, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.ivStyleTerrain.getResources().getDimension(R.dimen.dp_12), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageView imageView112 = this.ivTrafficSwitch;
            BackgroundBindingAdapter.setViewBackground(imageView112, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView112.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.ivTrafficSwitch.getContext(), R.drawable.ic_switch_on));
            ImageView imageView113 = this.ivUpdateArrow;
            ViewBindingAdapter.setBackground(imageView113, AppCompatResources.getDrawable(imageView113.getContext(), R.drawable.ic_enter));
            ImageView imageView114 = this.ivVoiceSwitch;
            BackgroundBindingAdapter.setViewBackground(imageView114, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView114.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.ivVoiceSwitch.getContext(), R.drawable.ic_switch_on));
            ConstraintLayout constraintLayout2 = this.mboundView0;
            ViewBindingAdapter.setBackground(constraintLayout2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout2, R.color.common_bg)));
            RecyclerView recyclerView2 = this.rvMapStyle;
            BackgroundBindingAdapter.setViewBackground(recyclerView2, 0, null, ViewDataBinding.getColorFromResource(recyclerView2, R.color.line_bg), this.rvMapStyle.getResources().getDimension(R.dimen.dp_1_5), 0.0f, 0.0f, this.rvMapStyle.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView47 = this.tvAbout;
            TextViewBindingAdapter.setText(textView47, textView47.getResources().getString(R.string.setting_about));
            TextView textView48 = this.tvAbout;
            textView48.setTextColor(ViewDataBinding.getColorFromResource(textView48, R.color.text_1_color));
            TextView textView49 = this.tvAutoTrackTitle;
            TextViewBindingAdapter.setText(textView49, textView49.getResources().getString(R.string.auto_track_label));
            TextView textView50 = this.tvAutoTrackTitle;
            textView50.setTextColor(ViewDataBinding.getColorFromResource(textView50, R.color.text_1_color));
            TextView textView51 = this.tvDistanceUnitAutomatic;
            TextViewBindingAdapter.setText(textView51, textView51.getResources().getString(R.string.distance_unit_automatic));
            TextView textView52 = this.tvDistanceUnitAutomatic;
            BackgroundBindingAdapter.setViewBackground(textView52, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView52, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitAutomatic.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitAutomatic, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitAutomatic.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView53 = this.tvDistanceUnitAutomatic;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView53, ViewDataBinding.getColorFromResource(textView53, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitAutomatic, R.color.tab_selected_text)));
            TextView textView54 = this.tvDistanceUnitKm;
            TextViewBindingAdapter.setText(textView54, textView54.getResources().getString(R.string.distance_unit_metric));
            TextView textView55 = this.tvDistanceUnitKm;
            BackgroundBindingAdapter.setViewBackground(textView55, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView55, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitKm.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitKm, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitKm.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView110 = this.tvDistanceUnitKm;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView110, ViewDataBinding.getColorFromResource(textView110, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitKm, R.color.tab_selected_text)));
            TextView textView111 = this.tvDistanceUnitMi;
            TextViewBindingAdapter.setText(textView111, textView111.getResources().getString(R.string.distance_unit_imperial));
            TextView textView112 = this.tvDistanceUnitMi;
            BackgroundBindingAdapter.setViewBackground(textView112, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView112, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitMi.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitMi, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvDistanceUnitMi.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView113 = this.tvDistanceUnitMi;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView113, ViewDataBinding.getColorFromResource(textView113, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvDistanceUnitMi, R.color.tab_selected_text)));
            TextView textView114 = this.tvDistanceUnitTitle;
            TextViewBindingAdapter.setText(textView114, textView114.getResources().getString(R.string.distance_unit_label));
            TextView textView115 = this.tvDistanceUnitTitle;
            textView115.setTextColor(ViewDataBinding.getColorFromResource(textView115, R.color.text_1_color));
            TextView textView116 = this.tvMap3dTitle;
            TextViewBindingAdapter.setText(textView116, textView116.getResources().getString(R.string.three_label));
            TextView textView117 = this.tvMap3dTitle;
            textView117.setTextColor(ViewDataBinding.getColorFromResource(textView117, R.color.text_1_color));
            TextView textView118 = this.tvMapStyleTitle;
            TextViewBindingAdapter.setText(textView118, textView118.getResources().getString(R.string.map_type_label));
            TextView textView119 = this.tvMapStyleTitle;
            textView119.setTextColor(ViewDataBinding.getColorFromResource(textView119, R.color.text_1_color));
            TextView textView210 = this.tvMapTrafficTitle;
            TextViewBindingAdapter.setText(textView210, textView210.getResources().getString(R.string.traffic_label));
            TextView textView211 = this.tvMapTrafficTitle;
            textView211.setTextColor(ViewDataBinding.getColorFromResource(textView211, R.color.text_1_color));
            TextView textView212 = this.tvMapVoiceTitle;
            TextViewBindingAdapter.setText(textView212, textView212.getResources().getString(R.string.voice_label));
            TextView textView213 = this.tvMapVoiceTitle;
            textView213.setTextColor(ViewDataBinding.getColorFromResource(textView213, R.color.text_1_color));
            TextView textView214 = this.tvRightsEndLabel;
            textView214.setTextColor(ViewDataBinding.getColorFromResource(textView214, R.color.text_1_color));
            TextView textView215 = this.tvRightsEndTime;
            textView215.setTextColor(ViewDataBinding.getColorFromResource(textView215, R.color.text_2_color));
            TextView textView216 = this.tvRightsPay;
            TextViewBindingAdapter.setText(textView216, textView216.getResources().getString(R.string.rights_pay));
            TextView textView217 = this.tvRightsPay;
            textView217.setTextColor(ViewDataBinding.getColorFromResource(textView217, R.color.text_2_color));
            TextView textView218 = this.tvSkinAutomatic;
            TextViewBindingAdapter.setText(textView218, textView218.getResources().getString(R.string.skin_automatic));
            TextView textView219 = this.tvSkinAutomatic;
            BackgroundBindingAdapter.setViewBackground(textView219, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView219, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinAutomatic.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinAutomatic, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinAutomatic.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView310 = this.tvSkinAutomatic;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView310, ViewDataBinding.getColorFromResource(textView310, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinAutomatic, R.color.tab_selected_text)));
            TextView textView311 = this.tvSkinDay;
            TextViewBindingAdapter.setText(textView311, textView311.getResources().getString(R.string.skin_day));
            TextView textView312 = this.tvSkinDay;
            BackgroundBindingAdapter.setViewBackground(textView312, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView312, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinDay.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinDay, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinDay.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView313 = this.tvSkinDay;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView313, ViewDataBinding.getColorFromResource(textView313, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinDay, R.color.tab_selected_text)));
            TextView textView314 = this.tvSkinNight;
            TextViewBindingAdapter.setText(textView314, textView314.getResources().getString(R.string.skin_night));
            TextView textView315 = this.tvSkinNight;
            BackgroundBindingAdapter.setViewBackground(textView315, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView315, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinNight.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinNight, R.color.tab_selected_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSkinNight.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView316 = this.tvSkinNight;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView316, ViewDataBinding.getColorFromResource(textView316, R.color.tab_text), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvSkinNight, R.color.tab_selected_text)));
            TextView textView317 = this.tvSkinTitle;
            TextViewBindingAdapter.setText(textView317, textView317.getResources().getString(R.string.skin_mode_label));
            TextView textView318 = this.tvSkinTitle;
            textView318.setTextColor(ViewDataBinding.getColorFromResource(textView318, R.color.text_1_color));
            TextView textView319 = this.tvStyleSatellite;
            TextViewBindingAdapter.setText(textView319, textView319.getResources().getString(R.string.satellite_label));
            TextView textView410 = this.tvStyleSatellite;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView410, ViewDataBinding.getColorFromResource(textView410, R.color.text_1_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvStyleSatellite, R.color.tab_selected_bg)));
            TextView textView411 = this.tvStyleStreet;
            TextViewBindingAdapter.setText(textView411, textView411.getResources().getString(R.string.default_label));
            TextView textView412 = this.tvStyleStreet;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView412, ViewDataBinding.getColorFromResource(textView412, R.color.text_1_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvStyleStreet, R.color.tab_selected_bg)));
            TextView textView413 = this.tvStyleTerrain;
            TextViewBindingAdapter.setText(textView413, textView413.getResources().getString(R.string.terrain_label));
            TextView textView414 = this.tvStyleTerrain;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView414, ViewDataBinding.getColorFromResource(textView414, R.color.text_1_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvStyleTerrain, R.color.tab_selected_bg)));
            TextView textView415 = this.tvUpdate;
            TextViewBindingAdapter.setText(textView415, textView415.getResources().getString(R.string.setting_update));
            TextView textView416 = this.tvUpdate;
            textView416.setTextColor(ViewDataBinding.getColorFromResource(textView416, R.color.text_1_color));
            View view10 = this.v3dTitle;
            ViewBindingAdapter.setBackground(view10, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view10, R.color.line_bg)));
            View view11 = this.vAboutLine;
            ViewBindingAdapter.setBackground(view11, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view11, R.color.line_bg)));
            View view12 = this.vAutoTrack;
            ViewBindingAdapter.setBackground(view12, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view12, R.color.line_bg)));
            View view13 = this.vDistanceLine;
            ViewBindingAdapter.setBackground(view13, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view13, R.color.line_bg)));
            View view14 = this.vRightsLine;
            ViewBindingAdapter.setBackground(view14, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view14, R.color.line_bg)));
            View view15 = this.vSkinLine;
            ViewBindingAdapter.setBackground(view15, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view15, R.color.line_bg)));
            View view16 = this.vTrafficTitle;
            ViewBindingAdapter.setBackground(view16, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view16, R.color.line_bg)));
            View view17 = this.vUpdateLine;
            ViewBindingAdapter.setBackground(view17, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view17, R.color.line_bg)));
            View view18 = this.vVoiceTitle;
            ViewBindingAdapter.setBackground(view18, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view18, R.color.line_bg)));
        }
        if ((j7 & 2105344) != 0) {
            CommonBindingAdapter.selected(this.ivAutoTrackSwitch, zSafeUnbox9);
        }
        if (j12 != 0) {
            CommonBindingAdapter.visibleOrGone(this.ivStyleArrow, z23);
            CommonBindingAdapter.visibleOrGone(this.rvMapStyle, z23);
        }
        if ((j7 & 2097153) != 0) {
            boolean z34 = z7;
            CommonBindingAdapter.selected(this.ivStyleSatellite, z34);
            CommonBindingAdapter.selected(this.ivStyleStreet, z20);
            boolean z35 = z8;
            CommonBindingAdapter.selected(this.ivStyleTerrain, z35);
            CommonBindingAdapter.selected(this.tvStyleSatellite, z34);
            CommonBindingAdapter.selected(this.tvStyleStreet, z20);
            CommonBindingAdapter.selected(this.tvStyleTerrain, z35);
        }
        if ((j7 & 2097280) != 0) {
            CommonBindingAdapter.selected(this.ivTrafficSwitch, zSafeUnbox5);
        }
        if ((j7 & 2359296) != 0) {
            CommonBindingAdapter.selected(this.ivVoiceSwitch, zSafeUnbox12);
        }
        if ((j7 & 2097168) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView11, zSafeUnbox4);
        }
        if ((j7 & 3145728) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView15, zSafeUnbox14);
        }
        if ((j7 & 2097408) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView19, zSafeUnbox6);
        }
        if ((j7 & 2098176) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView23, zSafeUnbox7);
        }
        if ((j7 & 2621440) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView33, z21);
        }
        if ((j7 & 2097160) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView39, zSafeUnbox3);
        }
        if ((j7 & 2097154) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView45, z22);
        }
        if ((j7 & 2162688) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView49, z15);
        }
        if ((j7 & 2228224) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView53, zSafeUnbox11);
        }
        if ((j7 & 2097156) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView7, zSafeUnbox2);
        }
        if ((2113536 & j7) != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.rvMapStyle, adapter);
        }
        if ((2097184 & j7) != 0) {
            ToolbarViewAdapter.setTitle(this.toolbar, str);
        }
        if ((j7 & 2097216) != 0) {
            CommonBindingAdapter.selected(this.tvDistanceUnitAutomatic, z9);
            CommonBindingAdapter.selected(this.tvDistanceUnitKm, z10);
            CommonBindingAdapter.selected(this.tvDistanceUnitMi, z11);
        }
        if ((2097664 & j7) != 0) {
            TextViewBindingAdapter.setText(this.tvRightsEndLabel, str2);
        }
        if ((2129920 & j7) != 0) {
            TextViewBindingAdapter.setText(this.tvRightsEndTime, str3);
        }
        if ((j7 & 2099200) != 0) {
            CommonBindingAdapter.selected(this.tvSkinAutomatic, z13);
            CommonBindingAdapter.selected(this.tvSkinDay, z12);
            CommonBindingAdapter.selected(this.tvSkinNight, z14);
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
            this.mDirtyFlags = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 16384;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setAutoTrackSwitch(@Nullable Boolean bool) {
        this.mAutoTrackSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        }
        notifyPropertyChanged(BR.autoTrackSwitch);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setDistanceUnit(@Nullable DistanceUnitType distanceUnitType) {
        this.mDistanceUnit = distanceUnitType;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.distanceUnit);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setMap3DSwitch(@Nullable Boolean bool) {
        this.mMap3DSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.map3DSwitch);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setMapStyle(@Nullable MapStyle mapStyle) {
        this.mMapStyle = mapStyle;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.mapStyle);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setRightsLabel(@Nullable String str) {
        this.mRightsLabel = str;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.rightsLabel);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setRightsTime(@Nullable String str) {
        this.mRightsTime = str;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.rightsTime);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShow3D(@Nullable Boolean bool) {
        this.mShow3D = bool;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.show3D);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowAbout(@Nullable Boolean bool) {
        this.mShowAbout = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        notifyPropertyChanged(BR.showAbout);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowAutoTrack(@Nullable Boolean bool) {
        this.mShowAutoTrack = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        notifyPropertyChanged(BR.showAutoTrack);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowChangeSkin(@Nullable Boolean bool) {
        this.mShowChangeSkin = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.showChangeSkin);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowDistanceUnit(@Nullable Boolean bool) {
        this.mShowDistanceUnit = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.showDistanceUnit);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowMapStyle(@Nullable Boolean bool) {
        this.mShowMapStyle = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        notifyPropertyChanged(BR.showMapStyle);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowRights(@Nullable Boolean bool) {
        this.mShowRights = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showRights);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowTraffic(@Nullable Boolean bool) {
        this.mShowTraffic = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        notifyPropertyChanged(BR.showTraffic);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowUpdate(@Nullable Boolean bool) {
        this.mShowUpdate = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.showUpdate);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setShowVoice(@Nullable Boolean bool) {
        this.mShowVoice = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.showVoice);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setSkinType(@Nullable SkinType skinType) {
        this.mSkinType = skinType;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.skinType);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setTitle(@Nullable String str) {
        this.mTitle = str;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.title);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setTrafficSwitch(@Nullable Boolean bool) {
        this.mTrafficSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.trafficSwitch);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.mapStyle == i7) {
            setMapStyle((MapStyle) obj);
        } else if (BR.showDistanceUnit == i7) {
            setShowDistanceUnit((Boolean) obj);
        } else if (BR.showRights == i7) {
            setShowRights((Boolean) obj);
        } else if (BR.showChangeSkin == i7) {
            setShowChangeSkin((Boolean) obj);
        } else if (BR.showVoice == i7) {
            setShowVoice((Boolean) obj);
        } else if (BR.title == i7) {
            setTitle((String) obj);
        } else if (BR.distanceUnit == i7) {
            setDistanceUnit((DistanceUnitType) obj);
        } else if (BR.trafficSwitch == i7) {
            setTrafficSwitch((Boolean) obj);
        } else if (BR.show3D == i7) {
            setShow3D((Boolean) obj);
        } else if (BR.rightsLabel == i7) {
            setRightsLabel((String) obj);
        } else if (BR.showAutoTrack == i7) {
            setShowAutoTrack((Boolean) obj);
        } else if (BR.skinType == i7) {
            setSkinType((SkinType) obj);
        } else if (BR.map3DSwitch == i7) {
            setMap3DSwitch((Boolean) obj);
        } else if (BR.autoTrackSwitch == i7) {
            setAutoTrackSwitch((Boolean) obj);
        } else if (BR.adapter == i7) {
            setAdapter((RecyclerView.Adapter) obj);
        } else if (BR.rightsTime == i7) {
            setRightsTime((String) obj);
        } else if (BR.showUpdate == i7) {
            setShowUpdate((Boolean) obj);
        } else if (BR.showAbout == i7) {
            setShowAbout((Boolean) obj);
        } else if (BR.voiceSwitch == i7) {
            setVoiceSwitch((Boolean) obj);
        } else if (BR.showMapStyle == i7) {
            setShowMapStyle((Boolean) obj);
        } else {
            if (BR.showTraffic != i7) {
                return false;
            }
            setShowTraffic((Boolean) obj);
        }
        return true;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSettingBinding
    public void setVoiceSwitch(@Nullable Boolean bool) {
        this.mVoiceSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        notifyPropertyChanged(BR.voiceSwitch);
        super.requestRebind();
    }

    private ViewSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[54], (Guideline) objArr[56], (Guideline) objArr[55], (Guideline) objArr[57], (ImageView) objArr[17], (ImageView) objArr[51], (ImageView) objArr[21], (ImageView) objArr[3], (ImageView) objArr[32], (ImageView) objArr[27], (ImageView) objArr[25], (ImageView) objArr[29], (ImageView) objArr[13], (ImageView) objArr[47], (ImageView) objArr[9], (RecyclerView) objArr[31], (ToolbarView) objArr[1], (TextView) objArr[50], (TextView) objArr[20], (TextView) objArr[42], (TextView) objArr[43], (TextView) objArr[44], (TextView) objArr[41], (TextView) objArr[16], (TextView) objArr[24], (TextView) objArr[12], (TextView) objArr[8], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[36], (TextView) objArr[37], (TextView) objArr[38], (TextView) objArr[35], (TextView) objArr[28], (TextView) objArr[26], (TextView) objArr[30], (TextView) objArr[46], (View) objArr[18], (View) objArr[60], (View) objArr[52], (View) objArr[22], (View) objArr[40], (View) objArr[58], (View) objArr[6], (View) objArr[34], (View) objArr[14], (View) objArr[59], (View) objArr[48], (View) objArr[10], (FrameLayout) objArr[61]);
        this.mDirtyFlags = -1L;
        this.iv3dSwitch.setTag(null);
        this.ivAboutArrow.setTag(null);
        this.ivAutoTrackSwitch.setTag(null);
        this.ivRightsArrow.setTag(null);
        this.ivStyleArrow.setTag(null);
        this.ivStyleSatellite.setTag(null);
        this.ivStyleStreet.setTag(null);
        this.ivStyleTerrain.setTag(null);
        this.ivTrafficSwitch.setTag(null);
        this.ivUpdateArrow.setTag(null);
        this.ivVoiceSwitch.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[11];
        this.mboundView11 = group;
        group.setTag(null);
        Group group2 = (Group) objArr[15];
        this.mboundView15 = group2;
        group2.setTag(null);
        Group group3 = (Group) objArr[19];
        this.mboundView19 = group3;
        group3.setTag(null);
        Group group4 = (Group) objArr[23];
        this.mboundView23 = group4;
        group4.setTag(null);
        Group group5 = (Group) objArr[33];
        this.mboundView33 = group5;
        group5.setTag(null);
        Group group6 = (Group) objArr[39];
        this.mboundView39 = group6;
        group6.setTag(null);
        Group group7 = (Group) objArr[45];
        this.mboundView45 = group7;
        group7.setTag(null);
        Group group8 = (Group) objArr[49];
        this.mboundView49 = group8;
        group8.setTag(null);
        Group group9 = (Group) objArr[53];
        this.mboundView53 = group9;
        group9.setTag(null);
        Group group10 = (Group) objArr[7];
        this.mboundView7 = group10;
        group10.setTag(null);
        this.rvMapStyle.setTag(null);
        this.toolbar.setTag(null);
        this.tvAbout.setTag(null);
        this.tvAutoTrackTitle.setTag(null);
        this.tvDistanceUnitAutomatic.setTag(null);
        this.tvDistanceUnitKm.setTag(null);
        this.tvDistanceUnitMi.setTag(null);
        this.tvDistanceUnitTitle.setTag(null);
        this.tvMap3dTitle.setTag(null);
        this.tvMapStyleTitle.setTag(null);
        this.tvMapTrafficTitle.setTag(null);
        this.tvMapVoiceTitle.setTag(null);
        this.tvRightsEndLabel.setTag(null);
        this.tvRightsEndTime.setTag(null);
        this.tvRightsPay.setTag(null);
        this.tvSkinAutomatic.setTag(null);
        this.tvSkinDay.setTag(null);
        this.tvSkinNight.setTag(null);
        this.tvSkinTitle.setTag(null);
        this.tvStyleSatellite.setTag(null);
        this.tvStyleStreet.setTag(null);
        this.tvStyleTerrain.setTag(null);
        this.tvUpdate.setTag(null);
        this.v3dTitle.setTag(null);
        this.vAboutLine.setTag(null);
        this.vAutoTrack.setTag(null);
        this.vDistanceLine.setTag(null);
        this.vRightsLine.setTag(null);
        this.vSkinLine.setTag(null);
        this.vTrafficTitle.setTag(null);
        this.vUpdateLine.setTag(null);
        this.vVoiceTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
