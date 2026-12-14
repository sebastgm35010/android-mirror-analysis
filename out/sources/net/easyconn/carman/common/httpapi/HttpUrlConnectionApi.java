package net.easyconn.carman.common.httpapi;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HttpUrlConnectionApi extends HttpApiUtil {
    public static final int CAN_NOT_CONNECT_PROJECT = 3043;
    public static final int NOT_CONFIG_PROJECT = 3042;
    private static final String TAG = "HttpUrlApi";

    @Nullable
    private HttpUrlCallback mUrlCallback;

    public interface HttpUrlCallback {
        void onFailure(int i7, String str, @Nullable Throwable th);

        void onSuccess(@NonNull JSONObject jSONObject);
    }

    private void callbackFailure(int i7, String str, @Nullable Throwable th) {
        HttpUrlCallback httpUrlCallback = this.mUrlCallback;
        if (httpUrlCallback != null) {
            httpUrlCallback.onFailure(i7, str, th);
        }
    }

    private void callbackSuccess(JSONObject jSONObject) {
        HttpUrlCallback httpUrlCallback = this.mUrlCallback;
        if (httpUrlCallback != null) {
            httpUrlCallback.onSuccess(jSONObject);
        }
    }

    @NonNull
    private static String getSign(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String str2 = f2.a.g(x.a()) + "abc123" + ("/v3.3.3/" + str + ".json") + jCurrentTimeMillis;
        L.v(TAG, "Sign:" + str2);
        return MD5Utils.Md5(str2).toUpperCase() + "," + jCurrentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$request$0(String str, String str2, JSONObject jSONObject) {
        try {
            String str3 = String.format("%s/%s/%s%s", str, HttpApiUtil.VERSION, str2, ".json");
            L.v(TAG, "url:" + str3);
            L.v(TAG, "body:" + jSONObject);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Content-Type", "application/text");
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
            httpURLConnection.setRequestProperty("X-BIZ", "android");
            httpURLConnection.setRequestProperty("X-CLIENT", HttpApiUtil.getEncodeXClientStr());
            httpURLConnection.setRequestProperty("X-DEVICE", HttpApiUtil.getEncodeXDeviceStr());
            httpURLConnection.setRequestProperty("X-PROJECT", getXProject());
            httpURLConnection.setRequestProperty("X-SIGN", getSign(str2));
            for (Map.Entry<String, List<String>> entry : httpURLConnection.getRequestProperties().entrySet()) {
                L.v(TAG, entry.getKey() + ":" + entry.getValue());
            }
            httpURLConnection.connect();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), StandardCharsets.UTF_8);
            outputStreamWriter.write(Base64Encoder.encode(jSONObject.toString()));
            outputStreamWriter.close();
            int responseCode = httpURLConnection.getResponseCode();
            L.d(TAG, "responseCode: " + responseCode);
            if (responseCode == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i7 = inputStream.read(bArr);
                    if (i7 == -1) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i7);
                    }
                }
                String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                L.d(TAG, "response: " + string);
                inputStream.close();
                byteArrayOutputStream.close();
                JSONObject jSONObject2 = new JSONObject(string);
                int iOptInt = jSONObject2.optInt("code");
                if (iOptInt == 0) {
                    callbackSuccess(jSONObject2);
                } else {
                    callbackFailure(iOptInt, jSONObject2.optString(CrashHianalyticsData.MESSAGE), null);
                }
            } else {
                callbackFailure(responseCode, "response code error", null);
            }
            httpURLConnection.disconnect();
        } catch (Exception e7) {
            L.e(TAG, e7);
            callbackFailure(-200001, e7.getMessage(), e7);
        }
    }

    public void request(final String str, final String str2, final JSONObject jSONObject) {
        j.r(new Runnable() { // from class: net.easyconn.carman.common.httpapi.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f55027b.lambda$request$0(str, str2, jSONObject);
            }
        });
    }

    public void setUrlCallback(@Nullable HttpUrlCallback httpUrlCallback) {
        this.mUrlCallback = httpUrlCallback;
    }
}
