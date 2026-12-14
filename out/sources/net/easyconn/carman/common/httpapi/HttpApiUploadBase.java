package net.easyconn.carman.common.httpapi;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpApiUploadBase<R, T> extends HttpCommonApi<R, T> {
    private static final String HEAD_URL = "/api/pkg/";
    private String uploadFileName;
    private String uploadFilePath;

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected Request getRequest() {
        String json;
        L.d("HttpApiBase", "url:" + getURL());
        String token = getToken();
        JSONObject jSONObject = this.mContextJSON;
        if (jSONObject != null) {
            json = GsonUtils.toJson(jSONObject);
            L.d("HttpApiBase", "body:" + json);
        } else {
            json = "{\"context\": {}}";
        }
        MultipartBody multipartBodyBuild = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", this.uploadFileName, RequestBody.create(MediaType.parse("multipart/form-data"), new File(this.uploadFilePath))).addFormDataPart(TtmlNode.TAG_BODY, Base64Encoder.encode(json)).build();
        String sign = getSign();
        Request.Builder requestBuilder = getRequestBuilder(sign);
        L.d("HttpApiBase", "X-SIGN:" + sign);
        if (token != null) {
            requestBuilder.addHeader("X-TOKEN", token);
        }
        L.d("HttpApiBase", "X-TOKEN:" + token);
        requestBuilder.addHeader("X-LANGUAGE", f2.a.h(x.a()));
        requestBuilder.addHeader("X-DEVICE", HttpApiUtil.getEncodeXDeviceStr());
        requestBuilder.addHeader("X-CLIENT", HttpApiUtil.getEncodeXClientStr());
        requestBuilder.post(multipartBodyBuild);
        return requestBuilder.build();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getSign() {
        String str = HEAD_URL + getApiName();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        L.v("HttpApiBase", "Sign:" + (getToken() + f2.a.g(x.a()) + "abc123" + str + jCurrentTimeMillis));
        return MD5Utils.Md5(getToken() + f2.a.g(x.a()) + "abc123" + str + jCurrentTimeMillis).toUpperCase() + "," + jCurrentTimeMillis;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getURL() {
        return Config.get().getEnvironment().h() + HEAD_URL + getApiName();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public boolean isUploadFile() {
        return true;
    }

    public void setUploadFilePath(String str, String str2) {
        this.uploadFileName = str;
        this.uploadFilePath = str2;
    }
}
