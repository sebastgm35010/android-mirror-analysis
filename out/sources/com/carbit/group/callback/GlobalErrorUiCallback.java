package com.carbit.group.callback;

import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.callback.GlobalErrorUiCallback;
import com.carbit.group.core.UiHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0010¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/carbit/group/callback/GlobalErrorUiCallback;", "Lcom/carbit/group/callback/GlobalErrorCallback;", "()V", "_onGlobalError", "", "error", "Lcom/carbit/group/bean/ErrorResponse;", "_onGlobalError$module_group_sdk_release", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class GlobalErrorUiCallback extends GlobalErrorCallback {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _onGlobalError$lambda-0, reason: not valid java name */
    public static final void m1347_onGlobalError$lambda0(GlobalErrorUiCallback this$0, ErrorResponse error) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(error, "$error");
        this$0.onGlobalError(error);
    }

    @Override // com.carbit.group.callback.GlobalErrorCallback
    public void _onGlobalError$module_group_sdk_release(@NotNull final ErrorResponse error) {
        Intrinsics.j(error, "error");
        UiHandler.INSTANCE.runOnUiThread(new Runnable() { // from class: m.a
            @Override // java.lang.Runnable
            public final void run() {
                GlobalErrorUiCallback.m1347_onGlobalError$lambda0(this.f53346b, error);
            }
        });
    }
}
