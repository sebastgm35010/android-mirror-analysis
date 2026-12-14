package com.carbit.group.core;

import android.app.Application;
import android.content.SharedPreferences;
import com.carbit.group.bean.http.LoginResponse;
import com.google.android.exoplayer2.util.MimeTypes;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.spotify.android.appremote.api.ContentApi;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J!\u0010\u0005\u001a\u00020\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0002\b\tH\u0016J!\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J!\u0010\u001c\u001a\u00020\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0002\b\tH\u0016J \u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016J!\u0010\u001f\u001a\u00020\u00042\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0016¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#H\u0016J\u0012\u0010$\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010\u0018H\u0016¨\u0006'"}, d2 = {"Lcom/carbit/group/core/MMKVCache;", "Lcom/carbit/group/core/FileCache;", "()V", "clear", "", "commit", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Landroid/content/SharedPreferences$Editor;", "Lkotlin/ExtensionFunctionType;", "contains", "", "keys", "", "", "([Ljava/lang/String;)Z", "getBoolean", "key", ContentApi.ContentType.DEFAULT, "getFloat", "", "getInt", "", "getLoginResponse", "Lcom/carbit/group/bean/http/LoginResponse;", "getLong", "", "getString", "put", "any", "", "remove", "([Ljava/lang/String;)V", "setApplication", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "setLoginResponse", "response", "Companion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MMKVCache implements FileCache {

    @NotNull
    private static final String FILE_NAME = "Group";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_LOGIN_RESPONSE = "KEY_LOGIN_RESPONSE";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/carbit/group/core/MMKVCache$Companion;", "", "()V", "FILE_NAME", "", "KEY_LOGIN_RESPONSE", "getKEY_LOGIN_RESPONSE", "()Ljava/lang/String;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getKEY_LOGIN_RESPONSE() {
            return MMKVCache.KEY_LOGIN_RESPONSE;
        }

        private Companion() {
        }
    }

    @Override // com.carbit.group.core.FileCache
    public void clear() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public void commit(@NotNull Function1<? super SharedPreferences.Editor, Unit> block) {
        Intrinsics.j(block, "block");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public boolean contains(@NotNull String... keys) {
        Intrinsics.j(keys, "keys");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public boolean getBoolean(@NotNull String key, boolean z6) {
        Intrinsics.j(key, "key");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public float getFloat(@NotNull String key, float f7) {
        Intrinsics.j(key, "key");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public int getInt(@NotNull String key, int i7) {
        Intrinsics.j(key, "key");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    @Nullable
    public LoginResponse getLoginResponse() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public long getLong(@NotNull String key, long j7) {
        Intrinsics.j(key, "key");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    @NotNull
    public String getString(@NotNull String key, @NotNull String str) {
        Intrinsics.j(key, "key");
        Intrinsics.j(str, "default");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public void put(@NotNull Function1<? super SharedPreferences.Editor, Unit> block) {
        Intrinsics.j(block, "block");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public void remove(@NotNull String... keys) {
        Intrinsics.j(keys, "keys");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public void setApplication(@NotNull Application application) {
        Intrinsics.j(application, "application");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public void setLoginResponse(@Nullable LoginResponse response) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.carbit.group.core.FileCache
    public void put(@NotNull String key, @NotNull Object any, boolean commit) {
        Intrinsics.j(key, "key");
        Intrinsics.j(any, "any");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
