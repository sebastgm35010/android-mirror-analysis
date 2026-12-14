package com.carbit.map.sdk.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.blankj.utilcode.util.SPUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.location.FakeRouteLocationProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/carbit/map/sdk/broadcast/ConfigBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConfigBroadcastReceiver extends BroadcastReceiver {

    @NotNull
    public static final String BROADCAST_ACTION = "com.carbit.map.config";

    @NotNull
    public static final String KEY_CONFIG_DEVICE_ID = "KEY_CONFIG_DEVICE_ID";

    @NotNull
    public static final String KEY_CONFIG_FAKE_LOCATION = "KEY_CONFIG_FAKE_LOCATION";

    @NotNull
    public static final String KEY_CONFIG_FAKE_LOCATION_GPS = "KEY_CONFIG_FAKE_LOCATION_GPS";

    @NotNull
    public static final String KEY_CONFIG_FAKE_LOCATION_TYPE = "KEY_CONFIG_FAKE_LOCATION_TYPE";

    @NotNull
    public static final String KEY_CONFIG_FAKE_NAVIGATION = "KEY_CONFIG_FAKE_NAVIGATION";

    @NotNull
    public static final String KEY_DEMO_LOGIN_USER = "KEY_DEMO_LOGIN_USER";

    @NotNull
    public static final String TAG = "ConfigBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        String str;
        String str2;
        Intrinsics.j(context, "context");
        Intrinsics.j(intent, "intent");
        if (Intrinsics.e(intent.getAction(), BROADCAST_ACTION)) {
            String stringExtra = intent.getStringExtra("deviceId");
            boolean booleanExtra = intent.getBooleanExtra("fakeLocation", false);
            int intExtra = intent.getIntExtra("fakeLocationArea", -1);
            String stringExtra2 = intent.getStringExtra("fakeLocationGps");
            boolean booleanExtra2 = intent.getBooleanExtra("fakeNavigation", false);
            if (stringExtra != null && stringExtra.length() != 0) {
                SPUtils.getInstance().put(KEY_CONFIG_DEVICE_ID, stringExtra);
            }
            SPUtils.getInstance().put(KEY_CONFIG_FAKE_LOCATION, booleanExtra);
            if (stringExtra2 == null || stringExtra2.length() == 0) {
                SPUtils.getInstance().put(KEY_CONFIG_FAKE_LOCATION_TYPE, 0);
                if (intExtra >= 0) {
                    SPUtils.getInstance().put(FakeRouteLocationProvider.ROUTE_AREA, intExtra);
                }
                SPUtils.getInstance().remove(FakeRouteLocationProvider.ROUTE_LINE_STRING);
                SPUtils.getInstance().remove(FakeRouteLocationProvider.ROUTE_POSITION);
            } else {
                SPUtils.getInstance().put(KEY_CONFIG_FAKE_LOCATION_TYPE, 1);
                SPUtils.getInstance().put(KEY_CONFIG_FAKE_LOCATION_GPS, stringExtra2);
                L.d(TAG, Intrinsics.s("fakeLocationGps = ", stringExtra2));
            }
            SPUtils.getInstance().put(KEY_CONFIG_FAKE_NAVIGATION, booleanExtra2);
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append("设置成功 ,");
            String strS = "";
            if (stringExtra == null || stringExtra.length() == 0) {
                str = "";
            } else {
                str = "设备号 " + ((Object) stringExtra) + " ,";
            }
            sb.append(str);
            sb.append("虚拟定位 ");
            sb.append(booleanExtra ? "开" : "关");
            sb.append(" ,");
            if (intExtra >= 0 && booleanExtra) {
                if (intExtra == 1) {
                    str2 = "美国";
                } else if (intExtra != 2) {
                    str2 = intExtra != 3 ? "武汉" : "意大利";
                } else {
                    str2 = "新西兰";
                }
                strS = Intrinsics.s("虚拟定位区域 ", str2);
            }
            sb.append(strS);
            sb.append(" ,模拟导航 ");
            sb.append(booleanExtra2 ? "开" : "关");
            sb.append(" ,在后台杀掉APP后重试!");
            XPopupUtil.showToast$default(xPopupUtil, sb.toString(), 0L, 2, null);
        }
    }
}
