package com.mapbox.common;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.io.IOException;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class Reachability implements ReachabilityInterface {
    private final ConnectivityManager connectivityManager;
    private final Context context;
    private final String hostname;
    private final ReachabilityOfflineSwitchObserver offlineObserver;
    public int peer;
    public final String TAG = "MapboxReachability";
    public int timeoutInMs = 200;
    private final Map<Long, ReachabilityChanged> listeners = new ConcurrentHashMap();
    private NetworkStatus currentStatus = NetworkStatus.NOT_REACHABLE;
    private boolean networkConnected = true;

    private class ReachabilityOfflineSwitchObserver implements OfflineSwitchObserver {
        private ReachabilityOfflineSwitchObserver() {
        }

        @Override // com.mapbox.common.OfflineSwitchObserver
        public synchronized void statusChanged(final boolean z6) {
            new Handler(Reachability.this.context.getMainLooper()).post(new Runnable() { // from class: com.mapbox.common.Reachability.ReachabilityOfflineSwitchObserver.1
                @Override // java.lang.Runnable
                public synchronized void run() {
                    Reachability.this.networkConnected = z6;
                    Reachability.this.onNetworkChanged();
                }
            });
        }
    }

    public Reachability(@NonNull String str) {
        Context context = MapboxSDKCommon.INSTANCE.getContext();
        this.context = context;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.connectivityManager = connectivityManager;
        if (connectivityManager == null) {
            throw new AssertionError("This Android platform doesn't have Connectivity Service");
        }
        this.hostname = str;
        context.registerReceiver(new ConnectionChangeReceiver(this), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            Logger.i("MapboxReachability", "Application permission for ACCESS_NETWORK_STATE granted");
        } else {
            Logger.w("MapboxReachability", "Couldn't get application permission for ACCESS_NETWORK_STATE");
        }
        ReachabilityOfflineSwitchObserver reachabilityOfflineSwitchObserver = new ReachabilityOfflineSwitchObserver();
        this.offlineObserver = reachabilityOfflineSwitchObserver;
        OfflineSwitch.getInstance().registerObserver(reachabilityOfflineSwitchObserver);
        onNetworkChanged();
    }

    public static ReachabilityInterface createPlatformReachability(@Nullable String str) {
        return new Reachability(str);
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized long addListener(@NonNull ReachabilityChanged reachabilityChanged) {
        long newId;
        newId = IdGenerator.getNewId();
        this.listeners.put(Long.valueOf(newId), reachabilityChanged);
        reachabilityChanged.run(this.currentStatus);
        return newId;
    }

    @Override // com.mapbox.common.ReachabilityInterface
    @NonNull
    public synchronized NetworkStatus currentNetworkStatus() {
        return this.currentStatus;
    }

    protected void finalize() {
        OfflineSwitch.getInstance().unregisterObserver(this.offlineObserver);
        try {
            super.finalize();
        } catch (Throwable th) {
            Logger.e("MapboxReachability", th.toString());
        }
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized boolean isReachable() {
        boolean z6 = false;
        if (!this.networkConnected) {
            return false;
        }
        if (this.hostname.isEmpty()) {
            if (ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                return false;
            }
            NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                z6 = true;
            }
            return z6;
        }
        try {
            return InetAddress.getByName(this.hostname).isReachable(this.timeoutInMs);
        } catch (IOException e7) {
            Logger.w("MapboxReachability", "Network error. " + e7.getMessage());
            return false;
        } catch (IllegalArgumentException e8) {
            Logger.w("MapboxReachability", "Bad timeout. " + e8.getMessage());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[Catch: all -> 0x001b, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0012, B:12:0x001d, B:14:0x0025, B:22:0x0035, B:28:0x0052, B:30:0x0056, B:31:0x0060, B:33:0x0066, B:23:0x003a, B:24:0x003f, B:25:0x0044, B:26:0x0049, B:27:0x004e), top: B:39:0x0001 }] */
    public synchronized void onNetworkChanged() {
        NetworkStatus networkStatus = this.currentStatus;
        if (!this.networkConnected) {
            this.currentStatus = NetworkStatus.NOT_REACHABLE;
        } else {
            if (ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") == -1) {
                Logger.w("MapboxReachability", "Unable to get application permission for ACCESS_NETWORK_STATE");
                return;
            }
            NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    this.currentStatus = NetworkStatus.REACHABLE_VIA_WWAN;
                } else if (type == 1) {
                    this.currentStatus = NetworkStatus.REACHABLE_VIA_WI_FI;
                } else if (type == 5) {
                    this.currentStatus = NetworkStatus.REACHABLE_VIA_WWAN;
                } else if (type != 9) {
                    this.currentStatus = NetworkStatus.NOT_REACHABLE;
                } else {
                    this.currentStatus = NetworkStatus.REACHABLE_VIA_ETHERNET;
                }
            } else {
                this.currentStatus = NetworkStatus.NOT_REACHABLE;
            }
        }
        if (networkStatus != this.currentStatus) {
            Iterator<Map.Entry<Long, ReachabilityChanged>> it = this.listeners.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().run(this.currentStatus);
            }
        }
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public boolean removeListener(long j7) {
        try {
            this.listeners.remove(Long.valueOf(j7));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.mapbox.common.ReachabilityInterface
    @Deprecated
    public synchronized void start() {
    }

    @Override // com.mapbox.common.ReachabilityInterface
    @Deprecated
    public synchronized void stop() {
    }
}
