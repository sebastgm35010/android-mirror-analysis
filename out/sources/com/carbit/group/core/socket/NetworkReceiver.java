package com.carbit.group.core.socket;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;
import com.carbit.group.core.LogUtil;
import com.carbit.group.core.NetworkUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\u0010\u001a\u00020\fJ\u0006\u0010\u0011\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/carbit/group/core/socket/NetworkReceiver;", "Landroid/content/BroadcastReceiver;", "context", "Landroid/content/Context;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/carbit/group/core/socket/NetworkReceiver$INetworkChangedListener;", "(Landroid/content/Context;Lcom/carbit/group/core/socket/NetworkReceiver$INetworkChangedListener;)V", "getContext", "()Landroid/content/Context;", "getListener", "()Lcom/carbit/group/core/socket/NetworkReceiver$INetworkChangedListener;", "onReceive", "", "intent", "Landroid/content/Intent;", "printExtra", "register", "unRegister", "Companion", "INetworkChangedListener", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NetworkReceiver extends BroadcastReceiver {

    @NotNull
    private static final String TAG = "NetworkReceiver";

    @NotNull
    private final Context context;

    @NotNull
    private final INetworkChangedListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/carbit/group/core/socket/NetworkReceiver$INetworkChangedListener;", "", "onNetworkChanged", "", "type", "Lcom/carbit/group/core/socket/NetworkType;", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface INetworkChangedListener {
        void onNetworkChanged(@NotNull NetworkType type);
    }

    public NetworkReceiver(@NotNull Context context, @NotNull INetworkChangedListener listener) {
        Intrinsics.j(context, "context");
        Intrinsics.j(listener, "listener");
        this.context = context;
        this.listener = listener;
    }

    private final void printExtra(Intent intent) {
        LogUtil.Companion companion = LogUtil.INSTANCE;
        companion.w(TAG, Intrinsics.s("action:", intent.getAction()));
        if (intent.getExtras() != null) {
            Bundle extras = intent.getExtras();
            Intrinsics.g(extras);
            Set<String> setKeySet = extras.keySet();
            if (setKeySet != null && setKeySet.size() > 0) {
                for (String str : setKeySet) {
                    LogUtil.Companion companion2 = LogUtil.INSTANCE;
                    StringBuilder sb = new StringBuilder();
                    sb.append("key:");
                    sb.append((Object) str);
                    sb.append(", value:");
                    Bundle extras2 = intent.getExtras();
                    Intrinsics.g(extras2);
                    sb.append(extras2.get(str));
                    companion2.v(TAG, sb.toString());
                }
                return;
            }
        }
        companion.w(TAG, "extras null");
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final INetworkChangedListener getListener() {
        return this.listener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        if (intent == null) {
            return;
        }
        printExtra(intent);
        if (Intrinsics.e("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
            Object systemService = getContext().getSystemService("connectivity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            getListener().onNetworkChanged(NetworkUtil.INSTANCE.convertNetworkType(((ConnectivityManager) systemService).getActiveNetworkInfo()));
        }
    }

    public final void register() {
        Context context = this.context;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        Unit unit = Unit.f48771a;
        context.registerReceiver(this, intentFilter);
    }

    public final void unRegister() {
        this.context.unregisterReceiver(this);
    }
}
