package com.carbit.map.sdk.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewSettingBinding;
import com.carbit.map.sdk.enums.DistanceUnitType;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.SkinType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.SettingMapStyleAdapter;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.FileDownloadUtil;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.carbit.map.sdk.utils.SpacesItemDecoration;
import com.carbit.map.sdk.utils.SunriseSunsetUtil;
import com.carbit.skin.loader.SkinManager;
import com.lxj.xpopup.impl.LoadingPopupView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001QB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0002J\u0006\u0010;\u001a\u000208J\b\u0010<\u001a\u000208H\u0014J\b\u0010=\u001a\u00020\tH\u0016J\b\u0010>\u001a\u000208H\u0016J\b\u0010?\u001a\u000208H\u0014J\u0010\u0010@\u001a\u0002082\u0006\u0010A\u001a\u00020BH\u0007J\b\u0010C\u001a\u000208H\u0016J\u000e\u0010D\u001a\u0002082\u0006\u0010E\u001a\u00020\tJ\u0006\u0010F\u001a\u000208J\u0006\u0010G\u001a\u000208J\u0006\u0010H\u001a\u000208J\u0010\u0010I\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0002J(\u0010K\u001a\u0002082\u0006\u0010L\u001a\u00020\t2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010N2\f\u0010O\u001a\b\u0012\u0004\u0012\u0002080PR$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u000eR\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R$\u0010%\u001a\u00020$2\u0006\u0010\b\u001a\u00020$@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010+\u001a\u00020*2\u0006\u0010\b\u001a\u00020*@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000eR\u000e\u00103\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R$\u00104\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\f\"\u0004\b6\u0010\u000e¨\u0006R"}, d2 = {"Lcom/carbit/map/sdk/ui/view/SettingView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewSettingBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", EasyDriveProp.VALUE, "", "autoTrackSwitch", "getAutoTrackSwitch", "()Z", "setAutoTrackSwitch", "(Z)V", "Lcom/carbit/map/sdk/enums/DistanceUnitType;", "distanceUnit", "getDistanceUnit", "()Lcom/carbit/map/sdk/enums/DistanceUnitType;", "setDistanceUnit", "(Lcom/carbit/map/sdk/enums/DistanceUnitType;)V", "isOffline", "setOffline", "mAdapter", "Lcom/carbit/map/sdk/ui/adapter/SettingMapStyleAdapter;", "mLoading", "Lcom/lxj/xpopup/impl/LoadingPopupView;", "getMLoading", "()Lcom/lxj/xpopup/impl/LoadingPopupView;", "setMLoading", "(Lcom/lxj/xpopup/impl/LoadingPopupView;)V", "map3DSwitch", "getMap3DSwitch", "setMap3DSwitch", "mapDownloadListener", "Lcom/carbit/map/sdk/utils/FileDownloadUtil$OnDownloadListener;", "Lcom/carbit/map/sdk/enums/MapStyle;", "mapStyle", "getMapStyle", "()Lcom/carbit/map/sdk/enums/MapStyle;", "setMapStyle", "(Lcom/carbit/map/sdk/enums/MapStyle;)V", "Lcom/carbit/map/sdk/enums/SkinType;", "skinType", "getSkinType", "()Lcom/carbit/map/sdk/enums/SkinType;", "setSkinType", "(Lcom/carbit/map/sdk/enums/SkinType;)V", "trafficSwitch", "getTrafficSwitch", "setTrafficSwitch", "trailDownloadListener", "voiceSwitch", "getVoiceSwitch", "setVoiceSwitch", "changeStyleByIndex", "", "index", "", "init", "onAttachedToWindow", "onBackPressed", "onDestroy", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onThemeUpdate", "setLand", "land", "setNavigationMode", "setOfflineMode", "setOnlineMode", "switchSkinType", "mode", "verifyRights", "verifyWifi", "verifyWifiMsg", "", "doNext", "Lkotlin/Function0;", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SettingView extends CustomView<ViewSettingBinding> {

    @NotNull
    private static final String TAG = "SettingView";
    private boolean autoTrackSwitch;

    @NotNull
    private DistanceUnitType distanceUnit;
    private boolean isOffline;
    private SettingMapStyleAdapter mAdapter;

    @Nullable
    private LoadingPopupView mLoading;
    private boolean map3DSwitch;
    private FileDownloadUtil.OnDownloadListener mapDownloadListener;

    @NotNull
    private MapStyle mapStyle;

    @NotNull
    private SkinType skinType;
    private boolean trafficSwitch;
    private FileDownloadUtil.OnDownloadListener trailDownloadListener;
    private boolean voiceSwitch;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MapStyle.values().length];
            iArr[MapStyle.DEFAULT.ordinal()] = 1;
            iArr[MapStyle.BLUE.ordinal()] = 2;
            iArr[MapStyle.GOLDEN.ordinal()] = 3;
            iArr[MapStyle.PINK.ordinal()] = 4;
            iArr[MapStyle.BRIGHT.ordinal()] = 5;
            iArr[MapStyle.SATELLITE.ordinal()] = 6;
            iArr[MapStyle.OUTDOORS.ordinal()] = 7;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MessageType.values().length];
            iArr2[MessageType.CONTROL_SWITCH_3D.ordinal()] = 1;
            iArr2[MessageType.CONTROL_TRAFFIC.ordinal()] = 2;
            iArr2[MessageType.CONTROL_SKIN_TYPE.ordinal()] = 3;
            iArr2[MessageType.UPDATE_RIGHTS_TIME.ordinal()] = 4;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SettingView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(context, "context");
    }

    private final void changeStyleByIndex(int index) {
        MapStyle mapStyle;
        if (index == 1) {
            mapStyle = MapStyle.BLUE;
        } else if (index == 2) {
            mapStyle = MapStyle.GOLDEN;
        } else if (index != 3) {
            mapStyle = index != 4 ? MapStyle.DEFAULT : MapStyle.BRIGHT;
        } else {
            mapStyle = MapStyle.PINK;
        }
        setMapStyle(mapStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    public static final void m1477init$lambda0(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    public static final void m1478init$lambda1(SettingView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        this$0.changeStyleByIndex(i7);
        SettingMapStyleAdapter settingMapStyleAdapter = this$0.mAdapter;
        SettingMapStyleAdapter settingMapStyleAdapter2 = null;
        if (settingMapStyleAdapter == null) {
            Intrinsics.B("mAdapter");
            settingMapStyleAdapter = null;
        }
        settingMapStyleAdapter.setSelectIndex(i7);
        SettingMapStyleAdapter settingMapStyleAdapter3 = this$0.mAdapter;
        if (settingMapStyleAdapter3 == null) {
            Intrinsics.B("mAdapter");
        } else {
            settingMapStyleAdapter2 = settingMapStyleAdapter3;
        }
        settingMapStyleAdapter2.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-10, reason: not valid java name */
    public static final void m1479init$lambda10(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setTrafficSwitch(!this$0.getTrafficSwitch());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-11, reason: not valid java name */
    public static final void m1480init$lambda11(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.switchSkinType(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-12, reason: not valid java name */
    public static final void m1481init$lambda12(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.switchSkinType(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-13, reason: not valid java name */
    public static final void m1482init$lambda13(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.switchSkinType(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-14, reason: not valid java name */
    public static final void m1483init$lambda14(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setDistanceUnit(DistanceUnitType.AUTOMATIC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-15, reason: not valid java name */
    public static final void m1484init$lambda15(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setDistanceUnit(DistanceUnitType.METRIC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-16, reason: not valid java name */
    public static final void m1485init$lambda16(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setDistanceUnit(DistanceUnitType.IMPERIAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: init$lambda-17, reason: not valid java name */
    public static final void m1486init$lambda17(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        FrameLayout frameLayout = this$0.getMBinding().vgNext;
        Context context = this$0.getContext();
        Intrinsics.i(context, "context");
        frameLayout.addView(new MapUpdateView(context, null, 2, 0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-18, reason: not valid java name */
    public static final void m1487init$lambda18(View view) {
        Function0<Unit> aboutOnClickListener = CarbitMapSDK.INSTANCE.getAboutOnClickListener();
        if (aboutOnClickListener == null) {
            return;
        }
        aboutOnClickListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-2, reason: not valid java name */
    public static final boolean m1488init$lambda2(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-3, reason: not valid java name */
    public static final void m1489init$lambda3(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        verifyRights$default(this$0, false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.SettingView$init$4$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1496invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1496invoke() {
                EventBus.getDefault().post(new MessageEvent(MessageType.GO_ORDER));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-4, reason: not valid java name */
    public static final void m1490init$lambda4(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        SettingMapStyleAdapter settingMapStyleAdapter = this$0.mAdapter;
        if (settingMapStyleAdapter == null) {
            Intrinsics.B("mAdapter");
            settingMapStyleAdapter = null;
        }
        this$0.changeStyleByIndex(settingMapStyleAdapter.getSelectIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-5, reason: not valid java name */
    public static final void m1491init$lambda5(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setMapStyle(MapStyle.SATELLITE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-6, reason: not valid java name */
    public static final void m1492init$lambda6(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setMapStyle(MapStyle.OUTDOORS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-7, reason: not valid java name */
    public static final void m1493init$lambda7(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setVoiceSwitch(!this$0.getVoiceSwitch());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-8, reason: not valid java name */
    public static final void m1494init$lambda8(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setMap3DSwitch(!this$0.getMap3DSwitch());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-9, reason: not valid java name */
    public static final void m1495init$lambda9(SettingView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.setAutoTrackSwitch(!this$0.getAutoTrackSwitch());
    }

    private final void switchSkinType(int mode) {
        if (mode == 0) {
            setSkinType(SkinType.AUTOMATIC);
            SunriseSunsetUtil.INSTANCE.startTimer(0L);
        } else if (mode == 1) {
            setSkinType(SkinType.LIGHT);
            CarbitMapSDKKt.skinChangedListeners(false, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.SettingView.switchSkinType.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1497invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1497invoke() {
                    SkinManager.getInstance().restoreDefaultTheme();
                }
            });
            SunriseSunsetUtil.INSTANCE.stopTimer();
        } else {
            if (mode != 2) {
                return;
            }
            setSkinType(SkinType.DARK);
            CarbitMapSDKKt.skinChangedListeners(true, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.SettingView.switchSkinType.2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1498invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1498invoke() {
                    SkinManager.getInstance().loadSkin("skinDark.skin", null);
                }
            });
            SunriseSunsetUtil.INSTANCE.stopTimer();
        }
    }

    public static /* synthetic */ void verifyRights$default(SettingView settingView, boolean z6, String str, Function0 function0, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        settingView.verifyRights(z6, str, function0);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final boolean getAutoTrackSwitch() {
        return this.autoTrackSwitch;
    }

    @NotNull
    public final DistanceUnitType getDistanceUnit() {
        return this.distanceUnit;
    }

    @Nullable
    public final LoadingPopupView getMLoading() {
        return this.mLoading;
    }

    public final boolean getMap3DSwitch() {
        return this.map3DSwitch;
    }

    @NotNull
    public final MapStyle getMapStyle() {
        return this.mapStyle;
    }

    @NotNull
    public final SkinType getSkinType() {
        return this.skinType;
    }

    public final boolean getTrafficSwitch() {
        return this.trafficSwitch;
    }

    public final boolean getVoiceSwitch() {
        return this.voiceSwitch;
    }

    public final void init() {
        setVisibility(8);
        getMBinding().toolbar.setOnBackClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1477init$lambda0(this.f2076b, view);
            }
        });
        String string = getContext().getString(R.string.map_style_default);
        Intrinsics.i(string, "context.getString(R.string.map_style_default)");
        String string2 = getContext().getString(R.string.map_style_blue);
        Intrinsics.i(string2, "context.getString(R.string.map_style_blue)");
        String string3 = getContext().getString(R.string.map_style_gold);
        Intrinsics.i(string3, "context.getString(R.string.map_style_gold)");
        String string4 = getContext().getString(R.string.map_style_pink);
        Intrinsics.i(string4, "context.getString(R.string.map_style_pink)");
        String string5 = getContext().getString(R.string.map_style_light);
        Intrinsics.i(string5, "context.getString(R.string.map_style_light)");
        SettingMapStyleAdapter settingMapStyleAdapter = new SettingMapStyleAdapter(kotlin.collections.f.g(string, string2, string3, string4, string5));
        this.mAdapter = settingMapStyleAdapter;
        settingMapStyleAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.l1
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                SettingView.m1478init$lambda1(this.f2078a, baseQuickAdapter, view, i7);
            }
        });
        getMBinding().getRoot().setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.m1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SettingView.m1488init$lambda2(view, motionEvent);
            }
        });
        ViewSettingBinding mBinding = getMBinding();
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        mBinding.setShowChangeSkin(Boolean.valueOf(carbitMapSDK.getSkinEnable()));
        getMBinding().vRights.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1489init$lambda3(this.f2081b, view);
            }
        });
        getMBinding().ivStyleStreet.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1490init$lambda4(this.f2084b, view);
            }
        });
        getMBinding().ivStyleSatellite.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1491init$lambda5(this.f2086b, view);
            }
        });
        getMBinding().ivStyleTerrain.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1492init$lambda6(this.f2089b, view);
            }
        });
        ViewSettingBinding mBinding2 = getMBinding();
        SettingMapStyleAdapter settingMapStyleAdapter2 = this.mAdapter;
        if (settingMapStyleAdapter2 == null) {
            Intrinsics.B("mAdapter");
            settingMapStyleAdapter2 = null;
        }
        mBinding2.setAdapter(settingMapStyleAdapter2);
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        setMapStyle(mapSettingUtil.getMapStyle());
        setVoiceSwitch(mapSettingUtil.getVoiceSwitch());
        setMap3DSwitch(mapSettingUtil.get3DSwitch());
        setAutoTrackSwitch(mapSettingUtil.getAutoTrackSwitch());
        setTrafficSwitch(mapSettingUtil.getTrafficSwitch());
        setSkinType(mapSettingUtil.getSkinType());
        setDistanceUnit(mapSettingUtil.getDistanceUnit());
        getMBinding().ivVoiceSwitch.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1493init$lambda7(this.f2092b, view);
            }
        });
        getMBinding().iv3dSwitch.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1494init$lambda8(this.f2095b, view);
            }
        });
        getMBinding().ivAutoTrackSwitch.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1495init$lambda9(this.f2137b, view);
            }
        });
        getMBinding().ivTrafficSwitch.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.u1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1479init$lambda10(this.f2213b, view);
            }
        });
        getMBinding().tvSkinAutomatic.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1480init$lambda11(this.f2215b, view);
            }
        });
        getMBinding().tvSkinDay.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1481init$lambda12(this.f2217b, view);
            }
        });
        getMBinding().tvSkinNight.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1482init$lambda13(this.f2220b, view);
            }
        });
        getMBinding().tvDistanceUnitAutomatic.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1483init$lambda14(this.f2225b, view);
            }
        });
        getMBinding().tvDistanceUnitKm.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1484init$lambda15(this.f2228b, view);
            }
        });
        getMBinding().tvDistanceUnitMi.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1485init$lambda16(this.f1945b, view);
            }
        });
        getMBinding().vUpdate.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1486init$lambda17(this.f1949b, view);
            }
        });
        getMBinding().setShowAbout(Boolean.valueOf(carbitMapSDK.getShowAbout()));
        getMBinding().vAbout.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingView.m1487init$lambda18(view);
            }
        });
    }

    /* JADX INFO: renamed from: isOffline, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        EventBus.getDefault().register(this);
        super.onAttachedToWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public boolean onBackPressed() {
        setVisibility(8);
        CarbitMapView carbitMapView = getCarbitMapView();
        if (carbitMapView == null) {
            return false;
        }
        carbitMapView.checkShowStatusBarOrNot();
        return false;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onDestroy() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        Intrinsics.j(event, "event");
        L.d(TAG, Intrinsics.s("onMessageEvent: ", event.getType()));
        int i7 = WhenMappings.$EnumSwitchMapping$1[event.getType().ordinal()];
        if (i7 == 1) {
            setMap3DSwitch(event.getBoolean());
            return;
        }
        if (i7 == 2) {
            setTrafficSwitch(event.getBoolean());
            return;
        }
        if (i7 == 3) {
            switchSkinType(event.getInt());
        } else {
            if (i7 != 4) {
                return;
            }
            if (this.isOffline) {
                getMBinding().setRightsTime(CarbitMapSDK.INSTANCE.getOfflinePeriod());
            } else {
                getMBinding().setRightsTime(CarbitMapSDK.INSTANCE.getOnlinePeriod());
            }
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        getMBinding().toolbar.onThemeUpdate();
        super.onThemeUpdate();
        FrameLayout frameLayout = getMBinding().vgNext;
        Intrinsics.i(frameLayout, "mBinding.vgNext");
        for (View view : ViewGroupKt.getChildren(frameLayout)) {
            if (view instanceof CustomView) {
                ((CustomView) view).onThemeUpdate();
            }
        }
    }

    public final void setAutoTrackSwitch(boolean z6) {
        getMBinding().setAutoTrackSwitch(Boolean.valueOf(z6));
        MapSettingUtil.INSTANCE.setAutoTrackSwitch(z6);
        this.autoTrackSwitch = z6;
    }

    public final void setDistanceUnit(@NotNull DistanceUnitType value) {
        Intrinsics.j(value, "value");
        getMBinding().setDistanceUnit(value);
        MapSettingUtil.INSTANCE.setDistanceUnit(value);
        this.distanceUnit = value;
        Function1<Integer, Unit> distanceUnitTypeCallback = CarbitMapSDK.INSTANCE.getDistanceUnitTypeCallback();
        if (distanceUnitTypeCallback != null) {
            distanceUnitTypeCallback.invoke(Integer.valueOf(value.ordinal()));
        }
        EventBus.getDefault().post(new MessageEvent(MessageType.CHANGE_DISTANCE_UNIT));
    }

    public final void setLand(boolean land) {
        RecyclerView.LayoutManager layoutManager = getMBinding().rvMapStyle.getLayoutManager();
        if (layoutManager == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        gridLayoutManager.setSpanCount(land ? CarbitMapSDK.INSTANCE.getSettingStyleSpanCount() : 3);
        getMBinding().rvMapStyle.addItemDecoration(new SpacesItemDecoration(gridLayoutManager.getSpanCount(), getContext().getResources().getDimensionPixelSize(R.dimen.dp_13)));
    }

    public final void setMLoading(@Nullable LoadingPopupView loadingPopupView) {
        this.mLoading = loadingPopupView;
    }

    public final void setMap3DSwitch(boolean z6) {
        getMBinding().setMap3DSwitch(Boolean.valueOf(z6));
        MapSettingUtil.INSTANCE.set3DSwitch(z6);
        EventBus.getDefault().post(new MessageEvent(MessageType.SWITCH_3D));
        this.map3DSwitch = z6;
    }

    public final void setMapStyle(@NotNull MapStyle value) {
        Intrinsics.j(value, "value");
        getMBinding().setMapStyle(value);
        MapSettingUtil.INSTANCE.setMapStyle(value);
        int i7 = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        SettingMapStyleAdapter settingMapStyleAdapter = null;
        if (i7 == 1) {
            SettingMapStyleAdapter settingMapStyleAdapter2 = this.mAdapter;
            if (settingMapStyleAdapter2 == null) {
                Intrinsics.B("mAdapter");
                settingMapStyleAdapter2 = null;
            }
            settingMapStyleAdapter2.setSelectIndex(0);
        } else if (i7 == 2) {
            SettingMapStyleAdapter settingMapStyleAdapter3 = this.mAdapter;
            if (settingMapStyleAdapter3 == null) {
                Intrinsics.B("mAdapter");
                settingMapStyleAdapter3 = null;
            }
            settingMapStyleAdapter3.setSelectIndex(1);
        } else if (i7 == 3) {
            SettingMapStyleAdapter settingMapStyleAdapter4 = this.mAdapter;
            if (settingMapStyleAdapter4 == null) {
                Intrinsics.B("mAdapter");
                settingMapStyleAdapter4 = null;
            }
            settingMapStyleAdapter4.setSelectIndex(2);
        } else if (i7 == 4) {
            SettingMapStyleAdapter settingMapStyleAdapter5 = this.mAdapter;
            if (settingMapStyleAdapter5 == null) {
                Intrinsics.B("mAdapter");
                settingMapStyleAdapter5 = null;
            }
            settingMapStyleAdapter5.setSelectIndex(3);
        } else if (i7 == 5) {
            SettingMapStyleAdapter settingMapStyleAdapter6 = this.mAdapter;
            if (settingMapStyleAdapter6 == null) {
                Intrinsics.B("mAdapter");
                settingMapStyleAdapter6 = null;
            }
            settingMapStyleAdapter6.setSelectIndex(4);
        }
        SettingMapStyleAdapter settingMapStyleAdapter7 = this.mAdapter;
        if (settingMapStyleAdapter7 == null) {
            Intrinsics.B("mAdapter");
        } else {
            settingMapStyleAdapter = settingMapStyleAdapter7;
        }
        settingMapStyleAdapter.notifyDataSetChanged();
        EventBus.getDefault().post(new MessageEvent(MessageType.CHANGE_MAP_STYLE));
        this.mapStyle = value;
    }

    public final void setNavigationMode() {
        this.isOffline = false;
        getMBinding().setTitle(getContext().getString(R.string.navi_settings));
        ViewSettingBinding mBinding = getMBinding();
        Boolean bool = Boolean.TRUE;
        mBinding.setShowMapStyle(bool);
        ViewSettingBinding mBinding2 = getMBinding();
        Boolean bool2 = Boolean.FALSE;
        mBinding2.setShow3D(bool2);
        getMBinding().setShowVoice(bool);
        getMBinding().setShowRights(bool2);
        getMBinding().setShowTraffic(bool);
        getMBinding().setShowUpdate(bool2);
        getMBinding().setShowDistanceUnit(bool2);
    }

    public final void setOffline(boolean z6) {
        this.isOffline = z6;
    }

    public final void setOfflineMode() {
        this.isOffline = true;
        getMBinding().setTitle(getContext().getString(R.string.map_settings));
        getMBinding().setRightsLabel(getContext().getString(R.string.offline_rights_end_label));
        ViewSettingBinding mBinding = getMBinding();
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        mBinding.setRightsTime(carbitMapSDK.getOfflinePeriod());
        ViewSettingBinding mBinding2 = getMBinding();
        Boolean bool = Boolean.FALSE;
        mBinding2.setShowMapStyle(bool);
        getMBinding().setShow3D(bool);
        getMBinding().setShowAutoTrack(Boolean.valueOf(carbitMapSDK.getSupportAutoTrack()));
        getMBinding().setShowVoice(bool);
        getMBinding().setShowRights(Boolean.valueOf(carbitMapSDK.getRightLimit()));
        getMBinding().setShowTraffic(bool);
        getMBinding().setShowUpdate(Boolean.valueOf(carbitMapSDK.getShowMapUpdate()));
        getMBinding().setShowDistanceUnit(Boolean.valueOf(carbitMapSDK.getShowSettingDistanceUnit()));
    }

    public final void setOnlineMode() {
        this.isOffline = false;
        getMBinding().setTitle(getContext().getString(R.string.map_settings));
        getMBinding().setRightsLabel(getContext().getString(R.string.online_rights_end_label));
        ViewSettingBinding mBinding = getMBinding();
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        mBinding.setRightsTime(carbitMapSDK.getOnlinePeriod());
        ViewSettingBinding mBinding2 = getMBinding();
        Boolean bool = Boolean.TRUE;
        mBinding2.setShowMapStyle(bool);
        getMBinding().setShow3D(bool);
        getMBinding().setShowAutoTrack(Boolean.valueOf(carbitMapSDK.getSupportAutoTrack()));
        ViewSettingBinding mBinding3 = getMBinding();
        Boolean bool2 = Boolean.FALSE;
        mBinding3.setShowVoice(bool2);
        getMBinding().setShowRights(Boolean.valueOf(carbitMapSDK.getRightLimit()));
        getMBinding().setShowTraffic(bool);
        getMBinding().setShowUpdate(bool2);
        getMBinding().setShowDistanceUnit(Boolean.valueOf(carbitMapSDK.getShowSettingDistanceUnit()));
    }

    public final void setSkinType(@NotNull SkinType value) {
        Intrinsics.j(value, "value");
        getMBinding().setSkinType(value);
        MapSettingUtil.INSTANCE.setSkinType(value);
        this.skinType = value;
    }

    public final void setTrafficSwitch(boolean z6) {
        getMBinding().setTrafficSwitch(Boolean.valueOf(z6));
        MapSettingUtil.INSTANCE.setTrafficSwitch(z6);
        EventBus.getDefault().post(new MessageEvent(MessageType.SWITCH_TRAFFIC));
        this.trafficSwitch = z6;
    }

    public final void setVoiceSwitch(boolean z6) {
        getMBinding().setVoiceSwitch(Boolean.valueOf(z6));
        MapSettingUtil.INSTANCE.setVoiceSwitch(z6);
        this.voiceSwitch = z6;
    }

    public final void verifyRights(boolean verifyWifi, @Nullable String verifyWifiMsg, @NotNull Function0<Unit> doNext) {
        Intrinsics.j(doNext, "doNext");
        if (this.isOffline) {
            CarbitMapSDKKt.verifyOfflineRights(verifyWifi, verifyWifiMsg, doNext);
        } else {
            doNext.invoke();
        }
    }

    public /* synthetic */ SettingView(Context context, AttributeSet attributeSet, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SettingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.mapStyle = MapSettingUtil.INSTANCE.getMapStyle();
        this.trafficSwitch = true;
        this.skinType = SkinType.AUTOMATIC;
        this.distanceUnit = DistanceUnitType.AUTOMATIC;
        inflate(R.layout.view_setting);
        init();
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
    }
}
