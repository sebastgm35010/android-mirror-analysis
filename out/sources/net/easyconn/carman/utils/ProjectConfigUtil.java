package net.easyconn.carman.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.SocketTimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.httpapi.HttpUrlConnectionApi;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class ProjectConfigUtil {
    private static ProjectConfigUtil sInstance;
    private final AtomicBoolean isOnRequesting = new AtomicBoolean(false);
    private final Handler mTimeoutHandler = new Handler(Looper.getMainLooper());

    public enum ConfigStatus {
        DEFAULT(1),
        ALLOW(2),
        REFUSE(3),
        WAIT(4);

        private final int value;

        ConfigStatus(int i7) {
            this.value = i7;
        }

        @Nullable
        static ConfigStatus convert(int i7) {
            ConfigStatus configStatus = DEFAULT;
            if (i7 == configStatus.value) {
                return configStatus;
            }
            ConfigStatus configStatus2 = ALLOW;
            if (i7 == configStatus2.value) {
                return configStatus2;
            }
            ConfigStatus configStatus3 = REFUSE;
            if (i7 == configStatus3.value) {
                return configStatus3;
            }
            ConfigStatus configStatus4 = WAIT;
            if (i7 == configStatus4.value) {
                return configStatus4;
            }
            return null;
        }
    }

    private ProjectConfigUtil() {
    }

    @NonNull
    private static JSONObject buildBody(String str, String str2, int i7) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("project_name", str);
            jSONObject2.put("channel_code", str2);
            jSONObject2.put("flavor", i7);
            jSONObject.put("context", jSONObject2);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    private static Context context() {
        return net.easyconn.carman.common.base.x.a();
    }

    @Nullable
    private static ConfigStatus getCacheStatus(String str) {
        return ConfigStatus.convert(SpUtil.getInt(context(), "KEY_CONFIG_STATUS_" + str, -1));
    }

    private ConfigStatus getDefaultStatus(int i7) {
        return isDefaultSupport(i7) ? ConfigStatus.ALLOW : ConfigStatus.REFUSE;
    }

    public static ProjectConfigUtil getInstance() {
        if (sInstance == null) {
            synchronized (ProjectConfigUtil.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ProjectConfigUtil();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    private static boolean isDefaultSupport(int i7) {
        return i7 == 0 || i7 == 3 || i7 == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestHttpConfig$0(HttpUrlConnectionApi httpUrlConnectionApi, HttpUrlConnectionApi.HttpUrlCallback httpUrlCallback) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("wait Timeout");
        httpUrlConnectionApi.setUrlCallback(null);
        httpUrlCallback.onFailure(-200001, socketTimeoutException.getMessage(), socketTimeoutException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestHttpConfig$1(final String str, String str2, int i7) {
        if (this.isOnRequesting.get()) {
            L.w("ProjectConfigUtil", "requestHttpConfig() -> return because isOnRequesting");
            return;
        }
        this.isOnRequesting.set(true);
        final HttpUrlConnectionApi.HttpUrlCallback httpUrlCallback = new HttpUrlConnectionApi.HttpUrlCallback() { // from class: net.easyconn.carman.utils.ProjectConfigUtil.1
            @Override // net.easyconn.carman.common.httpapi.HttpUrlConnectionApi.HttpUrlCallback
            public void onFailure(int i8, String str3, @Nullable Throwable th) {
                L.d("ProjectConfigUtil", "onFailure() code: " + i8 + ", message: " + str3 + ", throwable: " + th);
                ProjectConfigUtil.this.mTimeoutHandler.removeCallbacksAndMessages(null);
                if (i8 == 3042) {
                    ProjectConfigUtil.putCacheStatus(str, ConfigStatus.DEFAULT);
                } else if (i8 == 3043) {
                    ProjectConfigUtil.putCacheStatus(str, ConfigStatus.REFUSE);
                } else if (th != null) {
                    L.e("ProjectConfigUtil", th);
                }
                ProjectConfigUtil.this.isOnRequesting.set(false);
            }

            @Override // net.easyconn.carman.common.httpapi.HttpUrlConnectionApi.HttpUrlCallback
            public void onSuccess(@NonNull JSONObject jSONObject) {
                L.d("ProjectConfigUtil", "onSuccess() response: " + jSONObject);
                ProjectConfigUtil.this.mTimeoutHandler.removeCallbacksAndMessages(null);
                ProjectConfigUtil.putCacheStatus(str, ConfigStatus.ALLOW);
                ProjectConfigUtil.this.isOnRequesting.set(false);
            }
        };
        final HttpUrlConnectionApi httpUrlConnectionApi = new HttpUrlConnectionApi();
        httpUrlConnectionApi.setUrlCallback(httpUrlCallback);
        httpUrlConnectionApi.request(BuildConfigBridge.getImpl().getEnvironment().b(), "project-connect-config", buildBody(str2, str, i7));
        this.mTimeoutHandler.removeCallbacksAndMessages(null);
        this.mTimeoutHandler.postDelayed(new Runnable() { // from class: net.easyconn.carman.utils.b1
            @Override // java.lang.Runnable
            public final void run() {
                ProjectConfigUtil.lambda$requestHttpConfig$0(httpUrlConnectionApi, httpUrlCallback);
            }
        }, 3000L);
        L.d("ProjectConfigUtil", "wait request timeout: 3000");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putCacheStatus(String str, ConfigStatus configStatus) {
        SpUtil.put(context(), "KEY_CONFIG_STATUS_" + str, Integer.valueOf(configStatus.value));
    }

    private void requestHttpConfig(final String str, final String str2, final int i7) {
        net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.utils.a1
            @Override // java.lang.Runnable
            public final void run() {
                this.f57702b.lambda$requestHttpConfig$1(str2, str, i7);
            }
        });
    }

    public ConfigStatus requestConfig(String str, int i7) {
        String project = PhoneBrandUtil.getProject(context());
        if (TextUtils.isEmpty(project)) {
            L.e("ProjectConfigUtil", "error project package:" + context().getPackageName());
            return ConfigStatus.REFUSE;
        }
        if ("com.cfmoto.cfmotointernational".equals(project)) {
            L.d("ProjectConfigUtil", "request config with " + project);
            return (i7 == 65540 || i7 == 65536 || i7 == 65585) ? ConfigStatus.ALLOW : ConfigStatus.REFUSE;
        }
        if ("cfmoto.ridesync".equals(project)) {
            L.d("ProjectConfigUtil", "request config with " + project);
            return (i7 == 65540 || i7 == 65536 || i7 == 65585) ? ConfigStatus.ALLOW : ConfigStatus.REFUSE;
        }
        if ("com.lxt.cfmoto".equalsIgnoreCase(project) || "com.lxt.cfmoto.dev".equalsIgnoreCase(project)) {
            L.d("ProjectConfigUtil", "request config with " + project + " flavor:" + i7);
            return i7 == 65536 ? ConfigStatus.ALLOW : ConfigStatus.REFUSE;
        }
        if ("com.cfmoto".equalsIgnoreCase(project) || "com.cfmoto.dev".equalsIgnoreCase(project)) {
            L.d("ProjectConfigUtil", "request config with " + project + " flavor:" + i7);
            return i7 == 65537 ? ConfigStatus.ALLOW : ConfigStatus.REFUSE;
        }
        if ("com.cfmoto.zeeho".equals(project) || "com.cfmoto.zeeho.dev".equalsIgnoreCase(project)) {
            L.d("ProjectConfigUtil", "request config with " + project + " flavor:" + i7);
            return (i7 == 65541 || i7 == 65537) ? ConfigStatus.ALLOW : ConfigStatus.REFUSE;
        }
        ConfigStatus cacheStatus = getCacheStatus(str);
        if (!NetUtils.isOpenNetWork(context())) {
            return (cacheStatus == null || cacheStatus == ConfigStatus.DEFAULT) ? getDefaultStatus(i7) : cacheStatus;
        }
        requestHttpConfig(project, str, i7);
        if (cacheStatus == null) {
            return ConfigStatus.WAIT;
        }
        return cacheStatus == ConfigStatus.DEFAULT ? getDefaultStatus(i7) : cacheStatus;
    }
}
