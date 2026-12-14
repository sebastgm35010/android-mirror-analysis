package net.easyconn.carman.common.httpapi;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.ChannelUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HttpApiUtil {
    public static final String BIZ = "android";
    public static final String BUILD_NUMBER = "build_number";
    public static final String CHANNEL = "channel";
    public static final String IMEI = "imei";
    public static final String MODEL = "model";
    public static final String OS = "OS";
    public static final String PACKAGE_NAME = "package_name";
    public static final String SEPARATOR = "/";
    private static final String TAG = "HttpApiUtil";
    public static final String UUID = "uuid";
    public static final String VERSION = "v3.3.3";
    public static final String VERSION_CODE = "version_code";
    public static final String VERSION_NAME = "version_name";
    public static final String XAPPID = "X-APP-ID";
    public static final String XBIZ = "X-BIZ";
    public static final String XCLIENT = "X-CLIENT";
    public static final String XDEVICE = "X-DEVICE";
    public static final String XLANGUAGE = "X-LANGUAGE";
    public static final String XPROJECT = "X-PROJECT";
    public static final String XSIGN = "X-SIGN";
    public static final String XTOKEN = "X-TOKEN";
    public static final String XUSERID = "X-USERID";
    public static final String appKey = "abc123";
    public static final String format = ".json";

    @NonNull
    public static String getEncodeXClientStr() {
        return Base64Encoder.encode(getXClientJson().toString());
    }

    @NonNull
    public static String getEncodeXDeviceStr() {
        return Base64Encoder.encode(getXDeviceJson().toString());
    }

    @NonNull
    public static JSONObject getXClientJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("package_name", f2.a.i());
            jSONObject.put("version_name", f2.a.d());
            jSONObject.put("version_code", f2.a.c());
            jSONObject.put("build_number", BuildConfigBridge.getImpl().getBuildHash());
            jSONObject.put("channel", ChannelUtil.getCachedLinkChannel());
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    @NonNull
    public static JSONObject getXDeviceJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("imei", f2.a.g(x.a()));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    public String getXProject() {
        String packageName = x.a().getPackageName();
        String cachedLinkChannel = ChannelUtil.getCachedLinkChannel();
        if (TextUtils.isEmpty(cachedLinkChannel)) {
            return packageName;
        }
        return packageName + "-" + cachedLinkChannel;
    }
}
