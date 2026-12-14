package net.easyconn.carman.utils;

import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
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
import net.easyconn.carman.common.httpapi.api.RecordValidDevice;
import net.easyconn.carman.common.httpapi.response.RecordValidDeviceResponse;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class DeviceInfoUtil {
    public static final int CATEGORY_ABROAD = 2;
    public static final int CATEGORY_HOME = 1;
    private static final List<Long> FORMAT_GB;
    public static final int LEVEL_AVAILABLE = 1;
    public static final int LEVEL_AVAILABLE_HIGH = 30;
    public static final int LEVEL_AVAILABLE_MIDDLE = 20;
    public static final int LEVEL_NOT_AVAILABLE = -1;
    public static final int LEVEL_UNKNOWN = 0;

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

    public static String extractHarmonyOsVersion(String str) {
        Matcher matcher = Pattern.compile("\\d+\\.\\d+\\.\\d+\\.\\d+").matcher(str);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x007d: MOVE (r6 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:126), block:B:59:0x007d */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.BufferedReader] */
    public static String getCpuInfo() throws Throwable {
        ?? r6;
        IOException e7;
        BufferedReader bufferedReader;
        FileReader fileReader;
        FileReader fileReader2;
        FileReader fileReader3;
        Object obj;
        FileReader fileReader4 = null;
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
                                    break;
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            } else if (!TextUtils.isEmpty(line)) {
                                String[] strArrSplit = line.split(":\\s+");
                                if (strArrSplit.length >= 2 && strArrSplit[0].contains("Hardware")) {
                                    String str = strArrSplit[1];
                                    try {
                                        fileReader.close();
                                    } catch (IOException e9) {
                                        e9.printStackTrace();
                                    }
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e10) {
                                        e10.printStackTrace();
                                    }
                                    return str;
                                }
                            }
                        } catch (IOException e11) {
                            e7 = e11;
                            e7.printStackTrace();
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            if (bufferedReader != null) {
                                break;
                            }
                            return null;
                        }
                    }
                } catch (IOException e13) {
                    e7 = e13;
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                    fileReader3 = fileReader;
                    obj = null;
                    fileReader4 = fileReader3;
                    r6 = obj;
                    if (fileReader4 != null) {
                        try {
                            fileReader4.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    if (r6 != 0) {
                        throw th;
                    }
                    try {
                        r6.close();
                        throw th;
                    } catch (IOException e15) {
                        e15.printStackTrace();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                fileReader3 = fileReader2;
                obj = "/proc/cpuinfo";
                th = th2;
            }
        } catch (IOException e16) {
            e7 = e16;
            bufferedReader = null;
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
            r6 = 0;
            if (fileReader4 != null) {
                fileReader4.close();
            }
            if (r6 != 0) {
                throw th;
            }
            r6.close();
            throw th;
        }
        try {
            bufferedReader.close();
        } catch (IOException e17) {
            e17.printStackTrace();
        }
        return null;
    }

    @NonNull
    public static String getCpuName(@NonNull Properties properties) throws Throwable {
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

    @Nullable
    public static String getDeviceName() {
        VmDeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo != null) {
            return deviceInfo.name;
        }
        return null;
    }

    public static String getDeviceOs() {
        VmDeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo != null) {
            return deviceInfo.os;
        }
        return null;
    }

    public static String getDeviceVersion() {
        VmDeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo != null) {
            return deviceInfo.osVersion;
        }
        return null;
    }

    public static long getExternalStorageSize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    public static int getFormatGB(long j7) {
        long jLongValue;
        for (Long l6 : FORMAT_GB) {
            if (j7 <= l6.longValue()) {
                jLongValue = l6.longValue() / TwinSpaceCacheUtils.STORAGE_UNIT_G;
                return (int) jLongValue;
            }
        }
        jLongValue = j7 / TwinSpaceCacheUtils.STORAGE_UNIT_G;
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
            e7.printStackTrace();
        }
        L.d("DeviceInfoUtil", "getTotalMemory: " + j7);
        return j7;
    }

    private static String getVersionCode(@NonNull Properties properties) {
        String str = Build.VERSION.RELEASE;
        if (isHarmonyOs()) {
            String withProperties = getWithProperties(properties, "[ro.huawei.build.display.id]");
            L.d("DeviceInfoUtil", "getVersionCode: isHarmonyOs [ro.huawei.build.display.id]: " + withProperties);
            if (TextUtils.isEmpty(withProperties)) {
                withProperties = getWithProperties(properties, "[ro.build.display.id]");
                L.d("DeviceInfoUtil", "getVersionCode: isHarmonyOs [ro.build.display.id]: " + withProperties);
            }
            if (!TextUtils.isEmpty(withProperties)) {
                withProperties = extractHarmonyOsVersion(withProperties);
                L.d("DeviceInfoUtil", "getVersionCode: isHarmonyOs extractHarmonyOsVersion: " + withProperties);
            }
            if (!TextUtils.isEmpty(withProperties)) {
                str = withProperties;
            }
        }
        L.d("DeviceInfoUtil", "getVersionCode: " + str);
        return str;
    }

    public static String getVersionName() {
        return isHarmonyOs() ? "Harmony" : AnalyticsConstants.SDK_TYPE;
    }

    public static int getVmDeviceLevel() {
        if (f2.b.e().m()) {
            return 1;
        }
        int i7 = SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "VmDeviceLocalLevel", 0);
        L.d("DeviceInfoUtil", "getVmDeviceLevel: KEY_VM_DEVICE_LOCAL_LEVEL=" + i7);
        if (i7 == 0) {
            i7 = SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "VmDeviceServerLevel", 0);
            L.d("DeviceInfoUtil", "getVmDeviceLevel: KEY_VM_DEVICE_SERVER_LEVEL=" + i7);
        }
        L.d("DeviceInfoUtil", "getVmDeviceLevel: final level=" + i7);
        return i7;
    }

    public static int getVmDeviceServerLevel() {
        return SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "VmDeviceServerLevel", 0);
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
        BufferedReader bufferedReader;
        String[] strArr = {"ro.product.model", "ro.board.platform", "ro.hardware", "ro.soc.model", "ro.build.version.release", "ro.huawei.build.display", "ro.huawei.build.display.id", "ro.build.display.id", "ro.vivo.os.build.display.id", "ro.build.version.emui", "ro.build.version.opporom", "ro.build.version.oplusrom", "ro.vendor.oplus.market.name", "ro.product.vendor.name", "ro.config.marketing_name", "ro.vivo.market.name", "ro.product.vendor.marketname"};
        Properties properties = new Properties();
        for (int i7 = 0; i7 < 17; i7++) {
            String str = strArr[i7];
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"getprop", str}).getInputStream()));
                try {
                    String line = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(line)) {
                        properties.setProperty("[" + str + "]", "[" + line + "]");
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        L.e("DeviceInfoUtil", th);
                        if (bufferedReader != null) {
                        }
                    } catch (Throwable th2) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
            try {
                bufferedReader.close();
            } catch (IOException unused2) {
            }
        }
        return properties;
    }

    public static boolean hasNumber(@NonNull String str) {
        if (str.length() > 0) {
            return Pattern.compile("[0-9]").matcher(str).find();
        }
        return false;
    }

    public static boolean isHarmonyOs() {
        try {
            Class.forName("ohos.utils.system.SystemCapability");
            return true;
        } catch (ClassNotFoundException unused) {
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
        SpUtil.put(net.easyconn.carman.common.base.x.a(), "VmDeviceServerLevel", Integer.valueOf(i7));
        L.d("DeviceInfoUtil", "setVmDeviceServerLevel: KEY_VM_DEVICE_SERVER_LEVEL=" + i7);
    }

    private static void upload(@NonNull VmDeviceInfo vmDeviceInfo, int i7, @NonNull final LevelCallback levelCallback) {
        L.d("DeviceInfoUtil", "upload: ");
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
            L.d("DeviceInfoUtil", "upload: deviceInfo=" + jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action_name", "record_valid_device");
            jSONObject2.put("data", jSONObject);
            RecordValidDevice recordValidDevice = new RecordValidDevice();
            recordValidDevice.setBody(jSONObject2);
            recordValidDevice.setOnJsonHttpResponseListener(new HttpApiBase.JsonHttpResponseListener<RecordValidDeviceResponse>() { // from class: net.easyconn.carman.utils.DeviceInfoUtil.1
                @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
                public void onFailure(Throwable th, String str) {
                    L.d("DeviceInfoUtil", "upload: onFailure");
                }

                @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
                public void onSuccess(RecordValidDeviceResponse recordValidDeviceResponse, String str) {
                    L.d("DeviceInfoUtil", "upload: onSuccess response=" + recordValidDeviceResponse);
                    if (recordValidDeviceResponse != null) {
                        levelCallback.onLevelChanged(recordValidDeviceResponse.getDevice_level());
                    }
                }
            });
            recordValidDevice.post();
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
    }

    public static void checkUpload(int i7) {
        L.d("DeviceInfoUtil", "checkUpload() category:" + i7);
        VmDeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo != null) {
            upload(deviceInfo, i7, new LevelCallback() { // from class: net.easyconn.carman.utils.p
                @Override // net.easyconn.carman.utils.DeviceInfoUtil.LevelCallback
                public final void onLevelChanged(int i8) {
                    DeviceInfoUtil.setVmDeviceServerLevel(i8);
                }
            });
        }
    }

    @NonNull
    public static String getDeviceName(@NonNull Properties properties) {
        String marketName = getMarketName(properties);
        return (marketName == null || marketName.length() <= 0) ? Build.MODEL : marketName;
    }

    public static void checkUpload(@NonNull LevelCallback levelCallback) {
        checkUpload(1, levelCallback);
    }

    public static void checkUpload(int i7, @NonNull final LevelCallback levelCallback) {
        L.d("DeviceInfoUtil", "checkUpload() category:" + i7 + ", callback:" + levelCallback);
        int vmDeviceLevel = getVmDeviceLevel();
        if (vmDeviceLevel == 0) {
            VmDeviceInfo deviceInfo = getDeviceInfo();
            if (deviceInfo != null) {
                upload(deviceInfo, i7, new LevelCallback() { // from class: net.easyconn.carman.utils.q
                    @Override // net.easyconn.carman.utils.DeviceInfoUtil.LevelCallback
                    public final void onLevelChanged(int i8) {
                        DeviceInfoUtil.lambda$checkUpload$0(levelCallback, i8);
                    }
                });
                return;
            } else {
                levelCallback.onLevelChanged(vmDeviceLevel);
                return;
            }
        }
        levelCallback.onLevelChanged(vmDeviceLevel);
    }
}
