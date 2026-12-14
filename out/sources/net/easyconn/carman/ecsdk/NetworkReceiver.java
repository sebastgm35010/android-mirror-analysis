package net.easyconn.carman.ecsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile NetworkReceiver f55208e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConnectivityManager f55211c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f55209a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f55212d = false;

    public interface a {
        boolean a();

        default boolean b() {
            return false;
        }

        default void c(String str, String str2) {
        }
    }

    public static NetworkReceiver a() {
        if (f55208e == null) {
            synchronized (NetworkReceiver.class) {
                try {
                    if (f55208e == null) {
                        f55208e = new NetworkReceiver();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f55208e;
    }

    private ConnectivityManager b() {
        if (this.f55211c == null) {
            this.f55211c = (ConnectivityManager) x.a().getSystemService("connectivity");
        }
        return this.f55211c;
    }

    private void c(String str, String str2) {
        synchronized (this.f55209a) {
            try {
                for (a aVar : this.f55209a) {
                    if (aVar != null) {
                        aVar.c(str, str2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d(boolean z6) {
        synchronized (this.f55209a) {
            try {
                Iterator it = this.f55209a.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    if (aVar != null) {
                        if (z6 ? aVar.a() : aVar.b()) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(a aVar) {
        if (aVar == null || this.f55209a.contains(aVar)) {
            return;
        }
        synchronized (this.f55209a) {
            this.f55209a.add(aVar);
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
                        if (TextUtils.equals(this.f55210b, "NULL")) {
                            L.d("NetworkReceiver", "网络状态改变1: NULL -> " + typeName);
                            this.f55210b = typeName;
                            d(true);
                        } else if (!TextUtils.equals(this.f55210b, typeName)) {
                            L.d("NetworkReceiver", "网络状态改变2: " + this.f55210b + " -> " + typeName);
                            this.f55210b = typeName;
                            c(typeName, typeName);
                        }
                    } else if (!TextUtils.equals(this.f55210b, "NULL")) {
                        L.d("NetworkReceiver", "网络状态改变3: " + this.f55210b + " -> NULL");
                        this.f55210b = "NULL";
                        d(false);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
