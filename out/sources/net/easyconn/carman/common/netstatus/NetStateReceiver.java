package net.easyconn.carman.common.netstatus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import j2.a;
import java.util.ArrayList;
import net.easyconn.carman.utils.NetUtils;

/* JADX INFO: loaded from: classes7.dex */
public class NetStateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f55056a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static NetUtils.NetType f55057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ArrayList f55058c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static BroadcastReceiver f55059d;

    private boolean a() {
        return f55056a;
    }

    private void b() {
        if (f55058c.isEmpty()) {
            return;
        }
        int size = f55058c.size();
        for (int i7 = 0; i7 < size; i7++) {
            a aVar = (a) f55058c.get(i7);
            if (aVar != null) {
                if (a()) {
                    aVar.a(f55057b);
                } else {
                    aVar.b();
                }
            }
        }
    }

    public static void c(a aVar) {
        if (f55058c == null) {
            f55058c = new ArrayList();
        }
        f55058c.add(aVar);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        f55059d = this;
        String action = intent.getAction();
        if (action.equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE") || action.equalsIgnoreCase("com.github.obsessive.library.net.conn.CONNECTIVITY_CHANGE")) {
            if (NetUtils.isMobileConnected(context)) {
                f55056a = true;
                f55057b = NetUtils.getAPNType(context);
            } else {
                f55056a = false;
            }
            b();
        }
    }
}
