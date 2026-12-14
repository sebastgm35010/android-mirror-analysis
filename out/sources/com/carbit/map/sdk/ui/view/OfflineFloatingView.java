package com.carbit.map.sdk.ui.view;

import android.content.Context;
import android.widget.ImageButton;
import androidx.annotation.DrawableRes;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewOfflineFloatingBinding;
import com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding;
import com.carbit.map.sdk.enums.ShowGroupMode;
import com.carbit.map.sdk.enums.ShowTrackMode;
import com.carbit.map.sdk.enums.TrackingMode;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.utils.TrackUtil;
import com.mapbox.maps.MapView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\u0017\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010 \u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/carbit/map/sdk/ui/view/OfflineFloatingView;", "Lcom/carbit/map/sdk/ui/view/FloatingView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "mapView", "Lcom/mapbox/maps/MapView;", "trackingMode", "Lcom/carbit/map/sdk/enums/TrackingMode;", "(Landroid/content/Context;Lcom/mapbox/maps/MapView;Lcom/carbit/map/sdk/enums/TrackingMode;)V", "mViewOfflineFloatingBinding", "Lcom/carbit/map/sdk/databinding/ViewOfflineFloatingBinding;", "mViewOfflineFloatingWithGroupBinding", "Lcom/carbit/map/sdk/databinding/ViewOfflineFloatingWithGroupBinding;", "getTrackingMode", "()Lcom/carbit/map/sdk/enums/TrackingMode;", "initView", "", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "setTrackingDrawable", "idNormal", "", "idPressed", "showGroup", "show", "", "showGroupType", "showMapSwitch", "showOverview", "showTrackMenu", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineFloatingView extends FloatingView<ViewDataBinding> {

    @NotNull
    private static final String TAG = "OfflineFloatingView";

    @Nullable
    private ViewOfflineFloatingBinding mViewOfflineFloatingBinding;

    @Nullable
    private ViewOfflineFloatingWithGroupBinding mViewOfflineFloatingWithGroupBinding;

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
            iArr2[MessageType.START_TRACKING.ordinal()] = 1;
            iArr2[MessageType.STOP_TRACKING.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OfflineFloatingView(@NotNull Context context, @NotNull MapView mapView, @NotNull TrackingMode trackingMode) {
        super(context, mapView);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(trackingMode, "trackingMode");
        this.trackingMode = trackingMode;
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getShowGroupMode() == ShowGroupMode.OFFLINE || carbitMapSDK.getShowGroupMode() == ShowGroupMode.BOTH) {
            inflate(R.layout.view_offline_floating_with_group);
            this.mViewOfflineFloatingWithGroupBinding = (ViewOfflineFloatingWithGroupBinding) getMBinding();
        } else {
            inflate(R.layout.view_offline_floating);
            this.mViewOfflineFloatingBinding = (ViewOfflineFloatingBinding) getMBinding();
        }
        init();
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
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding = this.mViewOfflineFloatingWithGroupBinding;
        ImageButton imageButton = viewOfflineFloatingWithGroupBinding == null ? null : viewOfflineFloatingWithGroupBinding.btnZoomUp;
        if (imageButton == null) {
            ViewOfflineFloatingBinding viewOfflineFloatingBinding = this.mViewOfflineFloatingBinding;
            imageButton = viewOfflineFloatingBinding == null ? null : viewOfflineFloatingBinding.btnZoomUp;
        }
        setBtnZoomUp(imageButton);
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding2 = this.mViewOfflineFloatingWithGroupBinding;
        ImageButton imageButton2 = viewOfflineFloatingWithGroupBinding2 == null ? null : viewOfflineFloatingWithGroupBinding2.btnZoomDown;
        if (imageButton2 == null) {
            ViewOfflineFloatingBinding viewOfflineFloatingBinding2 = this.mViewOfflineFloatingBinding;
            imageButton2 = viewOfflineFloatingBinding2 == null ? null : viewOfflineFloatingBinding2.btnZoomDown;
        }
        setBtnZoomDown(imageButton2);
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding3 = this.mViewOfflineFloatingWithGroupBinding;
        ImageButton imageButton3 = viewOfflineFloatingWithGroupBinding3 == null ? null : viewOfflineFloatingWithGroupBinding3.btnLocation;
        if (imageButton3 == null) {
            ViewOfflineFloatingBinding viewOfflineFloatingBinding3 = this.mViewOfflineFloatingBinding;
            imageButton3 = viewOfflineFloatingBinding3 == null ? null : viewOfflineFloatingBinding3.btnLocation;
        }
        setBtnLocation(imageButton3);
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding4 = this.mViewOfflineFloatingWithGroupBinding;
        ImageButton imageButton4 = viewOfflineFloatingWithGroupBinding4 == null ? null : viewOfflineFloatingWithGroupBinding4.btnCompass;
        if (imageButton4 == null) {
            ViewOfflineFloatingBinding viewOfflineFloatingBinding4 = this.mViewOfflineFloatingBinding;
            imageButton4 = viewOfflineFloatingBinding4 == null ? null : viewOfflineFloatingBinding4.btnCompass;
        }
        setBtnCompass(imageButton4);
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding5 = this.mViewOfflineFloatingWithGroupBinding;
        ImageButton imageButton5 = viewOfflineFloatingWithGroupBinding5 == null ? null : viewOfflineFloatingWithGroupBinding5.btnMapSwitch;
        if (imageButton5 == null) {
            ViewOfflineFloatingBinding viewOfflineFloatingBinding5 = this.mViewOfflineFloatingBinding;
            imageButton5 = viewOfflineFloatingBinding5 == null ? null : viewOfflineFloatingBinding5.btnMapSwitch;
        }
        setBtnMapSwitch(imageButton5);
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding6 = this.mViewOfflineFloatingWithGroupBinding;
        ImageButton imageButton6 = viewOfflineFloatingWithGroupBinding6 == null ? null : viewOfflineFloatingWithGroupBinding6.btnSetting;
        if (imageButton6 == null) {
            ViewOfflineFloatingBinding viewOfflineFloatingBinding6 = this.mViewOfflineFloatingBinding;
            imageButton6 = viewOfflineFloatingBinding6 == null ? null : viewOfflineFloatingBinding6.btnSetting;
        }
        setBtnSetting(imageButton6);
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding7 = this.mViewOfflineFloatingWithGroupBinding;
        ImageButton imageButton7 = viewOfflineFloatingWithGroupBinding7 == null ? null : viewOfflineFloatingWithGroupBinding7.btnTrackMenu;
        if (imageButton7 == null) {
            ViewOfflineFloatingBinding viewOfflineFloatingBinding7 = this.mViewOfflineFloatingBinding;
            imageButton7 = viewOfflineFloatingBinding7 == null ? null : viewOfflineFloatingBinding7.btnTrackMenu;
        }
        setBtnTrackMenu(imageButton7);
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding8 = this.mViewOfflineFloatingWithGroupBinding;
        setBtnGroup(viewOfflineFloatingWithGroupBinding8 == null ? null : viewOfflineFloatingWithGroupBinding8.btnGroup);
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding9 = this.mViewOfflineFloatingWithGroupBinding;
        setBtnGroupOverview(viewOfflineFloatingWithGroupBinding9 != null ? viewOfflineFloatingWithGroupBinding9.btnGroupOverview : null);
        showMapSwitch(true);
        showOverview(false);
        showGroup(true);
        showTrackMenu(true);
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
        if (i7 != 1) {
            if (i7 != 2) {
                return;
            }
            showMapSwitch(true);
        } else {
            if (TrackUtil.INSTANCE.isTracking()) {
                return;
            }
            showMapSwitch(false);
        }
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

    public final void showGroup(boolean show) {
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding = this.mViewOfflineFloatingWithGroupBinding;
        if (viewOfflineFloatingWithGroupBinding == null) {
            return;
        }
        viewOfflineFloatingWithGroupBinding.setShowGroup(Boolean.valueOf(show));
    }

    public final void showGroupType(boolean show) {
        if (show) {
            showMapSwitch(false);
            showOverview(true);
        } else {
            showMapSwitch(true);
            showOverview(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    public final void showMapSwitch(boolean show) {
        boolean z6;
        ViewOfflineFloatingBinding viewOfflineFloatingBinding = this.mViewOfflineFloatingBinding;
        if (viewOfflineFloatingBinding == null) {
            return;
        }
        if (show) {
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            if (carbitMapSDK.getOfflineEnable() && carbitMapSDK.getOnlineEnable()) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        viewOfflineFloatingBinding.setShowMapSwitch(Boolean.valueOf(z6));
    }

    public final void showOverview(boolean show) {
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding = this.mViewOfflineFloatingWithGroupBinding;
        if (viewOfflineFloatingWithGroupBinding == null) {
            return;
        }
        viewOfflineFloatingWithGroupBinding.setShowOverview(Boolean.valueOf(show));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final void showTrackMenu(boolean show) {
        boolean z6;
        if (show) {
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            if (carbitMapSDK.getShowTrackMode() == ShowTrackMode.OFFLINE || carbitMapSDK.getShowTrackMode() == ShowTrackMode.BOTH) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        ViewOfflineFloatingBinding viewOfflineFloatingBinding = this.mViewOfflineFloatingBinding;
        if (viewOfflineFloatingBinding != null) {
            viewOfflineFloatingBinding.setShowTrackMenu(Boolean.valueOf(z6));
        }
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding = this.mViewOfflineFloatingWithGroupBinding;
        if (viewOfflineFloatingWithGroupBinding == null) {
            return;
        }
        viewOfflineFloatingWithGroupBinding.setShowTrackMenu(Boolean.valueOf(z6));
    }

    public final void setTrackingDrawable(@DrawableRes int idNormal, @DrawableRes int idPressed) {
        ViewOfflineFloatingBinding viewOfflineFloatingBinding = this.mViewOfflineFloatingBinding;
        if (viewOfflineFloatingBinding != null) {
            viewOfflineFloatingBinding.setTrackingDrawable(ContextCompat.getDrawable(getContext(), idNormal));
            viewOfflineFloatingBinding.setTrackingPressedDrawable(ContextCompat.getDrawable(getContext(), idPressed));
        }
        ViewOfflineFloatingWithGroupBinding viewOfflineFloatingWithGroupBinding = this.mViewOfflineFloatingWithGroupBinding;
        if (viewOfflineFloatingWithGroupBinding == null) {
            return;
        }
        viewOfflineFloatingWithGroupBinding.setTrackingDrawable(ContextCompat.getDrawable(getContext(), idNormal));
        viewOfflineFloatingWithGroupBinding.setTrackingPressedDrawable(ContextCompat.getDrawable(getContext(), idPressed));
    }
}
