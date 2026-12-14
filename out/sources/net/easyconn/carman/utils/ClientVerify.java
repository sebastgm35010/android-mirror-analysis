package net.easyconn.carman.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.view.BaseCoverLayout;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class ClientVerify {
    public static final String SP_KEY_BLE_HUID = "SP_KEY_BLE_HUID";
    public static final String SP_KEY_HUID = "SP_KEY_HUID";
    public static final String SP_KEY_WIFI_CONNECTED_INFOS = "WIFI_CONNECTED_INFOS";
    public static final String SP_KEY_WIFI_DIRECT_MAC = "wifi_direct_mac_address";
    public static String mConnectedAddress;
    private static final List<String> mRefuseConnectHUIDs = new ArrayList();

    @NonNull
    private static final List<String> mRefuseWlans = new ArrayList();
    private static String mUUID;
    private static String mUUName;

    public static void addRefuseList(String str) {
        L.d("ClientVerify", "addRefuseList: " + str);
        List<String> list = mRefuseConnectHUIDs;
        synchronized (list) {
            try {
                if (!list.contains(str)) {
                    list.add(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void agree(@NonNull Context context, String str, String str2) {
        ArrayList arrayList;
        L.ps("ClientVerify", "agree() huname:" + str + ", huid:" + str2);
        try {
            String string = SpUtil.getString(context, SP_KEY_WIFI_CONNECTED_INFOS, "");
            if (string.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                JSONArray jSONArray = new JSONArray(string);
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    arrayList.add(jSONArray.getJSONObject(i7));
                }
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (str2.equalsIgnoreCase(((JSONObject) it.next()).optString(BaseCoverLayout.ADD_COVER_FROM_HUID))) {
                        return;
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(BaseCoverLayout.ADD_COVER_FROM_HUID, str2);
            jSONObject.put("HUName", str);
            arrayList.add(jSONObject);
            SpUtil.put(context, SP_KEY_WIFI_CONNECTED_INFOS, arrayList.toString());
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
    }

    public static int checkHUID(Context context, @Nullable String str, String str2, String str3) {
        if (BuildConfigBridge.getImpl().isLHU()) {
            return 1;
        }
        int i7 = -1;
        if (isRefuse(str)) {
            L.d("ClientVerify", "refuse " + str);
            return -1;
        }
        if (str3 != null && str3.length() > 0 && str3.equals(mUUName)) {
            L.v("ClientVerify", "checkHUID agree mUUName:" + mUUName);
            agree(context, str2, str);
            return 1;
        }
        if (str != null && !str.isEmpty()) {
            String string = SpUtil.getString(context, SP_KEY_WIFI_CONNECTED_INFOS, "");
            i7 = 0;
            if (!string.isEmpty()) {
                try {
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i8);
                        L.d("ClientVerify", "connectedInfo " + str + "   info=" + jSONObject.toString());
                        if (str.equalsIgnoreCase(jSONObject.optString(BaseCoverLayout.ADD_COVER_FROM_HUID))) {
                            return 1;
                        }
                    }
                } catch (Throwable th) {
                    L.e("ClientVerify", th);
                }
                L.d("ClientVerify", "connectedInfo not find!");
            }
            String str4 = mUUID;
            if (str4 != null && str4.length() > 0 && mUUID.equalsIgnoreCase(str2)) {
                L.v("ClientVerify", "checkHUID agree mUUID:" + mUUID);
                mUUID = null;
                agree(context, str2, str);
                return 1;
            }
        }
        return i7;
    }

    public static void clearCache() {
        mUUName = null;
        mUUID = null;
    }

    public static void clearRefuseList() {
        L.d("ClientVerify", "clear Refuse List");
        List<String> list = mRefuseConnectHUIDs;
        synchronized (list) {
            list.clear();
        }
        List<String> list2 = mRefuseWlans;
        synchronized (list2) {
            list2.clear();
        }
    }

    public static boolean isInRefuseList(String str) {
        Iterator<String> it = mRefuseConnectHUIDs.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase(MD5Utils.Md5(it.next()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isInRefuseWlanList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("mRefuseWlans is: ");
        List<String> list = mRefuseWlans;
        sb.append(list);
        sb.append(", check: ");
        sb.append(str);
        L.d("ClientVerify", sb.toString());
        return list.contains(str);
    }

    public static boolean isRefuse(String str) {
        return mRefuseConnectHUIDs.contains(str);
    }

    public static void refuse(@NonNull Context context, String str, String str2) {
        L.ps("ClientVerify", "refuse() huname:" + str + ", huid:" + str2);
        addRefuseList(str2);
        if (TextUtils.isEmpty(mConnectedAddress)) {
            return;
        }
        List<String> list = mRefuseWlans;
        synchronized (list) {
            try {
                if (!list.contains(mConnectedAddress)) {
                    list.add(mConnectedAddress);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean refuseListIsEmpty() {
        return mRefuseConnectHUIDs.isEmpty() && mRefuseWlans.isEmpty();
    }

    public static void removeAllHUIDsFromSP(@NonNull Context context) {
        SpUtil.remove(context, SP_KEY_WIFI_CONNECTED_INFOS);
        SpUtil.remove(context, SP_KEY_WIFI_DIRECT_MAC);
    }

    public static void removeRefuseList(String str) {
        L.d("ClientVerify", "removeRefuseList: " + str);
        List<String> list = mRefuseConnectHUIDs;
        synchronized (list) {
            list.remove(str);
        }
    }

    public static void saveHUID(@NonNull Context context, String str) {
        SpUtil.put(context, SP_KEY_HUID, str);
    }

    public static void savePXCVersion(@NonNull Context context, String str) {
        SpUtil.put(context, "PXC_VERSION", str);
    }

    public static void saveWifiDirectAddress(Context context) {
        int iV = net.easyconn.carman.sdk_communication.b0.V();
        if (iV == 2 || iV == 6) {
            if (TextUtils.isEmpty(mConnectedAddress)) {
                L.w("ClientVerify", "connected wifi direct mac address is null");
                return;
            }
            L.d("ClientVerify", "save connected wifi direct mac address:" + mConnectedAddress);
            SpUtil.put(context, SP_KEY_WIFI_DIRECT_MAC, mConnectedAddress);
        }
    }

    public static void setCarHUName(String str) {
        mUUName = str;
    }

    public static void setCarUUID(String str) {
        mUUID = str;
    }
}
