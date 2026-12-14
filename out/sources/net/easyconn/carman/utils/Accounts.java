package net.easyconn.carman.utils;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.response.AfterEntity;
import net.easyconn.carman.common.httpapi.response.UserInfoEntity;
import net.easyconn.carman.common.httpapi.response.UserRewardInfoEntity;
import net.easyconn.carman.common.httpapi.response.UserThirdPartyInfoEntity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class Accounts {
    private static final String TAG = "Accounts";

    private static void addUmenAccountStats(String str, String str2) {
        net.easyconn.carman.i1.onProfileSignIn(str, str2);
    }

    public static void clearUserId(@NonNull Context context) {
        SpUtil.put(context, HttpConstants.USER_ID, "");
    }

    public static void clearUserInfo() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        SpUtil.put(applicationA, "X-TOKEN", "");
        SpUtil.put(applicationA, HttpConstants.USER_ID, "");
        SpUtil.put(applicationA, HttpConstants.AVATAR, "");
        SpUtil.put(applicationA, HttpConstants.NICK_NAME, "");
        y3.b.c();
        y3.b.l();
    }

    @NonNull
    public static String getAccountId(@Nullable Context context) {
        return SpUtil.getString(context, HttpConstants.ACCOUNT_ID, "");
    }

    public static synchronized LinkedHashMap<Integer, String> getMap(@NonNull Context context, String str) {
        try {
            String userId = getUserId(context);
            if (TextUtils.isEmpty(userId)) {
                userId = "";
            }
            String string = SpUtil.getString(context, str + userId, "");
            if (TextUtils.isEmpty(string) && SpUtil.getBoolean(context, "isChangeSpVIP", true)) {
                String string2 = SpUtil.getString(context, str, "");
                if (!TextUtils.isEmpty(string2)) {
                    SpUtil.put(context, str + userId, string2);
                    SpUtil.put(context, "isChangeSpVIP", Boolean.FALSE);
                    string = SpUtil.getString(context, str + userId, "");
                }
            }
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
            try {
                JSONObject jSONObject = new JSONObject(string);
                JSONArray jSONArrayNames = jSONObject.names();
                if (jSONArrayNames != null) {
                    for (int i7 = 0; i7 < jSONArrayNames.length(); i7++) {
                        String string3 = jSONArrayNames.getString(i7);
                        linkedHashMap.put(Integer.valueOf(Integer.parseInt(string3)), jSONObject.optString(string3));
                    }
                }
                return linkedHashMap;
            } catch (Exception e7) {
                L.e(TAG, e7);
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public static String getToken(@NonNull Context context) {
        try {
            String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), "X-TOKEN", "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return string;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    @NonNull
    public static String getUserAvatar(Context context) {
        return SpUtil.getString(context, HttpConstants.AVATAR, "");
    }

    @NonNull
    public static String getUserId(@Nullable Context context) {
        try {
            String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), HttpConstants.USER_ID, "");
            return TextUtils.isEmpty(string) ? "" : string;
        } catch (Exception e7) {
            L.e(TAG, e7);
            return "";
        }
    }

    @NonNull
    public static String getUserName(Context context) {
        return SpUtil.getString(context, HttpConstants.NICK_NAME, "");
    }

    public static boolean isLogin(Context context) {
        return !TextUtils.isEmpty(getToken(context));
    }

    public static void putUserId(@NonNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpUtil.put(context, HttpConstants.USER_ID, str);
    }

    public static synchronized void saveMap(@NonNull Context context, String str, @NonNull LinkedHashMap<Integer, String> linkedHashMap) {
        try {
            String userId = getUserId(context);
            if (TextUtils.isEmpty(userId)) {
                userId = "";
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<Integer, String> entry : linkedHashMap.entrySet()) {
                try {
                    jSONObject.put(String.valueOf(entry.getKey()), entry.getValue());
                } catch (JSONException e7) {
                    L.e(TAG, e7);
                }
            }
            SpUtil.put(context, str + userId, jSONObject.toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void saveUserInfo(@NonNull UserInfoEntity userInfoEntity) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        String user_avatar = userInfoEntity.getUser_avatar();
        if (!TextUtils.isEmpty(user_avatar)) {
            SpUtil.put(applicationA, HttpConstants.AVATAR, user_avatar);
        }
        String nick_name = userInfoEntity.getNick_name();
        if (!TextUtils.isEmpty(nick_name)) {
            SpUtil.put(applicationA, HttpConstants.NICK_NAME, nick_name);
        } else if (!TextUtils.isEmpty(getUserId(applicationA))) {
            SpUtil.put(applicationA, HttpConstants.NICK_NAME, "车友" + getUserId(applicationA));
        }
        String phone_num = userInfoEntity.getPhone_num();
        if (!TextUtils.isEmpty(phone_num)) {
            SpUtil.put(applicationA, "PHONE", phone_num);
        }
        String my_car = userInfoEntity.getMy_car();
        if (!TextUtils.isEmpty(my_car)) {
            SpUtil.put(applicationA, HttpConstants.MY_CAR, my_car);
        }
        String gender = userInfoEntity.getGender();
        if (!TextUtils.isEmpty(gender)) {
            SpUtil.put(applicationA, HttpConstants.GENDER, gender);
        }
        String birth_year = userInfoEntity.getBirth_year();
        if (!TextUtils.isEmpty(birth_year)) {
            SpUtil.put(applicationA, HttpConstants.BIRTH_YEAR, birth_year);
        }
        String level = userInfoEntity.getLevel();
        if (!TextUtils.isEmpty(level)) {
            SpUtil.put(applicationA, HttpConstants.LEVEL, level);
        }
        String credits = userInfoEntity.getCredits();
        if (TextUtils.isEmpty(credits)) {
            return;
        }
        SpUtil.put(applicationA, HttpConstants.INTEGRAL, credits);
    }

    public static void saveUserRewardInfo(@Nullable UserRewardInfoEntity userRewardInfoEntity) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (userRewardInfoEntity != null) {
            AfterEntity after = userRewardInfoEntity.getAfter();
            String credits = after.getCredits();
            String experience = after.getExperience();
            String level = after.getLevel();
            if (!TextUtils.isEmpty(credits)) {
                SpUtil.put(applicationA, HttpConstants.AFTER_CREDITS, credits);
                SpUtil.put(applicationA, HttpConstants.INTEGRAL, credits);
            }
            if (!TextUtils.isEmpty(experience)) {
                SpUtil.put(applicationA, HttpConstants.AFTER_EXPERIENCE, experience);
            }
            if (TextUtils.isEmpty(level)) {
                return;
            }
            SpUtil.put(applicationA, HttpConstants.AFTER_LEVEL, level);
        }
    }

    public static void saveUserThirdPartyInfo(@Nullable List<UserThirdPartyInfoEntity> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        for (UserThirdPartyInfoEntity userThirdPartyInfoEntity : list) {
            String third_party_type = userThirdPartyInfoEntity.getThird_party_type();
            String avatar = userThirdPartyInfoEntity.getAvatar();
            String nick_name = userThirdPartyInfoEntity.getNick_name();
            String open_id = userThirdPartyInfoEntity.getOpen_id();
            if (third_party_type.equals(HttpConstants.LOGIN_BY_QQ)) {
                SpUtil.put(applicationA, HttpConstants.AVATAR_QQ, avatar);
                SpUtil.put(applicationA, HttpConstants.LOGIN_BY_QQ, nick_name);
                SpUtil.put(applicationA, HttpConstants.OPEN_ID_QQ, open_id);
            }
            if (third_party_type.equals(HttpConstants.LOGIN_BY_WECHAT)) {
                SpUtil.put(applicationA, HttpConstants.AVATAR_WECHAT, avatar);
                SpUtil.put(applicationA, HttpConstants.LOGIN_BY_WECHAT, nick_name);
                SpUtil.put(applicationA, HttpConstants.OPEN_ID_WECHAT, open_id);
            }
            if (third_party_type.equals(HttpConstants.LOGIN_BY_360)) {
                SpUtil.put(applicationA, HttpConstants.AVATAR_360, avatar);
                SpUtil.put(applicationA, HttpConstants.LOGIN_BY_360, nick_name);
                SpUtil.put(applicationA, HttpConstants.OPEN_ID_360, open_id);
            }
            addUmenAccountStats(third_party_type, getUserId(net.easyconn.carman.common.base.x.a()));
        }
    }
}
