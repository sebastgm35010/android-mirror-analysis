package com.carbit.group.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.carbit.group.core.socket.NetworkType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/carbit/group/core/NetworkUtil;", "", "()V", "Companion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NetworkUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u000f"}, d2 = {"Lcom/carbit/group/core/NetworkUtil$Companion;", "", "()V", "appendWebSocketAddress", "", "address", "convertNetworkType", "Lcom/carbit/group/core/socket/NetworkType;", "networkInfo", "Landroid/net/NetworkInfo;", "getNetworkType", "context", "Landroid/content/Context;", "networkAvailable", "", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String appendWebSocketAddress(@NotNull String address) {
            Intrinsics.j(address, "address");
            return m.I(address, "ws", false, 2, null) ? address : Intrinsics.s("ws://", address);
        }

        @NotNull
        public final NetworkType convertNetworkType(@Nullable NetworkInfo networkInfo) {
            if (networkInfo == null || !networkInfo.isAvailable()) {
                return NetworkType.NULL;
            }
            int type = networkInfo.getType();
            if (type != 0) {
                return type != 1 ? NetworkType.NULL : NetworkType.WIFI;
            }
            return NetworkType.MOBILE;
        }

        @NotNull
        public final NetworkType getNetworkType(@NotNull Context context) {
            Intrinsics.j(context, "context");
            Object systemService = context.getApplicationContext().getSystemService("connectivity");
            if (systemService != null) {
                return convertNetworkType(((ConnectivityManager) systemService).getActiveNetworkInfo());
            }
            throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }

        public final boolean networkAvailable(@NotNull Context context) {
            Intrinsics.j(context, "context");
            Object systemService = context.getApplicationContext().getSystemService("connectivity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
        }

        private Companion() {
        }
    }
}
