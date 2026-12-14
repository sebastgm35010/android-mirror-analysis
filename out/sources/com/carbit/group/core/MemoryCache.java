package com.carbit.group.core;

import android.app.Application;
import com.carbit.group.bean.http.LoginResponse;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/carbit/group/core/MemoryCache;", "", "()V", "mFileCache", "Lcom/carbit/group/core/FileCache;", "mLoginResponse", "Lcom/carbit/group/bean/http/LoginResponse;", "getLoginResponse", "setApplication", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "setLoginResponse", "response", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MemoryCache {
    private FileCache mFileCache;

    @Nullable
    private LoginResponse mLoginResponse;

    @Nullable
    public final LoginResponse getLoginResponse() {
        if (this.mLoginResponse == null) {
            FileCache fileCache = this.mFileCache;
            if (fileCache == null) {
                Intrinsics.B("mFileCache");
                fileCache = null;
            }
            this.mLoginResponse = fileCache.getLoginResponse();
        }
        return this.mLoginResponse;
    }

    public final void setApplication(@NotNull Application application) {
        Intrinsics.j(application, "application");
        SpCache spCache = new SpCache();
        this.mFileCache = spCache;
        spCache.setApplication(application);
    }

    public final void setLoginResponse(@Nullable LoginResponse response) {
        this.mLoginResponse = response;
        FileCache fileCache = this.mFileCache;
        if (fileCache == null) {
            Intrinsics.B("mFileCache");
            fileCache = null;
        }
        fileCache.setLoginResponse(response);
    }
}
