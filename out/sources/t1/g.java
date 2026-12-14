package t1;

import android.bluetooth.BluetoothDevice;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected net.easyconn.carman.bluetooth.callback.a f60204b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f60203a = getClass().getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AtomicBoolean f60205c = new AtomicBoolean(false);

    g(net.easyconn.carman.bluetooth.callback.a aVar) {
        this.f60204b = aVar;
    }

    void a() {
        f();
    }

    boolean b() {
        return this.f60205c.get();
    }

    protected final void c(BluetoothDevice bluetoothDevice, byte[] bArr) {
        this.f60204b.a(bluetoothDevice, bArr);
    }

    protected abstract void d();

    protected abstract void e();

    protected abstract void f();
}
