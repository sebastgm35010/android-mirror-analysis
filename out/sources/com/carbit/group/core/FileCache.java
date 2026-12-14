package com.carbit.group.core;

import android.app.Application;
import android.content.SharedPreferences;
import com.carbit.group.bean.http.LoginResponse;
import com.google.android.exoplayer2.util.MimeTypes;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.spotify.android.appremote.api.ContentApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J!\u0010\u0004\u001a\u00020\u00032\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\b\bH&J!\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH&¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\nH&J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0013H&J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0015H&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0019H&J\u001a\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH&J!\u0010\u001b\u001a\u00020\u00032\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\b\bH&J\"\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\nH&J!\u0010\u001d\u001a\u00020\u00032\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH&¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H&J\u0012\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0017H&¨\u0006$"}, d2 = {"Lcom/carbit/group/core/FileCache;", "", "clear", "", "commit", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Landroid/content/SharedPreferences$Editor;", "Lkotlin/ExtensionFunctionType;", "contains", "", "keys", "", "", "([Ljava/lang/String;)Z", "getBoolean", "key", ContentApi.ContentType.DEFAULT, "getFloat", "", "getInt", "", "getLoginResponse", "Lcom/carbit/group/bean/http/LoginResponse;", "getLong", "", "getString", "put", "any", "remove", "([Ljava/lang/String;)V", "setApplication", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "setLoginResponse", "response", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface FileCache {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean getBoolean$default(FileCache fileCache, String str, boolean z6, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBoolean");
            }
            if ((i7 & 2) != 0) {
                z6 = false;
            }
            return fileCache.getBoolean(str, z6);
        }

        public static /* synthetic */ float getFloat$default(FileCache fileCache, String str, float f7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFloat");
            }
            if ((i7 & 2) != 0) {
                f7 = 0.0f;
            }
            return fileCache.getFloat(str, f7);
        }

        public static /* synthetic */ int getInt$default(FileCache fileCache, String str, int i7, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInt");
            }
            if ((i8 & 2) != 0) {
                i7 = 0;
            }
            return fileCache.getInt(str, i7);
        }

        public static /* synthetic */ long getLong$default(FileCache fileCache, String str, long j7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLong");
            }
            if ((i7 & 2) != 0) {
                j7 = 0;
            }
            return fileCache.getLong(str, j7);
        }

        public static /* synthetic */ String getString$default(FileCache fileCache, String str, String str2, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
            }
            if ((i7 & 2) != 0) {
                str2 = "";
            }
            return fileCache.getString(str, str2);
        }

        public static /* synthetic */ void put$default(FileCache fileCache, String str, Object obj, boolean z6, int i7, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: put");
            }
            if ((i7 & 4) != 0) {
                z6 = false;
            }
            fileCache.put(str, obj, z6);
        }
    }

    void clear();

    void commit(@NotNull Function1<? super SharedPreferences.Editor, Unit> block);

    boolean contains(@NotNull String... keys);

    boolean getBoolean(@NotNull String key, boolean z6);

    float getFloat(@NotNull String key, float f7);

    int getInt(@NotNull String key, int i7);

    @Nullable
    LoginResponse getLoginResponse();

    long getLong(@NotNull String key, long j7);

    @NotNull
    String getString(@NotNull String key, @NotNull String str);

    void put(@NotNull String key, @NotNull Object any, boolean commit);

    void put(@NotNull Function1<? super SharedPreferences.Editor, Unit> block);

    void remove(@NotNull String... keys);

    void setApplication(@NotNull Application application);

    void setLoginResponse(@Nullable LoginResponse response);
}
