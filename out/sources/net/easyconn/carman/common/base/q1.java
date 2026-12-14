package net.easyconn.carman.common.base;

import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.WifiHotspotUtils;

/* JADX INFO: loaded from: classes7.dex */
public class q1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static q1 f54630d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f54633c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54632b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f54631a = SpUtil.getBoolean(x.a(), "KEY_SDP_AP", false);

    class a implements WifiHotspotUtils.StatusCallback {
        a() {
        }

        @Override // net.easyconn.carman.utils.WifiHotspotUtils.StatusCallback
        public void createFailed() {
            q1.this.h(-1);
        }

        @Override // net.easyconn.carman.utils.WifiHotspotUtils.StatusCallback
        public void createSuccess() {
            q1.this.i();
        }

        @Override // net.easyconn.carman.utils.WifiHotspotUtils.StatusCallback
        public void createFailed(int i7) {
            q1.this.h(i7);
        }
    }

    public interface b {
        void a();

        void b();

        void c(int i7);
    }

    private q1() {
        L.d("PhoneApManager", "init: isApType:" + this.f54631a);
    }

    public static q1 c() {
        if (f54630d == null) {
            synchronized (q1.class) {
                try {
                    if (f54630d == null) {
                        f54630d = new q1();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54630d;
    }

    public void a() {
    }

    public void b(int i7, b bVar) {
        this.f54633c = bVar;
        WifiHotspotUtils.setPhoneApFrequency(i7);
        L.d("PhoneApManager", "createPhoneAp: frequency :" + i7);
        WifiHotspotUtils.createHotspot(new a());
    }

    public void d() {
        this.f54632b = true;
    }

    public boolean e() {
        return this.f54631a;
    }

    public boolean f() {
        return this.f54632b;
    }

    public void g() {
        b bVar = this.f54633c;
        if (bVar != null) {
            bVar.a();
            this.f54633c = null;
        }
        if (this.f54632b) {
            SpUtil.put(x.a(), "KEY_SDP_AP", Boolean.valueOf(this.f54631a));
        }
    }

    public void h(int i7) {
        b bVar = this.f54633c;
        if (bVar != null) {
            bVar.c(i7);
            this.f54633c = null;
        }
    }

    public void i() {
        b bVar = this.f54633c;
        if (bVar != null) {
            bVar.b();
        }
    }
}
