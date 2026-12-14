package net.easyconn.carman;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile NetworkReceiver f53709e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConnectivityManager f53712c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f53710a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53713d = false;

    public static NetworkReceiver a() {
        if (f53709e == null) {
            synchronized (NetworkReceiver.class) {
                try {
                    if (f53709e == null) {
                        f53709e = new NetworkReceiver();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f53709e;
    }

    private ConnectivityManager b() {
        if (this.f53712c == null) {
            this.f53712c = (ConnectivityManager) net.easyconn.carman.common.base.x.a().getSystemService("connectivity");
        }
        return this.f53712c;
    }

    private void c(boolean z6) {
        synchronized (this.f53710a) {
            try {
                Iterator it = this.f53710a.iterator();
                while (it.hasNext()) {
                    com.google.android.libraries.navigation.internal.zi.q.a(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void d(Context context) {
        try {
            if (!this.f53713d) {
                this.f53713d = true;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                if (Build.VERSION.SDK_INT >= 26) {
                    context.getApplicationContext().registerReceiver(f53709e, intentFilter, 2);
                } else {
                    context.getApplicationContext().registerReceiver(f53709e, intentFilter);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void e(Context context) {
        if (this.f53713d) {
            context.getApplicationContext().unregisterReceiver(f53709e);
            this.f53713d = false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (b() == null) {
            return;
        }
        synchronized (NetworkReceiver.class) {
            try {
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action) && "android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    NetworkInfo activeNetworkInfo = b().getActiveNetworkInfo();
                    if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                        String typeName = activeNetworkInfo.getTypeName();
                        if (TextUtils.equals(this.f53711b, "NULL")) {
                            L.d("NetworkReceiver", "网络状态改变: NULL -> " + typeName);
                            this.f53711b = typeName;
                            c(true);
                        } else if (!TextUtils.equals(this.f53711b, typeName)) {
                            L.d("NetworkReceiver", "网络状态改变: " + this.f53711b + " -> " + typeName);
                            this.f53711b = typeName;
                        }
                    } else if (!TextUtils.equals(this.f53711b, "NULL")) {
                        L.d("NetworkReceiver", "网络状态改变: " + this.f53711b + " -> NULL");
                        this.f53711b = "NULL";
                        c(false);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
