package com.carbit.group.callback;

import androidx.exifinterface.media.ExifInterface;
import com.carbit.group.bean.ErrorResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0010¢\u0006\u0002\b\bJ\u0019\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0017\u0010\u000e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/carbit/group/callback/ResponseCallback;", ExifInterface.GPS_DIRECTION_TRUE, "", "()V", "_onFailure", "", "error", "Lcom/carbit/group/bean/ErrorResponse;", "_onFailure$module_group_sdk_release", "_onResponse", "response", "_onResponse$module_group_sdk_release", "(Ljava/lang/Object;)V", "onFailure", "onResponse", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ResponseCallback<T> {
    public void _onFailure$module_group_sdk_release(@NotNull ErrorResponse error) {
        Intrinsics.j(error, "error");
        onFailure(error);
    }

    public void _onResponse$module_group_sdk_release(@Nullable T response) {
        onResponse(response);
    }

    public abstract void onFailure(@NotNull ErrorResponse error);

    public abstract void onResponse(@Nullable T response);
}
