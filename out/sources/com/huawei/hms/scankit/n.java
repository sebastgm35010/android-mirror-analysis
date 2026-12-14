package com.huawei.hms.scankit;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import com.huawei.hms.scankit.p.C0591i;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
final class n extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f43944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0591i f43945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<EnumC0549d, Object> f43946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f43947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HandlerC0545a f43948e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f43950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f43951h = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CountDownLatch f43949f = new CountDownLatch(1);

    n(Context context, C0591i c0591i, HandlerC0545a handlerC0545a, Collection<BarcodeFormat> collection, Map<EnumC0549d, ?> map, String str, com.huawei.hms.scankit.aiscan.common.A a7) {
        this.f43944a = context;
        this.f43945b = c0591i;
        this.f43948e = handlerC0545a;
        EnumMap enumMap = new EnumMap(EnumC0549d.class);
        this.f43946c = enumMap;
        if (map != null) {
            enumMap.putAll(map);
        }
        if (collection == null || collection.isEmpty()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            collection = EnumSet.noneOf(BarcodeFormat.class);
            if (defaultSharedPreferences.getBoolean("preferences_decode_1D_product", true)) {
                collection.addAll(j.f43897a);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_1D_industrial", true)) {
                collection.addAll(j.f43898b);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_QR", true)) {
                collection.addAll(j.f43900d);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_Data_Matrix", true)) {
                collection.addAll(j.f43901e);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_Aztec", false)) {
                collection.addAll(j.f43902f);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_PDF417", false)) {
                collection.addAll(j.f43903g);
            }
        }
        enumMap.put(EnumC0549d.f43716b, collection);
        if (str != null) {
            enumMap.put(EnumC0549d.f43720f, str);
        }
        enumMap.put(EnumC0549d.f43722h, a7);
        com.huawei.hms.scankit.util.a.c("DecodeThread", "Hints: " + enumMap);
    }

    public void a(Rect rect) {
        this.f43950g = rect;
    }

    public void b() {
        this.f43944a = null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f43947d = new k(this.f43944a, this.f43945b, this.f43948e, this.f43946c, this.f43950g, this.f43951h);
        this.f43949f.countDown();
        Looper.loop();
    }

    Handler a() {
        try {
            this.f43949f.await();
        } catch (InterruptedException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "InterruptedException");
        }
        return this.f43947d;
    }

    public void a(boolean z6) {
        this.f43951h = z6;
    }
}
