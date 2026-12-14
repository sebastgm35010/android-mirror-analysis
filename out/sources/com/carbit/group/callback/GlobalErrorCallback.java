package com.carbit.group.callback;

import com.carbit.group.bean.ErrorResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0010¢\u0006\u0002\b\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\n"}, d2 = {"Lcom/carbit/group/callback/GlobalErrorCallback;", "", "()V", "_onGlobalError", "", "error", "Lcom/carbit/group/bean/ErrorResponse;", "_onGlobalError$module_group_sdk_release", "onGlobalError", "Companion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class GlobalErrorCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<Integer> GLOBAL_ERROR_CODE_LIST = e.e(1015);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/carbit/group/callback/GlobalErrorCallback$Companion;", "", "()V", "GLOBAL_ERROR_CODE_LIST", "", "", "getGLOBAL_ERROR_CODE_LIST", "()Ljava/util/List;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<Integer> getGLOBAL_ERROR_CODE_LIST() {
            return GlobalErrorCallback.GLOBAL_ERROR_CODE_LIST;
        }

        private Companion() {
        }
    }

    public void _onGlobalError$module_group_sdk_release(@NotNull ErrorResponse error) {
        Intrinsics.j(error, "error");
        onGlobalError(error);
    }

    public abstract void onGlobalError(@NotNull ErrorResponse error);
}
