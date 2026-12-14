package com.carbit.map.sdk.ui.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.ViewDataBinding;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding;
import com.carbit.map.sdk.databinding.ViewOnlineFloatingLandBinding;
import com.carbit.map.sdk.enums.ShowGroupMode;
import com.carbit.map.sdk.enums.ShowTrackMode;
import com.carbit.map.sdk.enums.TrackingMode;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.view.search.SearchView;
import com.carbit.map.sdk.utils.GroupUtil;
import com.carbit.map.sdk.utils.TrackUtil;
import com.mapbox.maps.MapView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\b\u0010\u0015\u001a\u00020\u0013H\u0014J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\b\b\u0001\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u00132\b\b\u0001\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\u001e\u001a\u00020\u00132\b\b\u0001\u0010\u001f\u001a\u00020\u001c2\b\b\u0001\u0010 \u001a\u00020\u001cJ\u000e\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010$\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u0010\u0010&\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nH\u0016J\u000e\u0010'\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010(\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010)\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010*\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010+\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010,\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006."}, d2 = {"Lcom/carbit/map/sdk/ui/view/OnlineFloatingView;", "Lcom/carbit/map/sdk/ui/view/FloatingView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "mapView", "Lcom/mapbox/maps/MapView;", "trackingMode", "Lcom/carbit/map/sdk/enums/TrackingMode;", "land", "", "(Landroid/content/Context;Lcom/mapbox/maps/MapView;Lcom/carbit/map/sdk/enums/TrackingMode;Z)V", "mViewOnlineFloatingBinding", "Lcom/carbit/map/sdk/databinding/ViewOnlineFloatingBinding;", "mViewOnlineFloatingLandBinding", "Lcom/carbit/map/sdk/databinding/ViewOnlineFloatingLandBinding;", "getTrackingMode", "()Lcom/carbit/map/sdk/enums/TrackingMode;", "initView", "", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onStart", "setMarginBottom", "id", "", "setMarginTop", "setTrackingDrawable", "idNormal", "idPressed", "showCompass", "show", "showGroup", "showGroupInfo", "showGroupType", "showHome", "showLocation", "showMapSwitch", "showOverview", "showSearchView", "showSetting", "showTrackMenu", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OnlineFloatingView extends FloatingView<ViewDataBinding> {

    @NotNull
    private static final String TAG = "OnlineFloatingView";
    private final boolean land;

    @Nullable
    private ViewOnlineFloatingBinding mViewOnlineFloatingBinding;

    @Nullable
    private ViewOnlineFloatingLandBinding mViewOnlineFloatingLandBinding;

    @NotNull
    private final TrackingMode trackingMode;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TrackingMode.values().length];
            iArr[TrackingMode.NO_TRACKING.ordinal()] = 1;
            iArr[TrackingMode.TRACKING.ordinal()] = 2;
            iArr[TrackingMode.TRACKING_NORTH.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MessageType.values().length];
            iArr2[MessageType.SETTING_GROUP_DESTINATION_START.ordinal()] = 1;
            iArr2[MessageType.SETTING_GROUP_DESTINATION_CANCEL.ordinal()] = 2;
            iArr2[MessageType.SETTING_GROUP_DESTINATION_SCCUESS.ordinal()] = 3;
            iArr2[MessageType.START_TRACKING.ordinal()] = 4;
            iArr2[MessageType.STOP_TRACKING.ordinal()] = 5;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public /* synthetic */ OnlineFloatingView(Context context, MapView mapView, TrackingMode trackingMode, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mapView, trackingMode, (i7 & 8) != 0 ? true : z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1473initView$lambda0(final OnlineFloatingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (CarbitMapSDK.INSTANCE.hasLocation()) {
            CarbitMapSDKKt.verifyNavigationPermission(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.OnlineFloatingView$initView$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1474invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1474invoke() {
                    CarbitMapView carbitMapView = this.this$0.getCarbitMapView();
                    if (carbitMapView == null) {
                        return;
                    }
                    Context context = this.this$0.getContext();
                    Intrinsics.i(context, "context");
                    CarbitMapView.startView$default(carbitMapView, new SearchView(context, null, false, this.this$0.land, 6, null), null, 2, null);
                }
            });
        } else {
            XPopupUtil.INSTANCE.showToast(R.string.location_error);
        }
    }

    @Override // com.carbit.map.sdk.ui.view.FloatingView, com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @NotNull
    public final TrackingMode getTrackingMode() {
        return this.trackingMode;
    }

    @Override // com.carbit.map.sdk.ui.view.FloatingView
    public void initView() {
        setTrackingDrawable(this.trackingMode);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton = viewOnlineFloatingLandBinding == null ? null : viewOnlineFloatingLandBinding.btnZoomUp;
        if (imageButton == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
            imageButton = viewOnlineFloatingBinding == null ? null : viewOnlineFloatingBinding.btnZoomUp;
        }
        setBtnZoomUp(imageButton);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding2 = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton2 = viewOnlineFloatingLandBinding2 == null ? null : viewOnlineFloatingLandBinding2.btnZoomDown;
        if (imageButton2 == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding2 = this.mViewOnlineFloatingBinding;
            imageButton2 = viewOnlineFloatingBinding2 == null ? null : viewOnlineFloatingBinding2.btnZoomDown;
        }
        setBtnZoomDown(imageButton2);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding3 = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton3 = viewOnlineFloatingLandBinding3 == null ? null : viewOnlineFloatingLandBinding3.btnCompass;
        if (imageButton3 == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding3 = this.mViewOnlineFloatingBinding;
            imageButton3 = viewOnlineFloatingBinding3 == null ? null : viewOnlineFloatingBinding3.btnCompass;
        }
        setBtnCompass(imageButton3);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding4 = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton4 = viewOnlineFloatingLandBinding4 == null ? null : viewOnlineFloatingLandBinding4.btnLocation;
        if (imageButton4 == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding4 = this.mViewOnlineFloatingBinding;
            imageButton4 = viewOnlineFloatingBinding4 == null ? null : viewOnlineFloatingBinding4.btnLocation;
        }
        setBtnLocation(imageButton4);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding5 = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton5 = viewOnlineFloatingLandBinding5 == null ? null : viewOnlineFloatingLandBinding5.btnMapSwitch;
        if (imageButton5 == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding5 = this.mViewOnlineFloatingBinding;
            imageButton5 = viewOnlineFloatingBinding5 == null ? null : viewOnlineFloatingBinding5.btnMapSwitch;
        }
        setBtnMapSwitch(imageButton5);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding6 = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton6 = viewOnlineFloatingLandBinding6 == null ? null : viewOnlineFloatingLandBinding6.btnSetting;
        if (imageButton6 == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding6 = this.mViewOnlineFloatingBinding;
            imageButton6 = viewOnlineFloatingBinding6 == null ? null : viewOnlineFloatingBinding6.btnSetting;
        }
        setBtnSetting(imageButton6);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding7 = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton7 = viewOnlineFloatingLandBinding7 == null ? null : viewOnlineFloatingLandBinding7.btnTrackMenu;
        if (imageButton7 == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding7 = this.mViewOnlineFloatingBinding;
            imageButton7 = viewOnlineFloatingBinding7 == null ? null : viewOnlineFloatingBinding7.btnTrackMenu;
        }
        setBtnTrackMenu(imageButton7);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding8 = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton8 = viewOnlineFloatingLandBinding8 == null ? null : viewOnlineFloatingLandBinding8.btnGroup;
        if (imageButton8 == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding8 = this.mViewOnlineFloatingBinding;
            imageButton8 = viewOnlineFloatingBinding8 == null ? null : viewOnlineFloatingBinding8.btnGroup;
        }
        setBtnGroup(imageButton8);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding9 = this.mViewOnlineFloatingLandBinding;
        ImageButton imageButton9 = viewOnlineFloatingLandBinding9 == null ? null : viewOnlineFloatingLandBinding9.btnGroupOverview;
        if (imageButton9 == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding9 = this.mViewOnlineFloatingBinding;
            imageButton9 = viewOnlineFloatingBinding9 == null ? null : viewOnlineFloatingBinding9.btnGroupOverview;
        }
        setBtnGroupOverview(imageButton9);
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding10 = this.mViewOnlineFloatingLandBinding;
        TextView textView = viewOnlineFloatingLandBinding10 == null ? null : viewOnlineFloatingLandBinding10.tvSearch;
        if (textView == null) {
            ViewOnlineFloatingBinding viewOnlineFloatingBinding10 = this.mViewOnlineFloatingBinding;
            textView = viewOnlineFloatingBinding10 == null ? null : viewOnlineFloatingBinding10.tvSearch;
        }
        setTvSearch(textView);
        ViewOnlineFloatingBinding viewOnlineFloatingBinding11 = this.mViewOnlineFloatingBinding;
        setBtnHome(viewOnlineFloatingBinding11 != null ? viewOnlineFloatingBinding11.btnHome : null);
        showMapSwitch(true);
        showOverview(false);
        showGroup(true);
        showTrackMenu(true);
        showSetting(true);
        showCompass(true);
        showLocation(true);
        showSearchView(true);
        TextView tvSearch = getTvSearch();
        if (tvSearch != null) {
            tvSearch.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.h1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OnlineFloatingView.m1473initView$lambda0(this.f2067b, view);
                }
            });
        }
        if (TrackUtil.INSTANCE.isTracking()) {
            showSearchView(false);
            if (!GroupUtil.INSTANCE.isConnected()) {
                setMarginTop(R.dimen.dp_0);
            }
            setMarginBottom(R.dimen.dp_106);
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        EventBus.getDefault().register(this);
        super.onAttachedToWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        Intrinsics.j(event, "event");
        int i7 = WhenMappings.$EnumSwitchMapping$1[event.getType().ordinal()];
        if (i7 == 1) {
            setVisibility(8);
            return;
        }
        if (i7 == 2 || i7 == 3) {
            setVisibility(0);
            return;
        }
        if (i7 == 4) {
            showMapSwitch(false);
            showSearchView(false);
            if (!GroupUtil.INSTANCE.isConnected()) {
                setMarginTop(R.dimen.dp_0);
            }
            setMarginBottom(R.dimen.dp_106);
            return;
        }
        if (i7 != 5) {
            return;
        }
        showMapSwitch(true);
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        L.e(TAG, Intrinsics.s("组队状态:", Boolean.valueOf(groupUtil.isConnected())));
        if (groupUtil.isConnected()) {
            setMarginTop(R.dimen.dp_80);
        } else {
            showSearchView(true);
            setMarginTop(R.dimen.dp_58);
        }
        setMarginBottom(R.dimen.dp_50);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStart() {
        super.onStart();
    }

    public final void setMarginBottom(@DimenRes int id) {
        Guideline guideline;
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding == null || (guideline = viewOnlineFloatingBinding.guidelineBottom) == null) {
            return;
        }
        guideline.setGuidelineEnd(getResources().getDimensionPixelSize(id));
    }

    public final void setMarginTop(@DimenRes int id) {
        Guideline guideline;
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding == null || (guideline = viewOnlineFloatingBinding.guidelineTop) == null) {
            return;
        }
        guideline.setGuidelineBegin(getResources().getDimensionPixelSize(id));
    }

    public final void setTrackingDrawable(@DrawableRes int idNormal, @DrawableRes int idPressed) {
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setTrackingDrawable(ContextCompat.getDrawable(getContext(), idNormal));
            viewOnlineFloatingBinding.setTrackingPressedDrawable(ContextCompat.getDrawable(getContext(), idPressed));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        viewOnlineFloatingLandBinding.setTrackingDrawable(ContextCompat.getDrawable(getContext(), idNormal));
        viewOnlineFloatingLandBinding.setTrackingPressedDrawable(ContextCompat.getDrawable(getContext(), idPressed));
    }

    public final void showCompass(boolean show) {
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setShowCompass(Boolean.valueOf(show));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        viewOnlineFloatingLandBinding.setShowCompass(Boolean.valueOf(show));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final void showGroup(boolean show) {
        boolean z6;
        if (show) {
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            if (carbitMapSDK.getShowGroupMode() == ShowGroupMode.ONLINE || carbitMapSDK.getShowGroupMode() == ShowGroupMode.BOTH) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setShowGroup(Boolean.valueOf(z6));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        viewOnlineFloatingLandBinding.setShowGroup(Boolean.valueOf(z6));
    }

    public final void showGroupInfo(boolean show) {
        setMarginTop(show ? R.dimen.dp_58 : R.dimen.dp_74);
    }

    public final void showGroupType(boolean show) {
        if (show) {
            showSearchView(false);
            showMapSwitch(false);
            showOverview(true);
            setMarginTop(R.dimen.dp_58);
            return;
        }
        showMapSwitch(true);
        showOverview(false);
        if (TrackUtil.INSTANCE.isTracking()) {
            showSearchView(false);
            setMarginTop(R.dimen.dp_0);
        } else {
            showSearchView(true);
            setMarginTop(R.dimen.dp_58);
        }
    }

    @Override // com.carbit.map.sdk.ui.view.FloatingView
    public void showHome(boolean show) {
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding == null) {
            return;
        }
        viewOnlineFloatingBinding.setShowHome(Boolean.valueOf(show));
    }

    public final void showLocation(boolean show) {
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setShowLocation(Boolean.valueOf(show));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        viewOnlineFloatingLandBinding.setShowLocation(Boolean.valueOf(show));
    }

    public final void showMapSwitch(boolean show) {
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        boolean z6 = false;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setShowMapSwitch(Boolean.valueOf(show && CarbitMapSDK.INSTANCE.getOfflineEnable()));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        if (show && CarbitMapSDK.INSTANCE.getOfflineEnable()) {
            z6 = true;
        }
        viewOnlineFloatingLandBinding.setShowMapSwitch(Boolean.valueOf(z6));
    }

    public final void showOverview(boolean show) {
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setShowOverview(Boolean.valueOf(show));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        viewOnlineFloatingLandBinding.setShowOverview(Boolean.valueOf(show));
    }

    public final void showSearchView(boolean show) {
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setShowSearch(Boolean.valueOf(show));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        viewOnlineFloatingLandBinding.setShowSearch(Boolean.valueOf(show));
    }

    public final void showSetting(boolean show) {
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setShowSetting(Boolean.valueOf(show));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        viewOnlineFloatingLandBinding.setShowSetting(Boolean.valueOf(show));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final void showTrackMenu(boolean show) {
        boolean z6;
        if (show) {
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            if (carbitMapSDK.getShowTrackMode() == ShowTrackMode.ONLINE || carbitMapSDK.getShowTrackMode() == ShowTrackMode.BOTH) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        ViewOnlineFloatingBinding viewOnlineFloatingBinding = this.mViewOnlineFloatingBinding;
        if (viewOnlineFloatingBinding != null) {
            viewOnlineFloatingBinding.setShowTrackMenu(Boolean.valueOf(z6));
        }
        ViewOnlineFloatingLandBinding viewOnlineFloatingLandBinding = this.mViewOnlineFloatingLandBinding;
        if (viewOnlineFloatingLandBinding == null) {
            return;
        }
        viewOnlineFloatingLandBinding.setShowTrackMenu(Boolean.valueOf(z6));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OnlineFloatingView(@NotNull Context context, @NotNull MapView mapView, @NotNull TrackingMode trackingMode, boolean z6) {
        super(context, mapView);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(trackingMode, "trackingMode");
        this.trackingMode = trackingMode;
        this.land = z6;
        inflate(z6 ? R.layout.view_online_floating_land : R.layout.view_online_floating);
        if (!LocationUtils.isLocationEnabled(context)) {
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            String string = context.getString(R.string.please_enable_location);
            Intrinsics.i(string, "context.getString(R.string.please_enable_location)");
            XPopupUtil.showToast$default(xPopupUtil, string, 0L, 2, null);
        }
        if (z6) {
            this.mViewOnlineFloatingLandBinding = (ViewOnlineFloatingLandBinding) getMBinding();
        } else {
            this.mViewOnlineFloatingBinding = (ViewOnlineFloatingBinding) getMBinding();
        }
        init();
    }

    @Override // com.carbit.map.sdk.ui.view.FloatingView
    public void setTrackingDrawable(@NotNull TrackingMode trackingMode) {
        Intrinsics.j(trackingMode, "trackingMode");
        int i7 = WhenMappings.$EnumSwitchMapping$0[trackingMode.ordinal()];
        if (i7 == 1) {
            setTrackingDrawable(R.drawable.ic_no_tracking_normal, R.drawable.ic_no_tracking_pressed);
        } else if (i7 == 2) {
            setTrackingDrawable(R.drawable.ic_tracking_normal, R.drawable.ic_tracking_pressed);
        } else {
            if (i7 != 3) {
                return;
            }
            setTrackingDrawable(R.drawable.ic_tracking_north_normal, R.drawable.ic_tracking_north_pressed);
        }
    }
}
