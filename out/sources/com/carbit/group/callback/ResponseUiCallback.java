package com.carbit.group.callback;

import androidx.exifinterface.media.ExifInterface;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.callback.ResponseUiCallback;
import com.carbit.group.core.UiHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0010¢\u0006\u0002\b\bJ\u0019\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/carbit/group/callback/ResponseUiCallback;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/carbit/group/callback/ResponseCallback;", "()V", "_onFailure", "", "error", "Lcom/carbit/group/bean/ErrorResponse;", "_onFailure$module_group_sdk_release", "_onResponse", "response", "_onResponse$module_group_sdk_release", "(Ljava/lang/Object;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ResponseUiCallback<T> extends ResponseCallback<T> {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onFailure$lambda-1, reason: not valid java name */
    public static final void m1357_onFailure$lambda1(ResponseUiCallback this$0, ErrorResponse error) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(error, "$error");
        this$0.onFailure(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onResponse$lambda-0, reason: not valid java name */
    public static final void m1358_onResponse$lambda0(ResponseUiCallback this$0, Object obj) {
        Intrinsics.j(this$0, "this$0");
        this$0.onResponse(obj);
    }

    @Override // com.carbit.group.callback.ResponseCallback
    public void _onFailure$module_group_sdk_release(@NotNull final ErrorResponse error) {
        Intrinsics.j(error, "error");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.l
            @Override // java.lang.Runnable
            public final void run() {
                ResponseUiCallback.m1357_onFailure$lambda1(this.f53368b, error);
            }
        });
    }

    @Override // com.carbit.group.callback.ResponseCallback
    public void _onResponse$module_group_sdk_release(@Nullable final T response) {
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.k
            @Override // java.lang.Runnable
            public final void run() {
                ResponseUiCallback.m1358_onResponse$lambda0(this.f53366b, response);
            }
        });
    }
}
