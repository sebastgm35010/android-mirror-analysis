package net.easyconn.carman.common.httpapi;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DeviceInfoUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public final class HttpConstants {
    public static final String ACCOUNT_ID = "account_id";
    public static final String AFTER_CREDITS = "after_credits";
    public static final String AFTER_EXPERIENCE = "after_experience";
    public static final String AFTER_LEVEL = "after_level";
    public static final String AVATAR = "avatar";
    public static final String AVATAR_360 = "avatar_360";
    public static final String AVATAR_QQ = "qq_avatar";
    public static final String AVATAR_WECHAT = "wechat_avatar";
    public static final String BEFORE_CREDITS = "before_credits";
    public static final String BEFORE_EXPERIENCE = "before_experience";
    public static final String BEFORE_LEVEL = "before_level";
    public static final String BINDING_3RD = "binding-3rd";
    public static final String BIRTH_YEAR = "birth_year";
    public static final String COVER_BINDING = "cover-binding";
    public static final String EDIT_USER_INFO = "edit-user-info";
    public static final String GENDER = "gender";
    public static final String INTEGRAL = "integral";
    public static final String KEY_ACCESS_TOKEN = "access_token_360";
    public static final String KEY_EXPIRE = "expire_360";
    public static final String LEVEL = "level";
    public static final String LOGIN = "login";
    public static final String LOGIN_BY_360 = "QIHU";
    public static final String LOGIN_BY_PHONE = "PHONE";
    public static final String LOGIN_BY_QQ = "QQ";
    public static final String LOGIN_BY_WECHAT = "WECHAT";
    public static final String MESSAGE_CENTER_DETAIL_INFO = "cms/list";
    public static final String MESSAGE_CENTER_NOT_READ = "cms/hasNewCms";
    public static final String MY_CAR = "my_car";
    public static final String NICK_NAME = "nick_name";
    public static final String OPEN_ID_360 = "open_id_360";
    public static final String OPEN_ID_QQ = "qq_open_id";
    public static final String OPEN_ID_WECHAT = "wechat_open_id";
    public static final String OVERSEA_BLACK = "oversea-black-app";
    public static final String OVERSEA_CUSTOM_MADE = "oversea-custom-made-app";
    public static final String PAY_FUN = "pay-function";
    public static final String RELEASE_3RD = "release-3rd";
    public static final String SEND_SMS_PASSWORD = "send-sms-password";
    public static final String SERVICE_ONLINE = "http://www.carbit.cn/jump/qiyuhelpForClient";
    public static final String SIGN = "sign";
    public static final String SP_ACCOUNT_360 = "account_360";
    public static final String SYSTEM_PERSONAL_DETAILS_REFRESH = "system_personal_details_refresh";
    private static final String TAG = "HttpConstants";
    public static final String TOKEN = "X-TOKEN";
    public static final String TOTAL_REPORT = "total_report";
    public static final String UPGRADE_CREDIT = "upgrade_credit";
    public static final String UPGRADE_EXP = "upgrade_exp";
    public static final String UPGRADE_LEVEL = "upgrade_level";
    public static final String USER_ID = "user_id";
    private static final String VM2_HELP_PRE_URL = "https://prem.carbit.cn";
    private static final String VM2_HELP_URL = "https://m.carbit.cn";
    private static final String VM2_HELP_URL_SANDBOX = "https://sm.carbit.cn";

    private static String getAPPname(Context context) {
        return "AppName=" + getApplicationName(context).trim();
    }

    private static String getApplicationName(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i7 = applicationInfo.labelRes;
        return i7 == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(i7);
    }

    public static String getEasyConnectHelpPageUrl() {
        return Config.get().getEnvironment().i() + "/help/connect_help_6";
    }

    public static String getEcHelpUrl1() {
        return String.format("%s/help/ec_help?scrollto=1", Config.get().getEnvironment().i());
    }

    public static String getEcHelpUrl2() {
        return String.format("%s/help/ec_help?scrollto=2", Config.get().getEnvironment().i());
    }

    public static String getGoogleMapSatisfactionUrl() {
        return String.format("%s/help/googlemap/feedback", Config.get().getEnvironment().f());
    }

    public static String getHelpUrl() {
        return String.format("%s/help/ec_help25_list_oversea", Config.get().getEnvironment().f());
    }

    public static String getLanguageSuffix(Context context) {
        String language = context.getResources().getConfiguration().locale.getLanguage();
        L.d(TAG, "getLanguageSuffix language:" + language);
        if (TextUtils.isEmpty(language)) {
            return "en";
        }
        if (language.contains("zh")) {
            return (context.getResources().getConfiguration().locale.toString().toLowerCase().contains("zh_cn") || context.getResources().getConfiguration().locale.toString().toLowerCase().contains("zh_hans") || context.getResources().getConfiguration().locale.toString().toLowerCase().contains("zh_hant") || !context.getResources().getConfiguration().locale.toString().toLowerCase().contains("zh_tw")) ? "zh" : "zh-tw";
        }
        String str = V6Worldview.ARGENTINA;
        if (!language.contains(V6Worldview.ARGENTINA)) {
            str = "de";
            if (!language.contains("de")) {
                if (language.contains("en")) {
                    return "en";
                }
                str = "es";
                if (!language.contains("es")) {
                    str = "fa";
                    if (!language.contains("fa")) {
                        str = "fr";
                        if (!language.contains("fr")) {
                            str = "he";
                            if (!language.contains("he") && !language.contains("iw")) {
                                str = "it";
                                if (!language.contains("it")) {
                                    str = "pt";
                                    if (!language.contains("pt")) {
                                        str = V6Worldview.RUSSIA;
                                        if (!language.contains(V6Worldview.RUSSIA)) {
                                            str = "ko";
                                            if (!language.contains("ko")) {
                                                str = V6Worldview.TURKEY;
                                                if (!language.contains(V6Worldview.TURKEY)) {
                                                    str = "th";
                                                    if (!language.contains("th")) {
                                                        str = "vi";
                                                        if (!language.contains("vi")) {
                                                            if (language.contains(V6Worldview.INDIA)) {
                                                                return "id";
                                                            }
                                                            str = "uk";
                                                            if (!language.contains("uk")) {
                                                                str = "nb";
                                                                if (!language.contains("nb")) {
                                                                    str = "ja";
                                                                    if (!language.contains("ja")) {
                                                                        str = "nl";
                                                                        if (!language.contains("nl")) {
                                                                            str = "sv";
                                                                            if (!language.contains("sv")) {
                                                                                return "en";
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return str;
    }

    public static String getLanguageSuffixExceptZh(Context context) {
        String languageSuffix = getLanguageSuffix(context);
        return languageSuffix.equals("zh") ? languageSuffix : "en";
    }

    public static String getPreventErrorHelpPage(Context context) {
        return getPreventErrorHelpUrl() + "?" + getAPPname(context) + "&Language=" + getLanguageSuffix(context);
    }

    public static String getPreventErrorHelpUrl() {
        return String.format("%s/help/motor_abnormal_main", Config.get().getEnvironment().f());
    }

    public static String getQQFeedbackUrl() {
        return SERVICE_ONLINE;
    }

    public static String getTPMSConnectHelpPageUrl() {
        return Config.get().getEnvironment().i() + "/help/tirepressure";
    }

    public static String getVm2HelpPageUrl() {
        String str;
        if (Config.get().isSandbox()) {
            str = VM2_HELP_URL_SANDBOX;
        } else {
            str = Config.get().isPreOnline() ? VM2_HELP_PRE_URL : VM2_HELP_URL;
        }
        return str + "/help/twinspacev2/feedback?phoneInfo=" + Build.MODEL + "&sysVersion=" + (DeviceInfoUtil.getDeviceOs() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + DeviceInfoUtil.getDeviceVersion());
    }

    public static String getWifiConnectHelpPageUrl() {
        return Config.get().getEnvironment().i() + "/help/wifi_connect";
    }

    public static String getWifiDirectConnectHelpPageUrl() {
        return Config.get().getEnvironment().i() + "/help/no_sense_connect";
    }

    public static String getWjxUrl() {
        return String.format("%s/thirdpartyweb/jump/wjx", Config.get().getEnvironment().f());
    }

    public static String getWrcBuyPageUrl() {
        return Config.get().getEnvironment().i() + "/jump/mall/wrc?channel=900";
    }

    public static String getWrcConnectHelpPageUrl() {
        return Config.get().getEnvironment().i() + "/help/helpfilelist";
    }

    public static String getWrcConnectHelpPageUrlNew() {
        return Config.get().getEnvironment().i() + "/help/helpfilelistnew";
    }

    public static String getXmlyRedirectUrl() {
        return Config.get().getEnvironment().j();
    }
}
