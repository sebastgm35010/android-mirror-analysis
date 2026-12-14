package com.carbit.group.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.carbit.group.bean.GroupConfig;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.http.LoginResponse;
import com.google.android.exoplayer2.util.MimeTypes;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.spotify.android.appremote.api.ContentApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J!\u0010\u0007\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\u000bH\u0016J!\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f\"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u001cH\u0016J\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001fH\u0002J\u0018\u0010 \u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J!\u0010!\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\u000bH\u0016J \u0010!\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\rH\u0016J!\u0010$\u001a\u00020\u00062\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f\"\u00020\u0010H\u0016¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010'\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u001aH\u0016J0\u0010)\u001a\u00020\u0006*\u00020\u001e2\b\b\u0002\u0010\u0007\u001a\u00020\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\u000bH\u0083\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/carbit/group/core/SpCache;", "Lcom/carbit/group/core/FileCache;", "()V", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "clear", "", "commit", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Landroid/content/SharedPreferences$Editor;", "Lkotlin/ExtensionFunctionType;", "contains", "", "keys", "", "", "([Ljava/lang/String;)Z", "getBoolean", "key", ContentApi.ContentType.DEFAULT, "getFloat", "", "getInt", "", "getLoginResponse", "Lcom/carbit/group/bean/http/LoginResponse;", "getLong", "", "getSharedPreferences", "Landroid/content/SharedPreferences;", "Landroid/content/Context;", "getString", "put", "any", "", "remove", "([Ljava/lang/String;)V", "setApplication", "setLoginResponse", "response", "edit", "Companion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpCache implements FileCache {

    @NotNull
    private static final String FILE_NAME = "Group";

    @NotNull
    private static final String KEY_LOGIN_RESPONSE = "KEY_LOGIN_RESPONSE";

    @NotNull
    private static final String TAG = "SpCache";
    private Application application;

    @SuppressLint({"ApplySharedPref"})
    private final void edit(SharedPreferences sharedPreferences, boolean z6, Function1<? super SharedPreferences.Editor, Unit> function1) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Intrinsics.i(editor, "editor");
        function1.invoke(editor);
        if (z6) {
            editor.commit();
        } else {
            editor.apply();
        }
    }

    static /* synthetic */ void edit$default(SpCache spCache, SharedPreferences sharedPreferences, boolean z6, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Intrinsics.i(editor, "editor");
        function1.invoke(editor);
        if (z6) {
            editor.commit();
        } else {
            editor.apply();
        }
    }

    private final SharedPreferences getSharedPreferences(Context application) {
        if (application == null) {
            return null;
        }
        return application.getSharedPreferences(FILE_NAME, 0);
    }

    @Override // com.carbit.group.core.FileCache
    public void clear() {
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Intrinsics.i(editor, "editor");
        editor.clear();
        editor.apply();
    }

    @Override // com.carbit.group.core.FileCache
    public void commit(@NotNull Function1<? super SharedPreferences.Editor, Unit> block) {
        Intrinsics.j(block, "block");
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Intrinsics.i(editor, "editor");
        block.invoke(editor);
        editor.commit();
    }

    @Override // com.carbit.group.core.FileCache
    public boolean contains(@NotNull String... keys) {
        Intrinsics.j(keys, "keys");
        boolean zContains = true;
        if (!(keys.length == 0)) {
            Application application = this.application;
            if (application == null) {
                Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
                application = null;
            }
            SharedPreferences sharedPreferences = getSharedPreferences(application);
            if (sharedPreferences != null) {
                for (String str : keys) {
                    zContains &= sharedPreferences.contains(str);
                }
                return zContains;
            }
        }
        return false;
    }

    @Override // com.carbit.group.core.FileCache
    public boolean getBoolean(@NotNull String key, boolean z6) {
        Intrinsics.j(key, "key");
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        return sharedPreferences == null ? z6 : sharedPreferences.getBoolean(key, z6);
    }

    @Override // com.carbit.group.core.FileCache
    public float getFloat(@NotNull String key, float f7) {
        Intrinsics.j(key, "key");
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        return sharedPreferences == null ? f7 : sharedPreferences.getFloat(key, f7);
    }

    @Override // com.carbit.group.core.FileCache
    public int getInt(@NotNull String key, int i7) {
        Intrinsics.j(key, "key");
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        return sharedPreferences == null ? i7 : sharedPreferences.getInt(key, i7);
    }

    @Override // com.carbit.group.core.FileCache
    @Nullable
    public LoginResponse getLoginResponse() {
        String string$default = FileCache.DefaultImpls.getString$default(this, KEY_LOGIN_RESPONSE, null, 2, null);
        if (string$default.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string$default);
                LoginResponse loginResponse = new LoginResponse();
                String strOptString = jSONObject.optString("token");
                Intrinsics.i(strOptString, "jsonObject.optString(\"token\")");
                loginResponse.setToken(strOptString);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user");
                if (jSONObjectOptJSONObject != null) {
                    GroupUser groupUser = new GroupUser();
                    groupUser.setUserId(jSONObjectOptJSONObject.optLong("userId"));
                    String strOptString2 = jSONObjectOptJSONObject.optString("nickName");
                    Intrinsics.i(strOptString2, "it.optString(\"nickName\")");
                    groupUser.setNickName(strOptString2);
                    String strOptString3 = jSONObjectOptJSONObject.optString(HttpConstants.AVATAR);
                    Intrinsics.i(strOptString3, "it.optString(\"avatar\")");
                    groupUser.setAvatar(strOptString3);
                    Unit unit = Unit.f48771a;
                    loginResponse.setUser(groupUser);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("config");
                if (jSONObjectOptJSONObject2 != null) {
                    loginResponse.setConfig(new GroupConfig(jSONObjectOptJSONObject2.optInt("roomJoinedMaxSize")));
                }
                return loginResponse;
            } catch (Exception e7) {
                LogUtil.INSTANCE.stack(TAG, e7);
            }
        }
        return null;
    }

    @Override // com.carbit.group.core.FileCache
    public long getLong(@NotNull String key, long j7) {
        Intrinsics.j(key, "key");
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        return sharedPreferences == null ? j7 : sharedPreferences.getLong(key, j7);
    }

    @Override // com.carbit.group.core.FileCache
    @NotNull
    public String getString(@NotNull String key, @NotNull String str) {
        Intrinsics.j(key, "key");
        Intrinsics.j(str, "default");
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        if (sharedPreferences == null) {
            return str;
        }
        String string = sharedPreferences.getString(key, str);
        Intrinsics.g(string);
        Intrinsics.i(string, "it.getString(key, default)!!");
        return string;
    }

    @Override // com.carbit.group.core.FileCache
    public void put(@NotNull Function1<? super SharedPreferences.Editor, Unit> block) {
        Intrinsics.j(block, "block");
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Intrinsics.i(editor, "editor");
        block.invoke(editor);
        editor.apply();
    }

    @Override // com.carbit.group.core.FileCache
    public void remove(@NotNull String... keys) {
        Intrinsics.j(keys, "keys");
        if (!(keys.length == 0)) {
            Application application = this.application;
            if (application == null) {
                Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
                application = null;
            }
            SharedPreferences sharedPreferences = getSharedPreferences(application);
            if (sharedPreferences == null) {
                return;
            }
            SharedPreferences.Editor editor = sharedPreferences.edit();
            Intrinsics.i(editor, "editor");
            for (String str : keys) {
                editor.remove(str);
            }
            editor.apply();
        }
    }

    @Override // com.carbit.group.core.FileCache
    public void setApplication(@NotNull Application application) {
        Intrinsics.j(application, "application");
        this.application = application;
    }

    @Override // com.carbit.group.core.FileCache
    public void setLoginResponse(@Nullable LoginResponse response) {
        String string = "";
        if (response != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", response.getToken());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("userId", response.getUser().getUserId());
                jSONObject2.put("nickName", response.getUser().getNickName());
                jSONObject2.put(HttpConstants.AVATAR, response.getUser().getAvatar());
                Unit unit = Unit.f48771a;
                jSONObject.put("user", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                GroupConfig config = response.getConfig();
                jSONObject3.put("roomJoinedMaxSize", config == null ? 50 : config.getRoomJoinedMaxSize());
                jSONObject.put("config", jSONObject3);
                string = jSONObject.toString();
            } catch (Exception unused) {
            }
            Intrinsics.i(string, "{\n            try {\n    …\"\n            }\n        }");
        }
        FileCache.DefaultImpls.put$default(this, KEY_LOGIN_RESPONSE, string, false, 4, null);
    }

    @Override // com.carbit.group.core.FileCache
    public void put(@NotNull String key, @NotNull Object any, boolean commit) {
        Intrinsics.j(key, "key");
        Intrinsics.j(any, "any");
        Application application = this.application;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(application);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Intrinsics.i(editor, "editor");
        if (any instanceof String) {
            editor.putString(key, (String) any);
        } else if (any instanceof Long) {
            editor.putLong(key, ((Number) any).longValue());
        } else if (any instanceof Integer) {
            editor.putInt(key, ((Number) any).intValue());
        } else if (any instanceof Float) {
            editor.putFloat(key, ((Number) any).floatValue());
        } else if (any instanceof Boolean) {
            editor.putBoolean(key, ((Boolean) any).booleanValue());
        } else {
            LogUtil.INSTANCE.d(TAG, Intrinsics.s("fileName: Group else -> ", any));
        }
        if (commit) {
            editor.commit();
        } else {
            editor.apply();
        }
    }
}
