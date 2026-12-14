package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import com.blankj.utilcode.util.NetworkUtils;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.MapSettingUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.ec.EcBaseActivity;
import net.easyconn.carman.system.fragment.DebugFragment;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.BacKMirrorTools;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapThemeModeUtils;
import net.easyconn.carman.utils.MapboxDataHelper;
import net.easyconn.carman.utils.MapboxUtils;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.ShareUtil;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class l0 extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CarbitMapView f55925b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f55926f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private List f55927g0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ConnectivityManager f55929i0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f55928h0 = true;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final ConnectivityManager.NetworkCallback f55930j0 = new a();

    class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b() {
            if (NetworkUtils.isConnected()) {
                return;
            }
            net.easyconn.carman.common.base.mirror.v.e(R.string.network_error);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            L.d(l0.this.TAG(), "Network onLost");
            l0.this.f55925b.postDelayed(new Runnable() { // from class: net.easyconn.carman.mirror.k0
                @Override // java.lang.Runnable
                public final void run() {
                    l0.a.b();
                }
            }, 1000L);
        }
    }

    class b implements BacKMirrorTools.EditFinishCallBack {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f55932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f55933b;

        b(Function0 function0, TextView textView) {
            this.f55932a = function0;
            this.f55933b = textView;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public boolean getShadeState() {
            return false;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onEditDown() {
            Function0 function0 = this.f55932a;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onHideSoftInput() {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public Void onItemClick(int i7) {
            return null;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public Void onLoadMore() {
            return null;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onSelectionChange(int i7, int i8) {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void setShadeState(boolean z6) {
            L.d(l0.this.TAG(), "setShadeState: " + z6);
            this.f55933b.setVisibility(z6 ? 0 : 8);
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onTextChanged(String str) {
        }
    }

    class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
            MapboxDataHelper.mDebugProtocolNew = z6;
        }
    }

    class d implements MapboxDataHelper.HudDebugListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ListView f55936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SimpleAdapter f55937b;

        d(ListView listView, SimpleAdapter simpleAdapter) {
            this.f55936a = listView;
            this.f55937b = simpleAdapter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(ListView listView, String str, int i7, SimpleAdapter simpleAdapter) {
            listView.setVisibility(0);
            HashMap map = new HashMap();
            map.put("key", str);
            map.put("index", String.valueOf(i7));
            l0.this.f55927g0.add(map);
            simpleAdapter.notifyDataSetChanged();
        }

        @Override // net.easyconn.carman.utils.MapboxDataHelper.HudDebugListener
        public void onHudInfoChange(final String str, final int i7) {
            final ListView listView = this.f55936a;
            final SimpleAdapter simpleAdapter = this.f55937b;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.m0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55942b.b(listView, str, i7, simpleAdapter);
                }
            });
        }
    }

    public l0(int i7) {
        this.f55926f0 = 0;
        this.f55926f0 = i7;
    }

    private static String I(int i7) {
        if (i7 == 0) {
            return m5.b.MAPBOX_MAP.value;
        }
        if (i7 == 1) {
            return m5.b.MAPBOX_TRACK.value;
        }
        if (i7 != 2) {
            return null;
        }
        return m5.b.MAPBOX_GROUP.value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit K() {
        int i7 = this.f55926f0;
        if (i7 == 1) {
            this.f55925b.showTrackMenu(null);
        } else if (i7 == 2) {
            this.f55925b.openGroupList();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit L(Boolean bool) {
        this.f55928h0 = !bool.booleanValue();
        net.easyconn.carman.common.base.mirror.h.f().d();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit M(TextView textView, EditText editText, String str, Integer num, Function0 function0) {
        BacKMirrorTools.INSTANCE.registSoftInput(new l2.m(editText), str, num.intValue(), new b(function0, textView), q2.h0.F().G() != null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit N(EditText editText) {
        BacKMirrorTools.INSTANCE.stopSafeDriveOverlay();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit O(File file, Function0 function0) {
        ShareUtil.shareImageFile(getContext(), file);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit Q() {
        if (!(getContext() instanceof EcBaseActivity)) {
            return null;
        }
        ((EcBaseActivity) getContext()).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
        return null;
    }

    public boolean J() {
        return this.f55928h0;
    }

    public void R() {
        CarbitMapView carbitMapView = this.f55925b;
        if (carbitMapView != null) {
            carbitMapView.onThemeUpdate();
        }
        TranslucentStatusUtil.setTextDark(getContext(), !MapThemeModeUtils.get().isNight());
        Resources resources = getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        resources.getConfiguration().uiMode = MapThemeModeUtils.get().isNight() ? 32 : 16;
        resources.updateConfiguration(configuration, displayMetrics);
    }

    public void S(boolean z6) {
        this.f55925b.setShowMirrorWidget(z6);
        if (z6) {
            this.f55925b.setMirrorButtonEvent(new Function0() { // from class: net.easyconn.carman.mirror.j0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f55912b.Q();
                }
            });
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "MirrorMapLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return R.id.mirror_map_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.layer_mirror_map;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        return !this.f55925b.onBackPressed();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) throws Throwable {
        super.onCreate(view);
        L.d("MirrorMapLayer", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
        TranslucentStatusUtil.setTextDark(getContext(), !MapThemeModeUtils.get().isNight());
        Resources resources = getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        resources.getConfiguration().uiMode = MapThemeModeUtils.get().isNight() ? 32 : 16;
        resources.updateConfiguration(configuration, displayMetrics);
        MapboxUtils.setOnStartNavigationListener();
        SpUtil.put(getContext(), MapHelper.EVENT_NAV_MAP_SELECT, Boolean.FALSE);
        if (getContext() instanceof Activity) {
            CarbitMapModeManager.isFullView = true;
        } else {
            CarbitMapModeManager.isFullView = false;
        }
        EventBus eventBus = EventBus.getDefault();
        int i7 = 23;
        if (m2.e.h().H()) {
            if (!Accounts.isLogin(getContext())) {
                i7 = 21;
            } else if (!y3.b.f()) {
                i7 = 22;
            }
        }
        eventBus.post(new g2.a(1901, Integer.valueOf(i7)));
        if (Config.isSdk() && m2.e.b().f()) {
            new HttpPsnActivateFunctionApi(q2.h0.F().E().g()).activateFunction(new String[]{I(0)});
        }
        CarbitMapView carbitMapView = new CarbitMapView(getContext(), null, false, OrientationManager.get().isLand(getContext()));
        this.f55925b = carbitMapView;
        carbitMapView.setStartType(this.f55926f0);
        ((ViewGroup) view.findViewById(net.easyconn.carman.ec.R.id.root)).addView(this.f55925b, 0);
        this.f55925b.setShowZoomWidget(!(getContext() instanceof Activity));
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        if (b0VarM.n() && b0VarM.k0()) {
            S(true);
            if (getContext() instanceof EcBaseActivity) {
                ((EcBaseActivity) getContext()).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
            }
        }
        this.f55925b.checkOnlineNavigationMode(new Function0() { // from class: net.easyconn.carman.mirror.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f55866b.K();
            }
        });
        this.f55925b.setOnShowToolBarListener(new Function1() { // from class: net.easyconn.carman.mirror.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f55879b.L((Boolean) obj);
            }
        });
        final TextView textView = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_input_on_phone);
        if (getContext() instanceof Activity) {
            this.f55925b.setSupportSharePlatform(true);
            this.f55925b.setShareImageCallback(new Function2() { // from class: net.easyconn.carman.mirror.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return this.f55904b.O((File) obj, (Function0) obj2);
                }
            });
        } else {
            this.f55925b.setEditTextAttachCallback(new Function4() { // from class: net.easyconn.carman.mirror.f0
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return this.f55886b.M(textView, (EditText) obj, (String) obj2, (Integer) obj3, (Function0) obj4);
                }
            });
            this.f55925b.setEditTextDetachCallback(new Function1() { // from class: net.easyconn.carman.mirror.g0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return l0.N((EditText) obj);
                }
            });
        }
        if (!NetworkUtils.isConnected()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.network_error);
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) getContext().getSystemService("connectivity");
        this.f55929i0 = connectivityManager;
        if (connectivityManager != null) {
            connectivityManager.requestNetwork(new NetworkRequest.Builder().build(), this.f55930j0);
        }
        net.easyconn.carman.i1.onAction(NewMotion.MAPBOX_MAP_STYLE.value, MapSettingUtil.INSTANCE.getMapStyle().name());
        final View viewFindViewById = view.findViewById(net.easyconn.carman.ec.R.id.hud_debug_view);
        viewFindViewById.setVisibility(DebugFragment.f57351u0 ? 0 : 8);
        CheckBox checkBox = (CheckBox) view.findViewById(net.easyconn.carman.ec.R.id.checkbox);
        checkBox.setChecked(MapboxDataHelper.mDebugProtocolNew);
        checkBox.setOnCheckedChangeListener(new c());
        view.findViewById(net.easyconn.carman.ec.R.id.tv_close).setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                viewFindViewById.setVisibility(8);
            }
        });
        ListView listView = (ListView) view.findViewById(net.easyconn.carman.ec.R.id.listView);
        this.f55927g0 = new ArrayList();
        SimpleAdapter simpleAdapter = new SimpleAdapter(getContext(), this.f55927g0, net.easyconn.carman.ec.R.layout.item_hud_debug, new String[]{"key", "index"}, new int[]{net.easyconn.carman.ec.R.id.text1, net.easyconn.carman.ec.R.id.text2});
        listView.setAdapter((ListAdapter) simpleAdapter);
        listView.setVisibility(8);
        MapboxDataHelper.getInstance().setHudDebugListener(new d(listView, simpleAdapter));
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        L.d("MirrorMapLayer", "onDestroy");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        CarbitMapView carbitMapView = this.f55925b;
        if (carbitMapView != null) {
            carbitMapView.onDestroy();
        }
        ConnectivityManager connectivityManager = this.f55929i0;
        if (connectivityManager != null) {
            connectivityManager.unregisterNetworkCallback(this.f55930j0);
        }
        MapboxDataHelper.getInstance().setHudDebugListener(null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        L.d("MirrorMapLayer", "onEventMainThread: eventCenter = " + aVar.b());
        if (aVar.b() == 1703) {
            R();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPause() {
        super.onPause();
        CarbitMapView carbitMapView = this.f55925b;
        if (carbitMapView != null) {
            carbitMapView.onStop();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        CarbitMapView carbitMapView = this.f55925b;
        if (carbitMapView != null) {
            carbitMapView.onStart();
        }
    }
}
