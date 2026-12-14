package net.easyconn.carman.utils;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class KeyCodeEventUtil {

    @Nullable
    private static Boolean bleHidStatus;

    @NonNull
    private static final Handler mWaitKeyCodeHandler = new Handler(Looper.getMainLooper());

    @NonNull
    private static final Runnable mWaitKeyCodeRunnable = new Runnable() { // from class: net.easyconn.carman.utils.KeyCodeEventUtil.1
        @Override // java.lang.Runnable
        public void run() {
            L.d("KeyCodeEventUtil", "mWaitKeyCodeRunnable run() retryCount:" + KeyCodeEventUtil.retryCount);
            Application applicationA = net.easyconn.carman.common.base.x.a();
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
            j4.c0 c0Var = new j4.c0(applicationA);
            c0Var.a(new j4.c0.a((short) 4, 0, 0, 0, 1062));
            b0VarM.e(c0Var);
            if (KeyCodeEventUtil.access$004() >= 5) {
                Boolean unused = KeyCodeEventUtil.supportHidTouch = Boolean.FALSE;
            } else {
                KeyCodeEventUtil.mWaitKeyCodeHandler.postDelayed(this, 1000L);
            }
        }
    };

    @Nullable
    private static Boolean projectionConnected;
    private static int retryCount;

    @Nullable
    private static Boolean supportHidTouch;

    static /* synthetic */ int access$004() {
        int i7 = retryCount + 1;
        retryCount = i7;
        return i7;
    }

    private static void checkRequestHidSupportEvent() {
        L.d("KeyCodeEventUtil", "supportHidTouch() supportHidTouch:" + supportHidTouch + ", bleHidStatus:" + bleHidStatus + ", projectionConnected:" + projectionConnected);
        if (supportHidTouch != null || bleHidStatus == null || projectionConnected == null) {
            return;
        }
        Handler handler = mWaitKeyCodeHandler;
        handler.removeCallbacksAndMessages(null);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        boolean zX0 = net.easyconn.carman.sdk_communication.b0.x0();
        boolean zIsBlueToothA2DPConnectedOrHeadsetConnected = BluetoothUtil.isBlueToothA2DPConnectedOrHeadsetConnected();
        boolean zR0 = b0VarM.R0();
        boolean zT0 = b0VarM.T0();
        boolean zQ = net.easyconn.carman.b.n().q();
        L.d("KeyCodeEventUtil", "requestHidSupportEvent() wifiTransportType:" + zX0 + ",blueToothA2DPConnectedOrHeadsetConnected:" + zIsBlueToothA2DPConnectedOrHeadsetConnected + ",supportBleHid:" + zR0 + ", supportDownloadScreenEvt:" + zT0 + ", bleHidStatus:" + bleHidStatus + ", projectionConnected:" + projectionConnected + ", appStarted:" + zQ);
        if (zX0 && zIsBlueToothA2DPConnectedOrHeadsetConnected && zR0 && zT0 && bleHidStatus.booleanValue() && projectionConnected.booleanValue() && zQ) {
            retryCount = 1;
            handler.postDelayed(mWaitKeyCodeRunnable, 1000L);
        }
    }

    @NonNull
    private static List<String> getSupportBleHidDevices() {
        ArrayList arrayList = new ArrayList();
        String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), "KEY_SUPPORT_BLE_HID_TOUCH", null);
        if (string.length() > 0) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    arrayList.add(jSONArray.optString(i7));
                }
            } catch (JSONException e7) {
                L.e("KeyCodeEventUtil", e7);
            }
        }
        return arrayList;
    }

    public static void onApp2Background() {
        L.d("KeyCodeEventUtil", "onApp2Background()");
        mWaitKeyCodeHandler.removeCallbacksAndMessages(null);
    }

    public static void onKeyDown(int i7, KeyEvent keyEvent) {
        L.d("KeyCodeEventUtil", "onKeyDown() ->>keyCode:" + i7 + ", event:" + keyEvent);
        if (i7 == 19) {
            mWaitKeyCodeHandler.removeCallbacksAndMessages(null);
            supportHidTouch = Boolean.TRUE;
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().M();
            if (ecp_c2p_client_infoM != null) {
                setSupportBleHidDevices(ecp_c2p_client_infoM.w());
            }
        }
    }

    public static void onProjectionConnectStatusChange(boolean z6) {
        L.d("KeyCodeEventUtil", "onProjectionConnectStatusChange() connected:" + z6);
        if (!z6) {
            projectionConnected = null;
        } else {
            projectionConnected = Boolean.TRUE;
            checkRequestHidSupportEvent();
        }
    }

    public static void onPxcConnectStatusChanged(boolean z6) {
        L.d("KeyCodeEventUtil", "onPxcConnectStatusChanged() connected:" + z6);
        if (z6) {
            return;
        }
        supportHidTouch = null;
    }

    public static void onReceiveClientInfo(@NonNull ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
        List<String> supportBleHidDevices = getSupportBleHidDevices();
        L.d("KeyCodeEventUtil", "onReceiveClientInfo() supportBleHidDevices:" + supportBleHidDevices);
        if (supportBleHidDevices.contains(ecp_c2p_client_info.w())) {
            supportHidTouch = Boolean.TRUE;
        }
    }

    public static void onReceiveNotifyBleHidStatus(int i7) {
        L.d("KeyCodeEventUtil", "onReceiveNotifyBleHidStatus() status:" + i7);
        if (i7 == 2) {
            supportHidTouch = Boolean.FALSE;
        } else if (i7 == 1) {
            bleHidStatus = Boolean.TRUE;
            checkRequestHidSupportEvent();
        }
    }

    private static void setSupportBleHidDevices(String str) {
        List<String> supportBleHidDevices = getSupportBleHidDevices();
        if (supportBleHidDevices.contains(str)) {
            return;
        }
        supportBleHidDevices.add(str);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = supportBleHidDevices.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            SpUtil.put(net.easyconn.carman.common.base.x.a(), "KEY_SUPPORT_BLE_HID_TOUCH", jSONArray.toString());
        } catch (Exception e7) {
            L.e("KeyCodeEventUtil", e7);
        }
    }

    @Nullable
    public static Boolean supportHidTouch() {
        return supportHidTouch;
    }
}
