package r3;

import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    void b(HashMap map);

    void h(q3.b bVar);

    void i(HashMap map);

    void onBleHandShakeResponse(String str, boolean z6);

    void onReceiveConsumeOilHistory(String str);

    void onReceiveCreateVirtualView(String str);

    void onReceiveDestroyVirtualView();

    void onReceiveEcBtpNotifyCarNetInfo(String str);

    void onReceiveLocation();

    void onReceiveNaviHud(boolean z6, int i7, int i8);

    void onReceiveQueryAltitude();

    void onReceiveQueryGps();

    void onReceiveQueryTime();

    void onReceiveQueryWeather();

    void onReceiveQueryWeatherNew();

    void onReceiveSyncTime();

    void onReceiveVanReportSupportMode();

    void verifyResult(boolean z6, String str);

    default void a() {
    }

    default void c() {
    }

    default void d() {
    }

    default void e() {
    }

    default void f() {
    }

    default void g() {
    }

    default void onReceiveCallConfig(boolean z6) {
    }
}
