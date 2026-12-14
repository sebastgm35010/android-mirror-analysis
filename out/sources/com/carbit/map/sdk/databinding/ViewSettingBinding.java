package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.enums.DistanceUnitType;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.SkinType;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewSettingBinding extends ViewDataBinding {

    @NonNull
    public final ConstraintLayout clRoot;

    @NonNull
    public final Guideline guidelineCenter;

    @NonNull
    public final Guideline guidelineLeft;

    @NonNull
    public final Guideline guidelineRight;

    @NonNull
    public final ImageView iv3dSwitch;

    @NonNull
    public final ImageView ivAboutArrow;

    @NonNull
    public final ImageView ivAutoTrackSwitch;

    @NonNull
    public final ImageView ivRightsArrow;

    @NonNull
    public final ImageView ivStyleArrow;

    @NonNull
    public final ImageView ivStyleSatellite;

    @NonNull
    public final ImageView ivStyleStreet;

    @NonNull
    public final ImageView ivStyleTerrain;

    @NonNull
    public final ImageView ivTrafficSwitch;

    @NonNull
    public final ImageView ivUpdateArrow;

    @NonNull
    public final ImageView ivVoiceSwitch;

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected Boolean mAutoTrackSwitch;

    @Bindable
    protected DistanceUnitType mDistanceUnit;

    @Bindable
    protected Boolean mMap3DSwitch;

    @Bindable
    protected MapStyle mMapStyle;

    @Bindable
    protected String mRightsLabel;

    @Bindable
    protected String mRightsTime;

    @Bindable
    protected Boolean mShow3D;

    @Bindable
    protected Boolean mShowAbout;

    @Bindable
    protected Boolean mShowAutoTrack;

    @Bindable
    protected Boolean mShowChangeSkin;

    @Bindable
    protected Boolean mShowDistanceUnit;

    @Bindable
    protected Boolean mShowMapStyle;

    @Bindable
    protected Boolean mShowRights;

    @Bindable
    protected Boolean mShowTraffic;

    @Bindable
    protected Boolean mShowUpdate;

    @Bindable
    protected Boolean mShowVoice;

    @Bindable
    protected SkinType mSkinType;

    @Bindable
    protected String mTitle;

    @Bindable
    protected Boolean mTrafficSwitch;

    @Bindable
    protected Boolean mVoiceSwitch;

    @NonNull
    public final RecyclerView rvMapStyle;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvAbout;

    @NonNull
    public final TextView tvAutoTrackTitle;

    @NonNull
    public final TextView tvDistanceUnitAutomatic;

    @NonNull
    public final TextView tvDistanceUnitKm;

    @NonNull
    public final TextView tvDistanceUnitMi;

    @NonNull
    public final TextView tvDistanceUnitTitle;

    @NonNull
    public final TextView tvMap3dTitle;

    @NonNull
    public final TextView tvMapStyleTitle;

    @NonNull
    public final TextView tvMapTrafficTitle;

    @NonNull
    public final TextView tvMapVoiceTitle;

    @NonNull
    public final TextView tvRightsEndLabel;

    @NonNull
    public final TextView tvRightsEndTime;

    @NonNull
    public final TextView tvRightsPay;

    @NonNull
    public final TextView tvSkinAutomatic;

    @NonNull
    public final TextView tvSkinDay;

    @NonNull
    public final TextView tvSkinNight;

    @NonNull
    public final TextView tvSkinTitle;

    @NonNull
    public final TextView tvStyleSatellite;

    @NonNull
    public final TextView tvStyleStreet;

    @NonNull
    public final TextView tvStyleTerrain;

    @NonNull
    public final TextView tvUpdate;

    @NonNull
    public final View v3dTitle;

    @NonNull
    public final View vAbout;

    @NonNull
    public final View vAboutLine;

    @NonNull
    public final View vAutoTrack;

    @NonNull
    public final View vDistanceLine;

    @NonNull
    public final View vRights;

    @NonNull
    public final View vRightsLine;

    @NonNull
    public final View vSkinLine;

    @NonNull
    public final View vTrafficTitle;

    @NonNull
    public final View vUpdate;

    @NonNull
    public final View vUpdateLine;

    @NonNull
    public final View vVoiceTitle;

    @NonNull
    public final FrameLayout vgNext;

    protected ViewSettingBinding(Object obj, View view, int i7, ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, Guideline guideline3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, ImageView imageView10, ImageView imageView11, RecyclerView recyclerView, ToolbarView toolbarView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10, View view11, View view12, View view13, FrameLayout frameLayout) {
        super(obj, view, i7);
        this.clRoot = constraintLayout;
        this.guidelineCenter = guideline;
        this.guidelineLeft = guideline2;
        this.guidelineRight = guideline3;
        this.iv3dSwitch = imageView;
        this.ivAboutArrow = imageView2;
        this.ivAutoTrackSwitch = imageView3;
        this.ivRightsArrow = imageView4;
        this.ivStyleArrow = imageView5;
        this.ivStyleSatellite = imageView6;
        this.ivStyleStreet = imageView7;
        this.ivStyleTerrain = imageView8;
        this.ivTrafficSwitch = imageView9;
        this.ivUpdateArrow = imageView10;
        this.ivVoiceSwitch = imageView11;
        this.rvMapStyle = recyclerView;
        this.toolbar = toolbarView;
        this.tvAbout = textView;
        this.tvAutoTrackTitle = textView2;
        this.tvDistanceUnitAutomatic = textView3;
        this.tvDistanceUnitKm = textView4;
        this.tvDistanceUnitMi = textView5;
        this.tvDistanceUnitTitle = textView6;
        this.tvMap3dTitle = textView7;
        this.tvMapStyleTitle = textView8;
        this.tvMapTrafficTitle = textView9;
        this.tvMapVoiceTitle = textView10;
        this.tvRightsEndLabel = textView11;
        this.tvRightsEndTime = textView12;
        this.tvRightsPay = textView13;
        this.tvSkinAutomatic = textView14;
        this.tvSkinDay = textView15;
        this.tvSkinNight = textView16;
        this.tvSkinTitle = textView17;
        this.tvStyleSatellite = textView18;
        this.tvStyleStreet = textView19;
        this.tvStyleTerrain = textView20;
        this.tvUpdate = textView21;
        this.v3dTitle = view2;
        this.vAbout = view3;
        this.vAboutLine = view4;
        this.vAutoTrack = view5;
        this.vDistanceLine = view6;
        this.vRights = view7;
        this.vRightsLine = view8;
        this.vSkinLine = view9;
        this.vTrafficTitle = view10;
        this.vUpdate = view11;
        this.vUpdateLine = view12;
        this.vVoiceTitle = view13;
        this.vgNext = frameLayout;
    }

    public static ViewSettingBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public Boolean getAutoTrackSwitch() {
        return this.mAutoTrackSwitch;
    }

    @Nullable
    public DistanceUnitType getDistanceUnit() {
        return this.mDistanceUnit;
    }

    @Nullable
    public Boolean getMap3DSwitch() {
        return this.mMap3DSwitch;
    }

    @Nullable
    public MapStyle getMapStyle() {
        return this.mMapStyle;
    }

    @Nullable
    public String getRightsLabel() {
        return this.mRightsLabel;
    }

    @Nullable
    public String getRightsTime() {
        return this.mRightsTime;
    }

    @Nullable
    public Boolean getShow3D() {
        return this.mShow3D;
    }

    @Nullable
    public Boolean getShowAbout() {
        return this.mShowAbout;
    }

    @Nullable
    public Boolean getShowAutoTrack() {
        return this.mShowAutoTrack;
    }

    @Nullable
    public Boolean getShowChangeSkin() {
        return this.mShowChangeSkin;
    }

    @Nullable
    public Boolean getShowDistanceUnit() {
        return this.mShowDistanceUnit;
    }

    @Nullable
    public Boolean getShowMapStyle() {
        return this.mShowMapStyle;
    }

    @Nullable
    public Boolean getShowRights() {
        return this.mShowRights;
    }

    @Nullable
    public Boolean getShowTraffic() {
        return this.mShowTraffic;
    }

    @Nullable
    public Boolean getShowUpdate() {
        return this.mShowUpdate;
    }

    @Nullable
    public Boolean getShowVoice() {
        return this.mShowVoice;
    }

    @Nullable
    public SkinType getSkinType() {
        return this.mSkinType;
    }

    @Nullable
    public String getTitle() {
        return this.mTitle;
    }

    @Nullable
    public Boolean getTrafficSwitch() {
        return this.mTrafficSwitch;
    }

    @Nullable
    public Boolean getVoiceSwitch() {
        return this.mVoiceSwitch;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setAutoTrackSwitch(@Nullable Boolean bool);

    public abstract void setDistanceUnit(@Nullable DistanceUnitType distanceUnitType);

    public abstract void setMap3DSwitch(@Nullable Boolean bool);

    public abstract void setMapStyle(@Nullable MapStyle mapStyle);

    public abstract void setRightsLabel(@Nullable String str);

    public abstract void setRightsTime(@Nullable String str);

    public abstract void setShow3D(@Nullable Boolean bool);

    public abstract void setShowAbout(@Nullable Boolean bool);

    public abstract void setShowAutoTrack(@Nullable Boolean bool);

    public abstract void setShowChangeSkin(@Nullable Boolean bool);

    public abstract void setShowDistanceUnit(@Nullable Boolean bool);

    public abstract void setShowMapStyle(@Nullable Boolean bool);

    public abstract void setShowRights(@Nullable Boolean bool);

    public abstract void setShowTraffic(@Nullable Boolean bool);

    public abstract void setShowUpdate(@Nullable Boolean bool);

    public abstract void setShowVoice(@Nullable Boolean bool);

    public abstract void setSkinType(@Nullable SkinType skinType);

    public abstract void setTitle(@Nullable String str);

    public abstract void setTrafficSwitch(@Nullable Boolean bool);

    public abstract void setVoiceSwitch(@Nullable Boolean bool);

    @Deprecated
    public static ViewSettingBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewSettingBinding) ViewDataBinding.bind(obj, view, R.layout.view_setting);
    }

    @NonNull
    @Deprecated
    public static ViewSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewSettingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_setting, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewSettingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_setting, null, false, obj);
    }
}
