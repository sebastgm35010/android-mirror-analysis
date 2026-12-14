package net.easyconn.carman.utils;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class SpUtil {
    public static final String BLE_CHANEL_FILE = "net.easyconn.carman.ble.chanel";
    public static final String CHANEL_FILE = "net.easyconn.carman.chanel";
    public static String CurrentApp = null;
    public static final String TAG = "SpUtil";
    private static final Pattern playing_key_pattern;

    private static class SharedPreferencesCompat {

        @Nullable
        private static final Method sApplyMethod = findApplyMethod();

        private SharedPreferencesCompat() {
        }

        public static void apply(@NonNull SharedPreferences.Editor editor) {
            try {
                Method method = sApplyMethod;
                if (method != null) {
                    method.invoke(editor, new Object[0]);
                    return;
                }
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
            editor.commit();
        }

        private static Method findApplyMethod() {
            try {
                return SharedPreferences.Editor.class.getMethod("apply", new Class[0]);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    static {
        Pattern.compile("\\d+-\\d+");
        playing_key_pattern = Pattern.compile("\\d+");
        Pattern.compile("\\d+===\\d+===\\d+");
    }

    private static byte[] StringToBytes(String str) {
        int i7;
        int i8;
        String strTrim = str.toUpperCase().trim();
        if (strTrim.length() % 2 != 0) {
            return null;
        }
        byte[] bArr = new byte[strTrim.length() / 2];
        for (int i9 = 0; i9 < strTrim.length(); i9 += 2) {
            char cCharAt = strTrim.charAt(i9);
            if (cCharAt < '0' || cCharAt > '9') {
                if (cCharAt >= 'A' && cCharAt <= 'F') {
                    i7 = cCharAt - '7';
                }
                return null;
            }
            i7 = cCharAt - '0';
            int i10 = i7 * 16;
            int i11 = i9 + 1;
            char cCharAt2 = strTrim.charAt(i11);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i8 = cCharAt2 - '0';
            } else {
                if (cCharAt2 < 'A' || cCharAt2 > 'F') {
                    return null;
                }
                i8 = cCharAt2 - '7';
            }
            bArr[i11 / 2] = (byte) (i10 + i8);
        }
        return bArr;
    }

    @Nullable
    private static String bytesToHexString(@Nullable byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b7 : bArr) {
            String hexString = Integer.toHexString(b7 & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toUpperCase());
        }
        return stringBuffer.toString();
    }

    public static void clear(@NonNull Context context) {
        SharedPreferences.Editor sharedPreferencesEditor = getSharedPreferencesEditor(context);
        if (sharedPreferencesEditor != null) {
            sharedPreferencesEditor.clear().commit();
        }
    }

    public static boolean contains(Context context, String str) {
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        if (sharedPreferences != null) {
            return sharedPreferences.contains(str);
        }
        return false;
    }

    public static boolean getBoolean(Context context, String str, boolean z6) {
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        return sharedPreferences != null ? sharedPreferences.getBoolean(str, z6) : z6;
    }

    @NonNull
    public static String getBuildFlavor(@NonNull Context context) {
        String string = context.getSharedPreferences(CHANEL_FILE, 0).getString("BuildFlavor", "");
        return string == null ? "" : string;
    }

    public static String getCarHuid(@NonNull Context context) {
        return getString(context, "sp_car_huid", "");
    }

    @NonNull
    public static String getChannel(@Nullable Context context) {
        return context != null ? context.getSharedPreferences(CHANEL_FILE, 0).getString("chanel", "") : "";
    }

    @NonNull
    public static String getCityCode(@Nullable Context context) {
        return context != null ? getString(context, "cityCode", "010") : "010";
    }

    @NonNull
    public static String getControl(@NonNull Context context, String str) {
        return context.getSharedPreferences("carcontrol_file", 0).getString(str, "");
    }

    public static EcFps getEcFps() {
        return EcFps.convert(getInt(net.easyconn.carman.common.base.x.a(), "EcFps", EcFps.MIDDLE.type()));
    }

    @NonNull
    public static EncodeQuality getEncodeQuality() {
        return EncodeQuality.convert(getInt(net.easyconn.carman.common.base.x.a(), "EncodeQuality", EncodeQuality.HIGH.type()));
    }

    public static float getFloat(Context context, String str, float f7) {
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        return sharedPreferences != null ? sharedPreferences.getFloat(str, f7) : f7;
    }

    public static int getInt(Context context, String str, int i7) {
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        return sharedPreferences != null ? sharedPreferences.getInt(str, i7) : i7;
    }

    public static long getLong(Context context, String str, long j7) {
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        return sharedPreferences != null ? sharedPreferences.getLong(str, j7) : j7;
    }

    public static int getMaxFPSOnPhone(Context context, int i7) {
        return getInt(context, "sp_key_fps_on_phone", i7);
    }

    public static String getPSNActivateDeviceId() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m().M();
        String string = getString(applicationA, BLE_CHANEL_FILE, "");
        String string2 = getString(applicationA, ClientVerify.SP_KEY_BLE_HUID, "");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && isActiveByBle()) {
            return string + FileUtils.FILE_EXTENSION_SEPARATOR + string2;
        }
        if (ecp_c2p_client_infoM == null) {
            return getChannel(applicationA) + FileUtils.FILE_EXTENSION_SEPARATOR + getString(applicationA, ClientVerify.SP_KEY_HUID, null);
        }
        setChannel(applicationA, ecp_c2p_client_infoM.t());
        return ecp_c2p_client_infoM.t() + FileUtils.FILE_EXTENSION_SEPARATOR + ecp_c2p_client_infoM.w();
    }

    @NonNull
    public static String getRSAPrivateKey(Context context) {
        return getString(context, "KEY_RSA_PRIVATE_KEY", "");
    }

    @NonNull
    public static String getRSAPublicKey(Context context) {
        return getString(context, "KEY_RSA_PUBLIC_KEY", "");
    }

    @Nullable
    private static SharedPreferences getSharedPreferences(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("share_data", 0);
    }

    @Nullable
    private static SharedPreferences.Editor getSharedPreferencesEditor(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("share_data", 0).edit();
    }

    @NonNull
    public static boolean getSpeechEngineHighLevel(@NonNull Context context) {
        return context.getSharedPreferences(CHANEL_FILE, 0).getBoolean("speech_engine_high_level", false);
    }

    @NonNull
    public static String getString(Context context, String str, String str2) {
        String string;
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        return (sharedPreferences == null || (string = sharedPreferences.getString(str, str2)) == null) ? "" : string;
    }

    public static synchronized LinkedHashMap<String, String> getStringMap(Context context, String str) {
        String string = getString(context, str, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(string);
            JSONArray jSONArrayNames = jSONObject.names();
            for (int i7 = 0; i7 < jSONArrayNames.length(); i7++) {
                String string2 = jSONArrayNames.getString(i7);
                linkedHashMap.put(string2, jSONObject.optString(string2));
            }
            return linkedHashMap;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    public static int getSupportConnect(int i7) {
        return getInt(net.easyconn.carman.common.base.x.a(), getSupportConnectKey(), i7);
    }

    @NonNull
    private static String getSupportConnectKey() {
        return BuildConfigBridge.getImpl().isFord() ? "KEY_RECORD_SUPPORT_CONNECT_FORD" : "KEY_RECORD_SUPPORT_CONNECT";
    }

    public static int getSupportFunction(int i7) {
        return getInt(net.easyconn.carman.common.base.x.a(), getSupportFunctionKey(), i7);
    }

    @NonNull
    private static String getSupportFunctionKey() {
        return BuildConfigBridge.getImpl().isFord() ? "support_function_ford" : "support_function";
    }

    public static boolean isActiveByBle() {
        return "ble".equals(getString(net.easyconn.carman.common.base.x.a(), "key_active_type", "pxc"));
    }

    public static boolean isDefaultLaunchVirtualMachine(@NonNull Context context) {
        return getBoolean(context, SPConstant.KEY_USING_VIRTUAL_MACHINE, false);
    }

    public static boolean isHardCoded(Context context) {
        return CodecTypeUtil.isHardCoded(context);
    }

    public static boolean isOnLogin(@Nullable Context context) {
        return (context == null || TextUtils.isEmpty(getString(context, "X-TOKEN", ""))) ? false : true;
    }

    public static boolean isProjectQualityHigh() {
        return getBoolean(net.easyconn.carman.common.base.x.a(), "ProjectQuality", true);
    }

    public static void put(@NonNull Context context, @NonNull String str, Object obj) {
        if (playing_key_pattern.matcher(str).matches()) {
            throw new AssertionError("key must not integer value!");
        }
        SharedPreferences.Editor sharedPreferencesEditor = getSharedPreferencesEditor(context);
        if (sharedPreferencesEditor != null) {
            if (obj instanceof String) {
                sharedPreferencesEditor.putString(str, (String) obj);
            } else if (obj instanceof Integer) {
                sharedPreferencesEditor.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                sharedPreferencesEditor.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                sharedPreferencesEditor.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                sharedPreferencesEditor.putLong(str, ((Long) obj).longValue());
            } else if (obj == null) {
                sharedPreferencesEditor.putString(str, "");
            } else {
                sharedPreferencesEditor.putString(str, obj.toString());
            }
            sharedPreferencesEditor.commit();
        }
    }

    public static void putActiveType(Context context, String str) {
        put(context, "key_active_type", str);
    }

    public static void putRSAPrivateKey(@NonNull Context context, String str) {
        put(context, "KEY_RSA_PRIVATE_KEY", str);
    }

    public static void putRSAPublicKey(@NonNull Context context, String str) {
        put(context, "KEY_RSA_PUBLIC_KEY", str);
    }

    public static void putSupportConnect(int i7) {
        put(net.easyconn.carman.common.base.x.a(), getSupportConnectKey(), Integer.valueOf(i7));
    }

    public static void putSupportFunction(int i7) {
        put(net.easyconn.carman.common.base.x.a(), getSupportFunctionKey(), Integer.valueOf(i7));
    }

    public static void putWithIntegerKey(@NonNull Context context, String str, String str2) {
        SharedPreferences.Editor sharedPreferencesEditor = getSharedPreferencesEditor(context);
        if (sharedPreferencesEditor != null) {
            sharedPreferencesEditor.putString(str, str2);
            sharedPreferencesEditor.commit();
        }
    }

    public static Object readObject(Context context, String str) {
        try {
            SharedPreferences sharedPreferences = getSharedPreferences(context);
            if (sharedPreferences.contains(str)) {
                String string = sharedPreferences.getString(str, "");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                return new ObjectInputStream(new ByteArrayInputStream(StringToBytes(string))).readObject();
            }
        } catch (StreamCorruptedException e7) {
            L.e(TAG, e7);
        } catch (IOException e8) {
            L.e(TAG, e8);
        } catch (Exception e9) {
            L.e(TAG, e9);
        }
        return null;
    }

    public static void remove(@NonNull Context context, String str) {
        SharedPreferences.Editor sharedPreferencesEditor = getSharedPreferencesEditor(context);
        if (sharedPreferencesEditor != null) {
            sharedPreferencesEditor.remove(str).commit();
        }
    }

    public static void removeSupportConnect() {
        remove(net.easyconn.carman.common.base.x.a(), getSupportConnectKey());
    }

    public static void removeSupportFunction() {
        remove(net.easyconn.carman.common.base.x.a(), getSupportFunctionKey());
    }

    public static void saveObject(@NonNull Context context, String str, Object obj) {
        try {
            SharedPreferences.Editor sharedPreferencesEditor = getSharedPreferencesEditor(context);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new ObjectOutputStream(byteArrayOutputStream).writeObject(obj);
            sharedPreferencesEditor.putString(str, bytesToHexString(byteArrayOutputStream.toByteArray()));
            sharedPreferencesEditor.commit();
        } catch (IOException e7) {
            L.e(TAG, e7);
        }
    }

    public static synchronized void saveStringMap(@NonNull Context context, @NonNull String str, @Nullable LinkedHashMap<String, String> linkedHashMap) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (linkedHashMap != null) {
                for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                    try {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    } catch (JSONException e7) {
                        L.e(TAG, e7);
                    }
                }
                put(context, str, jSONObject.toString());
            } else {
                put(context, str, "");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void setBuildFlavor(@NonNull Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(CHANEL_FILE, 0).edit();
        editorEdit.putString("BuildFlavor", str);
        editorEdit.apply();
    }

    public static void setCarHuid(@NonNull Context context, String str) {
        put(context, "sp_car_huid", str);
    }

    public static void setChannel(@Nullable Context context, String str) {
        if (context != null) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(CHANEL_FILE, 0).edit();
            editorEdit.putString("chanel", str);
            editorEdit.apply();
        }
    }

    public static void setControl(@NonNull Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("carcontrol_file", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static void setDefaultLaunchVirtualMachine(@NonNull Context context, boolean z6) {
        put(context, SPConstant.KEY_USING_VIRTUAL_MACHINE, Boolean.valueOf(z6));
    }

    public static void setEcFps(@NonNull EcFps ecFps) {
        put(net.easyconn.carman.common.base.x.a(), "EcFps", Integer.valueOf(ecFps.type()));
    }

    public static void setEncodeQuality(@NonNull EncodeQuality encodeQuality) {
        put(net.easyconn.carman.common.base.x.a(), "EncodeQuality", Integer.valueOf(encodeQuality.type()));
    }

    public static void setHardCoded(Context context, boolean z6) {
        CodecTypeUtil.setHardCoded(context, z6);
    }

    public static void setMaxFPSOnPhone(Context context, int i7) {
        put(context, "sp_key_fps_on_phone", Integer.valueOf(i7));
    }

    public static void setProjectQualityType(Context context, boolean z6) {
        put(context, "ProjectQuality", Boolean.valueOf(z6));
    }

    public static void setSpeechEngineHighLevel(@NonNull Context context, boolean z6) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(CHANEL_FILE, 0).edit();
        editorEdit.putBoolean("speech_engine_high_level", z6);
        editorEdit.apply();
    }

    public static void setSplashUserAgree(Context context, boolean z6) {
        put(context, "key_splash_user_agree", Boolean.valueOf(z6));
    }

    public static void setSupportGame(Context context, boolean z6) {
        put(context, SPConstant.SP_SHOW_GAME, Boolean.valueOf(z6));
    }

    public static boolean showSplashUserAgree(Context context) {
        return getBoolean(context, "key_splash_user_agree", true);
    }

    public static boolean supportGame(Context context) {
        return supportGame(context, false);
    }

    public static boolean supportGame(Context context, boolean z6) {
        return getBoolean(context, SPConstant.SP_SHOW_GAME, z6);
    }
}
