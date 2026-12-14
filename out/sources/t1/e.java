package t1;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f60190e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f60191f = e.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HandlerThread f60192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f60193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f60194c = new d(new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private net.easyconn.carman.bluetooth.callback.a f60195d;

    class a implements net.easyconn.carman.bluetooth.callback.a {
        a() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void a(BluetoothDevice bluetoothDevice, byte[] bArr) {
            e.this.f60195d.a(bluetoothDevice, bArr);
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void b(int i7) {
            w1.b.a(e.f60191f, "onStartScan() -->>> scanMode: " + i7);
            e.this.f60195d.b(i7);
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void onScanError(String str) {
            w1.b.a(e.f60191f, "onScanError() -->>> msg: " + str);
            e.this.f60195d.onScanError(str);
        }

        @Override // net.easyconn.carman.bluetooth.callback.a
        public void onStopScan() {
            w1.b.a(e.f60191f, "onStopScan() -->>> ");
            e.this.f60195d.onStopScan();
        }
    }

    private class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 1) {
                if (e.this.f60194c.b()) {
                    e.this.f60194c.f();
                }
                e.this.f60194c.e();
            } else if (i7 == 2) {
                if (e.this.f60194c.b()) {
                    e.this.f60194c.f();
                }
                e.this.f60194c.d();
            } else if (i7 == 3 && e.this.f60194c.b()) {
                e.this.f60194c.f();
            }
        }
    }

    public e(net.easyconn.carman.bluetooth.callback.a aVar) {
        this.f60195d = aVar;
        w1.b.a(f60191f, "init ScanHandler isLollipop:" + f60190e);
        if (this.f60192a == null) {
            HandlerThread handlerThread = new HandlerThread("ScanDevices");
            this.f60192a = handlerThread;
            handlerThread.start();
        }
        this.f60193b = new b(this.f60192a.getLooper());
    }

    public void d(boolean z6) {
        if (z6) {
            return;
        }
        h();
    }

    public void e() {
        this.f60193b.removeCallbacksAndMessages(null);
        this.f60194c.a();
    }

    public void f() {
        this.f60193b.removeCallbacksAndMessages(null);
        this.f60193b.sendEmptyMessageDelayed(2, 600L);
    }

    public void g() {
        this.f60193b.removeCallbacksAndMessages(null);
        this.f60193b.sendEmptyMessageDelayed(1, 600L);
    }

    public void h() {
        this.f60193b.removeCallbacksAndMessages(null);
        this.f60193b.sendEmptyMessage(3);
    }
}
