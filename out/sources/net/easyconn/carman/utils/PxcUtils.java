package net.easyconn.carman.utils;

import android.app.Application;
import androidx.annotation.NonNull;
import java.net.InetAddress;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class PxcUtils {
    private static boolean pauseConnect = false;

    public static void clearRemoteAddress() {
        SpUtil.remove(net.easyconn.carman.common.base.x.a(), "key_remote_address");
        L.cd("PxcUtils", "clearRemoteAddress: ");
    }

    public static void connectFormerCar() {
        boolean z6;
        Application applicationA = net.easyconn.carman.common.base.x.a();
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
        String string = SpUtil.getString(applicationA, "key_remote_address", "");
        if (string.isEmpty()) {
            L.d("PxcUtils", "connectFormerCar: no former car");
            return;
        }
        try {
            if (net.easyconn.carman.sdk_communication.s.C()) {
                InetAddress byName = InetAddress.getByName(string);
                int i7 = 3;
                while (true) {
                    if (pauseConnect) {
                        L.d("PxcUtils", "connectFormerCar: pause");
                        break;
                    }
                    if (b0VarM.n() || b0VarM.Z()) {
                        L.d("PxcUtils", "connectFormerCar: isConnecting");
                        break;
                    }
                    if (net.easyconn.carman.sdk_communication.s.D().O(byName, 10930, null)) {
                        z6 = true;
                        L.cd("PxcUtils", "connectFormerCar: " + z6 + " inetAddress = " + string);
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e7) {
                        L.e("PxcUtils", "connectFormerCar: " + e7);
                    }
                    int i8 = i7 - 1;
                    if (i7 <= 0) {
                        break;
                    } else {
                        i7 = i8;
                    }
                }
                z6 = false;
                L.cd("PxcUtils", "connectFormerCar: " + z6 + " inetAddress = " + string);
            }
        } catch (Exception e8) {
            L.e("PxcUtils", "connectFormerCar: " + e8.getMessage());
        }
    }

    public static void pauseConnect() {
        pauseConnect = true;
    }

    public static void saveRemoteAddress(InetAddress inetAddress, int i7) {
        if (inetAddress == null || !(i7 == 2 || i7 == 6)) {
            SpUtil.remove(net.easyconn.carman.common.base.x.a(), "key_remote_address");
            L.cd("PxcUtils", "removeRemoteAddress: ");
            return;
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        String hostAddress = inetAddress.getHostAddress() == null ? "" : inetAddress.getHostAddress();
        SpUtil.put(applicationA, "key_remote_address", hostAddress);
        L.cd("PxcUtils", "saveRemoteAddress: " + hostAddress);
    }

    public static void waitSendStopResponse(@NonNull final CountDownLatch countDownLatch) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (!net.easyconn.carman.sdk_communication.h0.k(applicationA).m().n()) {
            L.d("PxcUtils", "waitSendStopResponse: not connecting");
            return;
        }
        net.easyconn.carman.sdk_communication.h0.k(applicationA).m().e(new j4.f0(applicationA) { // from class: net.easyconn.carman.utils.PxcUtils.1
            @Override // net.easyconn.carman.sdk_communication.x0
            public void onError(Throwable th) {
                countDownLatch.countDown();
                super.onError(th);
            }

            @Override // net.easyconn.carman.sdk_communication.x0
            public void onRemove() {
                countDownLatch.countDown();
                super.onRemove();
            }

            @Override // net.easyconn.carman.sdk_communication.x0
            public int onResponse() {
                countDownLatch.countDown();
                return super.onResponse();
            }

            @Override // net.easyconn.carman.sdk_communication.x0
            public void unsupported() {
                countDownLatch.countDown();
                super.unsupported();
            }
        });
        try {
            synchronized (countDownLatch) {
                try {
                    countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException unused) {
        }
    }
}
