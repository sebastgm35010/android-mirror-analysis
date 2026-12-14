package net.easyconn.carman.utils;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.response.RecordValidDeviceResponse;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class DeviceUtil {
    private static final List<Long> FORMAT_GB;
    private static final long GB = 1073741824;
    private static final String KEY_VM_DEVICE_SERVER_LEVEL = "Vm2DeviceServerLevel";
    private static final String TAG = "DeviceUtil";

    @Nullable
    private static VmDeviceInfo mVmDeviceInfo;

    public interface LevelCallback {
        void onLevelChanged(int i7);
    }

    static {
        ArrayList arrayList = new ArrayList();
        FORMAT_GB = arrayList;
        arrayList.add(2147483648L);
        arrayList.add(3221225472L);
        arrayList.add(4294967296L);
        arrayList.add(6442450944L);
        arrayList.add(8589934592L);
        arrayList.add(10737418240L);
        arrayList.add(12884901888L);
        arrayList.add(17179869184L);
        arrayList.add(34359738368L);
        arrayList.add(68719476736L);
        arrayList.add(137438953472L);
        arrayList.add(274877906944L);
        arrayList.add(549755813888L);
        arrayList.add(1099511627776L);
        arrayList.add(2199023255552L);
    }

    public static void checkUpload() {
        checkUpload(1);
    }

    private static String extractHarmonyOsVersion(String str) {
        Matcher matcher = Pattern.compile("\\d+\\.\\d+\\.\\d+\\.\\d+").matcher(str);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static String getCpuInfo() throws Throwable {
        FileReader fileReader;
        BufferedReader bufferedReader;
        ?? r6 = "/proc/cpuinfo";
        try {
            try {
                try {
                    fileReader = new FileReader("/proc/cpuinfo");
                    try {
                        bufferedReader = new BufferedReader(fileReader);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    try {
                                        fileReader.close();
                                    } catch (IOException e7) {
                                        L.e(TAG, e7);
                                    }
                                    bufferedReader.close();
                                    break;
                                }
                                if (!TextUtils.isEmpty(line)) {
                                    String[] strArrSplit = line.split(":\\s+");
                                    if (strArrSplit.length >= 2 && strArrSplit[0].contains("Hardware")) {
                                        String str = strArrSplit[1];
                                        try {
                                            fileReader.close();
                                        } catch (IOException e8) {
                                            L.e(TAG, e8);
                                        }
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e9) {
                                            L.e(TAG, e9);
                                        }
                                        return str;
                                    }
                                }
                            } catch (IOException e10) {
                                e = e10;
                                L.e(TAG, e);
                                if (fileReader != null) {
                                    try {
                                        fileReader.close();
                                    } catch (IOException e11) {
                                        L.e(TAG, e11);
                                    }
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return null;
                            }
                        }
                    } catch (IOException e12) {
                        e = e12;
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                        r6 = 0;
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (IOException e13) {
                                L.e(TAG, e13);
                            }
                        }
                        if (r6 == 0) {
                            throw th;
                        }
                        try {
                            r6.close();
                            throw th;
                        } catch (IOException e14) {
                            L.e(TAG, e14);
                            throw th;
                        }
                    }
                } catch (IOException e15) {
                    L.e(TAG, e15);
                }
            } catch (IOException e16) {
                e = e16;
                bufferedReader = null;
                fileReader = null;
            } catch (Throwable th2) {
                fileReader = null;
                th = th2;
                r6 = 0;
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @NonNull
    private static String getCpuName(@NonNull Properties properties) throws Throwable {
        String cpuInfo = getCpuInfo();
        if (cpuInfo != null && cpuInfo.length() != 0) {
            return cpuInfo;
        }
        if (isHarmonyOs()) {
            String withProperties = getWithProperties(properties, "[ro.hardware]");
            return !hasNumber(withProperties) ? getWithProperties(properties, "[ro.soc.model]") : withProperties;
        }
        String withProperties2 = getWithProperties(properties, "[ro.soc.model]");
        return withProperties2.length() == 0 ? getWithProperties(properties, "[ro.hardware]") : withProperties2;
    }

    @Nullable
    public static VmDeviceInfo getDeviceInfo() {
        Properties properties;
        if (mVmDeviceInfo == null && (properties = getprop()) != null) {
            mVmDeviceInfo = new VmDeviceInfo(getDeviceName(properties), Build.BRAND, Build.MODEL, getCpuName(properties), getVersionName(), getVersionCode(properties), getTotalMemory());
        }
        return mVmDeviceInfo;
    }

    @NonNull
    private static String getDeviceName(@NonNull Properties properties) {
        String marketName = getMarketName(properties);
        return (marketName == null || marketName.length() <= 0) ? Build.MODEL : marketName;
    }

    private static int getFormatGB(long j7) {
        long jLongValue;
        for (Long l6 : FORMAT_GB) {
            if (j7 <= l6.longValue()) {
                jLongValue = l6.longValue() / 1073741824;
                return (int) jLongValue;
            }
        }
        jLongValue = j7 / 1073741824;
        return (int) jLongValue;
    }

    @Nullable
    public static String getMarketName(@NonNull Properties properties) {
        String patternValue;
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            Object objNextElement = enumerationPropertyNames.nextElement();
            if (objNextElement instanceof String) {
                String str = (String) objNextElement;
                if (str.contains("market") && str.contains("name")) {
                    Object obj = properties.get(objNextElement);
                    if (obj instanceof String) {
                        String str2 = (String) obj;
                        if (str2.length() > 0 && (patternValue = getPatternValue(str2)) != null && patternValue.length() > 0) {
                            return patternValue;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    public static String getPatternValue(String str) {
        Matcher matcher = Pattern.compile("\\[(.*?)\\]").matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static long getTotalMemory() {
        long j7 = 0;
        try {
            FileReader fileReader = new FileReader("/proc/meminfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader, 1024);
            String str = bufferedReader.readLine().split("\\s+")[1];
            j7 = str != null ? Long.parseLong(str) * 1024 : 0L;
            bufferedReader.close();
            fileReader.close();
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
        L.d(TAG, "getTotalMemory: " + j7);
        return j7;
    }

    private static String getVersionCode(@NonNull Properties properties) {
        String str = Build.VERSION.RELEASE;
        if (isHarmonyOs()) {
            String withProperties = getWithProperties(properties, "[ro.huawei.build.display.id]");
            L.d(TAG, "getVersionCode: isHarmonyOs [ro.huawei.build.display.id]: " + withProperties);
            if (TextUtils.isEmpty(withProperties)) {
                withProperties = getWithProperties(properties, "[ro.build.display.id]");
                L.d(TAG, "getVersionCode: isHarmonyOs [ro.build.display.id]: " + withProperties);
            }
            if (!TextUtils.isEmpty(withProperties)) {
                withProperties = extractHarmonyOsVersion(withProperties);
                L.d(TAG, "getVersionCode: isHarmonyOs extractHarmonyOsVersion: " + withProperties);
            }
            if (!TextUtils.isEmpty(withProperties)) {
                str = withProperties;
            }
        }
        L.d(TAG, "getVersionCode: " + str);
        return str;
    }

    public static String getVersionName() {
        return isHarmonyOs() ? "Harmony" : AnalyticsConstants.SDK_TYPE;
    }

    public static int getVmDeviceLevel() {
        if (f2.b.e().m()) {
            return 1;
        }
        int i7 = SpUtil.getInt(net.easyconn.carman.common.base.x.a(), KEY_VM_DEVICE_SERVER_LEVEL, 1);
        L.d(TAG, "getVmDeviceLevel: KEY_VM_DEVICE_SERVER_LEVEL = " + i7);
        return i7;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    @NonNull
    public static String getWithProperties(@NonNull Properties properties, String str) {
        String patternValue;
        Object obj = properties.get(str);
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.length() > 0) {
                patternValue = getPatternValue(str2);
                if (patternValue != null && patternValue.length() > 0) {
                    return patternValue;
                }
            } else {
                patternValue = "";
            }
        } else {
            patternValue = "";
        }
        return patternValue == null ? "" : patternValue;
    }

    @Nullable
    public static Properties getprop() {
        InputStreamReader inputStreamReader;
        try {
            inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec("getprop").getInputStream());
            try {
                Properties properties = new Properties();
                properties.load(inputStreamReader);
                try {
                    inputStreamReader.close();
                } catch (IOException e7) {
                    L.e(TAG, e7);
                }
                return properties;
            } catch (Throwable th) {
                th = th;
                try {
                    L.e(TAG, th);
                    return null;
                } finally {
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (IOException e8) {
                            L.e(TAG, e8);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamReader = null;
        }
    }

    public static boolean hasNumber(@NonNull String str) {
        if (str.isEmpty()) {
            return false;
        }
        return Pattern.compile("[0-9]").matcher(str).find();
    }

    private static boolean isHarmonyOs() {
        try {
            Class.forName("ohos.utils.system.SystemCapability");
            return true;
        } catch (ClassNotFoundException e7) {
            L.e(TAG, e7);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$checkUpload$0(LevelCallback levelCallback, int i7) {
        setVmDeviceServerLevel(i7);
        levelCallback.onLevelChanged(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setVmDeviceServerLevel(int i7) {
        SpUtil.put(net.easyconn.carman.common.base.x.a(), KEY_VM_DEVICE_SERVER_LEVEL, Integer.valueOf(i7));
        L.d(TAG, "setVmDeviceServerLevel: KEY_VM_DEVICE_SERVER_LEVEL = " + i7);
    }

    private static void upload(@NonNull VmDeviceInfo vmDeviceInfo, int i7, @NonNull final LevelCallback levelCallback) {
        L.d(TAG, "upload: ");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(bc.J, vmDeviceInfo.name);
            jSONObject.put(bc.F, vmDeviceInfo.brand);
            jSONObject.put("device_model", vmDeviceInfo.model);
            jSONObject.put("device_chip", vmDeviceInfo.chip);
            jSONObject.put("device_os", vmDeviceInfo.os);
            jSONObject.put("device_os_version", vmDeviceInfo.osVersion);
            jSONObject.put("device_memory", getFormatGB(vmDeviceInfo.memory) + "GB");
            jSONObject.put("category", i7 == 2 ? "abroad" : EasyDriveProp.HOME);
            L.d(TAG, "upload: deviceInfo=" + jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action_name", "record_valid_device");
            jSONObject2.put("data", jSONObject);
            RecordValidDeviceV2 recordValidDeviceV2 = new RecordValidDeviceV2();
            recordValidDeviceV2.setBody(jSONObject2);
            recordValidDeviceV2.setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<RecordValidDeviceResponse>() { // from class: net.easyconn.carman.utils.DeviceUtil.1
                @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
                public void onFailure(Throwable th, String str) {
                    L.d(DeviceUtil.TAG, "upload: onFailure");
                    levelCallback.onLevelChanged(DeviceUtil.getVmDeviceLevel());
                }

                @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
                public void onSuccess(RecordValidDeviceResponse recordValidDeviceResponse, String str) {
                    L.d(DeviceUtil.TAG, "upload: onSuccess response=" + recordValidDeviceResponse);
                    if (recordValidDeviceResponse != null) {
                        levelCallback.onLevelChanged(recordValidDeviceResponse.getDevice_level());
                    }
                }
            });
            recordValidDeviceV2.post();
        } catch (JSONException e7) {
            L.e(TAG, e7);
        }
    }

    public static void checkUpload(int i7) {
        L.d(TAG, "checkUpload() category:" + i7);
        VmDeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo != null) {
            upload(deviceInfo, i7, new LevelCallback() { // from class: net.easyconn.carman.utils.t
                @Override // net.easyconn.carman.utils.DeviceUtil.LevelCallback
                public final void onLevelChanged(int i8) {
                    DeviceUtil.setVmDeviceServerLevel(i8);
                }
            });
        }
    }

    public static void checkUpload(@NonNull LevelCallback levelCallback) {
        checkUpload(1, levelCallback);
    }

    public static void checkUpload(int i7, @NonNull final LevelCallback levelCallback) {
        L.d(TAG, "checkUpload() category:" + i7 + ", callback:" + levelCallback);
        VmDeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo != null) {
            upload(deviceInfo, i7, new LevelCallback() { // from class: net.easyconn.carman.utils.s
                @Override // net.easyconn.carman.utils.DeviceUtil.LevelCallback
                public final void onLevelChanged(int i8) {
                    DeviceUtil.lambda$checkUpload$0(levelCallback, i8);
                }
            });
        } else {
            L.e(TAG, "checkUpload: deviceInfo is null");
        }
    }
}
