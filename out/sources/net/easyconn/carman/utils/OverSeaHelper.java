package net.easyconn.carman.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.OverseaBlackHttp;
import net.easyconn.carman.common.httpapi.api.OverseaCustommadeHttp;
import net.easyconn.carman.common.httpapi.request.OverseaCustomMadeRequest;
import net.easyconn.carman.common.httpapi.request.OverseaRequest;
import net.easyconn.carman.common.httpapi.response.BaseResponse;
import net.easyconn.carman.common.httpapi.response.CustomSwitch;
import net.easyconn.carman.common.httpapi.response.OverseaBlackResponse;
import net.easyconn.carman.mirror.PalaceGridItemSpotify;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class OverSeaHelper {
    private static final String SP_APP_LANDSCAPE = "sp_app_landscape";
    private static final String SP_CANCEL_MASK = "sp_cancel_mask";
    private static final String SP_DESKTOP_ICON_TEXT = "sp_desktop_icon_text";
    private static final String SP_DESKTOP_ICON_URL = "sp_desktop_icon_url";
    private static final String SP_MIRROR_LANDSCAPE = "sp_mirror_landscape";
    public static final String SP_QUIT_MIRROR = "sp_quit_mirror";
    private static final String SP_WEB_BROWSER = "sp_web_browser";
    public static final int SWITCH_CLOSE = 0;
    public static final int SWITCH_OPEN = 1;
    public static final String TAG = "OverSeaHelper";
    private static OverSeaHelper instance;
    private final HttpApiBase.JsonHttpResponseListener responseListener = new HttpApiBase.JsonHttpResponseListener<OverseaBlackResponse>() { // from class: net.easyconn.carman.utils.OverSeaHelper.1
        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            String str2 = OverSeaHelper.TAG;
            if (("error data = " + str) == null) {
                str = (th == null || th.getMessage() == null) ? "" : th.getMessage();
            }
            L.p(str2, str);
            Application applicationA = net.easyconn.carman.common.base.x.a();
            if (!(th instanceof HttpApiBase.JsonHttpResponseException) || ((HttpApiBase.JsonHttpResponseException) th).getCode() == 0) {
                return;
            }
            SpUtil.put(applicationA, "canNotScreenThrowing", "");
            SpUtil.put(applicationA, "canControlAndScreenThrowing", "");
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onSuccess(OverseaBlackResponse overseaBlackResponse, String str) {
            Application applicationA = net.easyconn.carman.common.base.x.a();
            if (overseaBlackResponse != null) {
                SpUtil.put(applicationA, "canNotScreenThrowing", overseaBlackResponse.getCanNotScreenThrowing());
                SpUtil.put(applicationA, "canControlAndScreenThrowing", overseaBlackResponse.getCanControlAndScreenThrowing());
            } else {
                SpUtil.put(applicationA, "canNotScreenThrowing", "");
                SpUtil.put(applicationA, "canControlAndScreenThrowing", "");
            }
        }
    };
    List<String> canControlAndThrowing = null;
    private HttpApiBase.JsonHttpResponseListener responseListener2 = new HttpApiBase.JsonHttpResponseListener<BaseResponse>() { // from class: net.easyconn.carman.utils.OverSeaHelper.2
        private void updateView() {
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof BaseActivity) {
                boolean zIsDestroyed = activityO.isDestroyed();
                L.d(OverSeaHelper.TAG, "onCustomMadeResponse activity: " + activityO + ", isDestroyed: " + zIsDestroyed);
                if (zIsDestroyed) {
                    return;
                }
                ((BaseActivity) activityO).R0();
            }
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.e(OverSeaHelper.TAG, th);
            updateView();
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onSuccess(BaseResponse baseResponse, String str) {
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            int i7;
            JSONObject jSONObjectOptJSONObject;
            boolean z17;
            JSONArray jSONArray;
            boolean z18;
            L.p(OverSeaHelper.TAG, "response = " + str);
            Application applicationA = net.easyconn.carman.common.base.x.a();
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("navApps");
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("musicApps");
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("phonicApps");
                    if (jSONArrayOptJSONArray != null) {
                        BaseHelper.resetWhiteMap(BaseHelper.convertArray(jSONArrayOptJSONArray.toString()), MapHelper.mMapMap);
                    }
                    if (jSONArrayOptJSONArray2 != null) {
                        BaseHelper.resetWhiteMap(BaseHelper.convertArray(jSONArrayOptJSONArray2.toString()), MusicHelper.mMusicMap);
                    }
                    if (jSONArrayOptJSONArray3 != null) {
                        BaseHelper.resetWhiteMap(BaseHelper.convertArray(jSONArrayOptJSONArray3.toString()), SpeechHelper.mSpeechMap);
                    }
                    if (jSONObject.has("customer_settings")) {
                        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("customer_settings");
                        if (jSONArrayOptJSONArray4 != null) {
                            int i8 = 0;
                            boolean z19 = false;
                            boolean z20 = false;
                            z8 = false;
                            z17 = false;
                            z9 = false;
                            z10 = false;
                            z11 = false;
                            z12 = false;
                            z13 = false;
                            z14 = false;
                            z15 = false;
                            z16 = false;
                            while (i8 < jSONArrayOptJSONArray4.length()) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray4.optJSONObject(i8);
                                if (jSONObjectOptJSONObject2 != null) {
                                    jSONArray = jSONArrayOptJSONArray4;
                                    String strOptString = jSONObjectOptJSONObject2.optString("switch_name");
                                    z18 = z20;
                                    int iOptInt = jSONObjectOptJSONObject2.optInt("switch_value");
                                    if ("drivingMode".equalsIgnoreCase(strOptString)) {
                                        if (applicationA != null) {
                                            SpUtil.put(applicationA, "sp_driving_mode", Integer.valueOf(iOptInt));
                                        }
                                        z20 = z18;
                                        z19 = true;
                                    } else if ("paidVoice".equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setOverseaSpeechOpen(applicationA, iOptInt);
                                        z20 = z18;
                                        z10 = true;
                                    } else if ("thirdPartyApp".equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setThirdAppOpen(applicationA, iOptInt);
                                        z20 = z18;
                                        z12 = true;
                                    } else if ("youtube".equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setYoutubeOpen(applicationA, iOptInt);
                                        z20 = z18;
                                        z11 = true;
                                    } else if ("mapBox".equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setMapboxOpen(iOptInt);
                                        z20 = z18;
                                        z9 = true;
                                    } else if (PalaceGridItemSpotify.KEY_SPOTIFY.equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setSpotifyOpen(applicationA, iOptInt);
                                        z20 = z18;
                                        z17 = true;
                                    } else if ("twinSpace".equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setTwinspaceShow(iOptInt);
                                        z20 = z18;
                                        z13 = true;
                                    } else if (CustomSwitch.FORCE_LANDSCAPE.equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setForceLandscape(applicationA, iOptInt);
                                        z20 = z18;
                                        z14 = true;
                                    } else if ("webBrowser".equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setWebBrowser(applicationA, iOptInt);
                                        z20 = z18;
                                        z15 = true;
                                    } else if ("mirrorLandscape".equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setMirrorLandscape(applicationA, iOptInt);
                                        z20 = true;
                                    } else if ("cancelMask".equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setCancelMask(applicationA, iOptInt);
                                        z20 = z18;
                                        z8 = true;
                                    } else if (CustomSwitch.KEY_QUIT_MIRROR.equalsIgnoreCase(strOptString)) {
                                        OverSeaHelper.setQuitMirror(applicationA, iOptInt);
                                        z20 = z18;
                                        z16 = true;
                                    }
                                    i8++;
                                    jSONArrayOptJSONArray4 = jSONArray;
                                } else {
                                    jSONArray = jSONArrayOptJSONArray4;
                                    z18 = z20;
                                }
                                z20 = z18;
                                i8++;
                                jSONArrayOptJSONArray4 = jSONArray;
                            }
                            boolean z21 = z20;
                            if (!z19 && applicationA != null) {
                                SpUtil.put(applicationA, "sp_driving_mode", 0);
                            }
                            z7 = z21;
                        } else {
                            z7 = false;
                            z8 = false;
                            z17 = false;
                            z9 = false;
                            z10 = false;
                            z11 = false;
                            z12 = false;
                            z13 = false;
                            z14 = false;
                            z15 = false;
                            z16 = false;
                        }
                        z6 = z17;
                    } else {
                        if (applicationA != null) {
                            SpUtil.put(applicationA, "sp_driving_mode", 0);
                        }
                        z6 = false;
                        z7 = false;
                        z8 = false;
                        z9 = false;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                        z13 = false;
                        z14 = false;
                        z15 = false;
                        z16 = false;
                    }
                    if (z6) {
                        i7 = 0;
                    } else {
                        i7 = 0;
                        OverSeaHelper.setSpotifyOpen(applicationA, 0);
                    }
                    if (!z9) {
                        OverSeaHelper.setMapboxOpen(i7);
                    }
                    if (!z10) {
                        OverSeaHelper.setOverseaSpeechOpen(applicationA, i7);
                    }
                    if (!z11) {
                        OverSeaHelper.setYoutubeOpen(applicationA, i7);
                    }
                    if (!z12) {
                        OverSeaHelper.setThirdAppOpen(applicationA, i7);
                    }
                    if (!z13) {
                        OverSeaHelper.setTwinspaceShow(i7);
                    }
                    if (!z14) {
                        OverSeaHelper.setForceLandscape(applicationA, i7);
                    }
                    if (!z15) {
                        OverSeaHelper.setWebBrowser(applicationA, i7);
                    }
                    if (!z7) {
                        OverSeaHelper.setMirrorLandscape(applicationA, i7);
                    }
                    if (!z8) {
                        OverSeaHelper.setCancelMask(applicationA, i7);
                    }
                    if (!z16) {
                        OverSeaHelper.setQuitMirror(applicationA, i7);
                    }
                    if (!jSONObject.has("desktop_icon_info") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("desktop_icon_info")) == null) {
                        OverSeaHelper.removeDesktopIconData(applicationA);
                    } else {
                        String strOptString2 = jSONObjectOptJSONObject.optString("desktop_icon_label");
                        String strOptString3 = jSONObjectOptJSONObject.optString(CustomSwitch.KEY_DESKTOP_LOGO);
                        SpUtil.put(applicationA, OverSeaHelper.SP_DESKTOP_ICON_TEXT, strOptString2);
                        SpUtil.put(applicationA, OverSeaHelper.SP_DESKTOP_ICON_URL, strOptString3);
                    }
                } catch (Exception e7) {
                    L.e(OverSeaHelper.TAG, e7);
                }
                updateView();
            }
            OverSeaHelper.setSwitchOnPXCConnect(net.easyconn.carman.common.base.x.a());
        }
    };

    private OverSeaHelper() {
    }

    public static String getDesktopIconText(Context context) {
        return SpUtil.getString(context, SP_DESKTOP_ICON_TEXT, null);
    }

    public static String getDesktopIconUrl(Context context) {
        return SpUtil.getString(context, SP_DESKTOP_ICON_URL, null);
    }

    public static synchronized OverSeaHelper getInstance() {
        try {
            if (instance == null) {
                instance = new OverSeaHelper();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static boolean isCancelMask(Context context) {
        return SpUtil.getInt(context, SP_CANCEL_MASK, 0) == 1;
    }

    private static boolean isFactoryInstall(Context context) {
        return net.easyconn.carman.sdk_communication.b0.f0();
    }

    public static boolean isForceLandscape(Context context) {
        return SpUtil.getInt(context, SP_APP_LANDSCAPE, 0) == 1;
    }

    public static boolean isMirrorLandscape(Context context) {
        return SpUtil.getInt(context, SP_MIRROR_LANDSCAPE, 0) == 1;
    }

    public static boolean isOverseaSpeechOpen(Context context) {
        return SpUtil.getInt(context, "sp_speech_open", 0) == 1;
    }

    public static boolean isQuitMirror(Context context) {
        return SpUtil.getInt(context, "sp_quit_mirror", 0) == 1;
    }

    public static boolean isShowWebBrowser(Context context) {
        return SpUtil.getInt(context, SP_WEB_BROWSER, 0) == 1;
    }

    public static boolean isShowYoutube(Context context) {
        return false;
    }

    public static boolean isSpotifyOpen(Context context) {
        return SpUtil.getInt(context, "sp_spotify_open", 0) == 1;
    }

    public static void removeCarDesktopData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removeDesktopIconData(Context context) {
        SpUtil.remove(context, SP_DESKTOP_ICON_TEXT);
        SpUtil.remove(context, SP_DESKTOP_ICON_URL);
    }

    public static void setCancelMask(Context context, int i7) {
        SpUtil.put(context, SP_CANCEL_MASK, Integer.valueOf(i7));
    }

    public static void setForceLandscape(Context context, int i7) {
        SpUtil.put(context, SP_APP_LANDSCAPE, Integer.valueOf(i7));
    }

    public static void setMapboxOpen(int i7) {
        if (isFactoryInstall(net.easyconn.carman.common.base.x.a())) {
            z2.m.f(i7);
        }
    }

    public static void setMirrorLandscape(Context context, int i7) {
        SpUtil.put(context, SP_MIRROR_LANDSCAPE, Integer.valueOf(i7));
    }

    public static void setOverseaSpeechOpen(Context context, int i7) {
        if (isFactoryInstall(context)) {
            SpUtil.put(context, "sp_speech_open", Integer.valueOf(i7));
        }
    }

    public static void setQuitMirror(Context context, int i7) {
        SpUtil.put(context, "sp_quit_mirror", Integer.valueOf(i7));
    }

    public static void setSpotifyOpen(Context context, int i7) {
        if (isFactoryInstall(context)) {
            SpUtil.put(context, "sp_spotify_open", Integer.valueOf(i7));
        }
    }

    public static void setSwitchOnPXCConnect(Context context) {
        if (isFactoryInstall(context)) {
            L.d(TAG, "is factory install");
            return;
        }
        SpUtil.put(context, "sp_speech_open", 0);
        if (LanguageUtils.isJapanese()) {
            SpUtil.put(context, "sp_spotify_open", 0);
            z2.m.f(0);
            SpUtil.put(context, "sp_youtube_open", 0);
            setTwinspaceShow(0);
        } else {
            SpUtil.put(context, "sp_spotify_open", 1);
            z2.m.f(1);
            SpUtil.put(context, "sp_youtube_open", 1);
        }
        SpUtil.put(context, "sp_thirdapp_open", 1);
        SpUtil.put(context, SP_WEB_BROWSER, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setThirdAppOpen(Context context, int i7) {
        if (isFactoryInstall(context)) {
            SpUtil.put(context, "sp_thirdapp_open", Integer.valueOf(i7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setTwinspaceShow(int i7) {
        y3.c.c(i7);
    }

    public static void setWebBrowser(Context context, int i7) {
        if (isFactoryInstall(net.easyconn.carman.common.base.x.a())) {
            SpUtil.put(context, SP_WEB_BROWSER, Integer.valueOf(i7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setYoutubeOpen(Context context, int i7) {
        if (isFactoryInstall(context)) {
            SpUtil.put(context, "sp_youtube_open", Integer.valueOf(i7));
        }
    }

    public ArrayList getCanControlAndThrowing(Context context) {
        new ArrayList();
        return (ArrayList) BaseHelper.convert2Array(SpUtil.getString(context, "canControlAndScreenThrowing", null));
    }

    public ArrayList getCanotScreenThrowing(Context context) {
        new ArrayList();
        return (ArrayList) BaseHelper.convert2Array(SpUtil.getString(context, "canNotScreenThrowing", null));
    }

    public void getCustommadeResponse() {
        OverseaCustomMadeRequest overseaCustomMadeRequest = new OverseaCustomMadeRequest();
        overseaCustomMadeRequest.setCategory(isFactoryInstall(net.easyconn.carman.common.base.x.a()) ? OverseaCustomMadeRequest.CATEGORY_QZ : OverseaCustomMadeRequest.CATEGORY_HZ);
        OverseaCustommadeHttp overseaCustommadeHttp = new OverseaCustommadeHttp();
        overseaCustommadeHttp.setBody(overseaCustomMadeRequest);
        overseaCustommadeHttp.setOnJsonHttpResponseListener(this.responseListener2);
        overseaCustommadeHttp.post();
    }

    public void getOverSeaResponse() {
        OverseaRequest overseaRequest = new OverseaRequest();
        OverseaBlackHttp overseaBlackHttp = new OverseaBlackHttp();
        overseaBlackHttp.setBody(overseaRequest);
        overseaBlackHttp.setOnJsonHttpResponseListener(this.responseListener);
        overseaBlackHttp.post();
    }

    public boolean noWhiteAndBlack(Context context) {
        return getCanControlAndThrowing(context).size() == 0 && getCanotScreenThrowing(context).size() == 0;
    }
}
