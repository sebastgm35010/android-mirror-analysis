package com.huawei.hms.scankit.p;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.huawei.hms.mlkit.common.ha.HianalyticsLog;
import com.huawei.hms.mlkit.common.ha.HianalyticsLogProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import net.easyconn.carman.wws.R;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0615o extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Context> f44509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f44510b;

    public C0615o(Context context) {
        this.f44509a = new WeakReference<>(context);
    }

    public void a() {
        Handler handler = this.f44510b;
        if (handler != null) {
            Message.obtain(handler, R.interpolator.btn_checkbox_unchecked_mtrl_animation_interpolator_0).sendToTarget();
        }
    }

    public Handler b() {
        return this.f44510b;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f44510b = new a(this.f44509a);
        Looper.loop();
    }

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.o$a */
    private static class a extends Handler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference<Context> f44512b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f44511a = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashMap<String, HianalyticsLog> f44513c = new HashMap<>();

        public a(WeakReference<Context> weakReference) {
            this.f44512b = weakReference;
        }

        private HianalyticsLog a(String str) {
            if (HianalyticsLogProvider.getInstance().sdkForbiddenHiLog(this.f44512b.get())) {
                return null;
            }
            return HianalyticsLogProvider.getInstance().logBegin(this.f44512b.get(), new C0559a(this.f44512b.get()).a()).setModuleName(str).setApiName(str).setApkVersion("2.8.0.300");
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f44511a) {
                int i7 = message.what;
                if (i7 == R.interpolator.btn_checkbox_unchecked_mtrl_animation_interpolator_1) {
                    this.f44513c.put("preview", a((String) message.obj));
                    return;
                }
                if (i7 == R.interpolator.fast_out_slow_in) {
                    a(this.f44513c.get("preview"));
                    this.f44513c.put("preview", null);
                    return;
                }
                if (i7 == R.interpolator.btn_checkbox_unchecked_mtrl_animation_interpolator_1) {
                    this.f44513c.put("picture", a((String) message.obj));
                } else if (i7 == R.interpolator.btn_radio_to_off_mtrl_animation_interpolator_0) {
                    a(this.f44513c.get("picture"));
                    this.f44513c.put("picture", null);
                } else if (i7 == R.interpolator.btn_checkbox_unchecked_mtrl_animation_interpolator_0) {
                    a();
                } else {
                    Log.w("CameraManager", "HiAnalyticsThread::handleMessage unknown message");
                }
            }
        }

        private void a(HianalyticsLog hianalyticsLog) {
            if (hianalyticsLog != null) {
                HianalyticsLogProvider.getInstance().logEnd(hianalyticsLog);
            }
        }

        private void a() {
            this.f44511a = false;
            Looper.myLooper().quit();
        }
    }
}
