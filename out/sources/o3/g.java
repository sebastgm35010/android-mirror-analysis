package o3;

import android.bluetooth.BluetoothGattCharacteristic;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BluetoothGattCharacteristic f59099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f59100b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HandlerThread f59105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f59106h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f59101c = ByteBuffer.allocate(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f59102d = 23;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f59103e = 256;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f59104f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f59107i = false;

    public interface a {
        void a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i7, byte[] bArr);
    }

    g(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.f59099a = bluetoothGattCharacteristic;
        HandlerThread handlerThread = new HandlerThread("BleReader-" + bluetoothGattCharacteristic.getUuid());
        this.f59105g = handlerThread;
        handlerThread.start();
        this.f59106h = new Handler(this.f59105g.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(byte[] bArr) {
        g(bArr);
        h();
    }

    private void f(byte b7, byte b8, int i7, byte[] bArr, byte b9, byte b10) {
        if (bArr.length > 0) {
            t3.h.a(String.format("onReceiveCommand() 0x [%s,%s,%s,%s,%s,%s]", t3.f.g(b7), t3.f.g(b8), t3.f.g(i7), t3.f.h(bArr), t3.f.g(b9), t3.f.g(b10)));
        } else {
            t3.h.a(String.format("onReceiveCommand() 0x [%s,%s,%s,%s,%s]", t3.f.g(b7), t3.f.g(b8), t3.f.g(i7), t3.f.g(b9), t3.f.g(b10)));
        }
        if (this.f59100b != null) {
            if (this.f59107i) {
                bArr = t3.c.a(bArr);
            }
            this.f59100b.a(this.f59099a, b8, bArr);
        }
    }

    private void g(byte[] bArr) {
        if (bArr.length > 0 && bArr[0] == 36) {
            this.f59101c.clear();
            t3.h.a("clear cache with new head");
        }
        int iCapacity = this.f59101c.capacity();
        int iPosition = this.f59101c.position();
        if (bArr.length > iCapacity - iPosition) {
            byte[] bArr2 = new byte[iPosition];
            this.f59101c.position(0);
            this.f59101c.get(bArr2, 0, iPosition);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + iPosition);
            this.f59101c = byteBufferAllocate;
            byteBufferAllocate.put(bArr2, 0, iPosition);
        }
        this.f59101c.put(bArr);
    }

    private void h() {
        int iPosition = this.f59101c.position();
        this.f59101c.position(0);
        byte b7 = this.f59101c.get();
        t3.h.b("head:0x" + Integer.toHexString(b7) + ", position:" + iPosition);
        if (b7 == 36) {
            byte b8 = this.f59101c.get();
            int iA = o3.a.a(this.f59101c.get());
            if (iPosition >= iA + 1) {
                int i7 = iA - 4;
                byte[] bArr = new byte[i7];
                if (i7 > 0) {
                    this.f59101c.get(bArr, 0, i7);
                }
                byte b9 = this.f59101c.get();
                byte bE = o3.a.e(b7, b8, iA, bArr);
                if (b9 == bE) {
                    byte b10 = this.f59101c.get();
                    if (b10 == 10) {
                        this.f59101c.compact();
                        this.f59101c.position(0);
                        f(b7, b8, iA, bArr, b9, b10);
                        return;
                    }
                } else {
                    t3.h.b("verify:" + ((int) b9) + ", ver:" + ((int) bE));
                }
            }
        }
        this.f59101c.position(iPosition);
    }

    synchronized List b(o3.a aVar, int i7) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            byte[] bArrD = aVar.d();
            int iMin = i7 != 4 ? Math.min(this.f59103e, this.f59102d) - 3 : Math.min(this.f59103e, this.f59102d) - 12;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrD);
            while (byteBufferWrap.remaining() > 0) {
                int iRemaining = byteBufferWrap.remaining();
                if (iRemaining >= iMin) {
                    iRemaining = iMin;
                }
                byte[] bArr = new byte[iRemaining];
                byteBufferWrap.get(bArr, 0, iRemaining);
                arrayList.add(bArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    synchronized List c(o3.a aVar, int i7) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            byte[] bArrD = aVar.d();
            int i8 = i7 != 4 ? this.f59102d - 3 : this.f59102d - 12;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrD);
            while (byteBufferWrap.remaining() > 0) {
                int iRemaining = byteBufferWrap.remaining();
                if (iRemaining >= i8) {
                    iRemaining = i8;
                }
                byte[] bArr = new byte[iRemaining];
                byteBufferWrap.get(bArr, 0, iRemaining);
                arrayList.add(bArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    synchronized void e(final byte[] bArr) {
        Log.d("ble_protocol", "onReceive : characteristic data " + t3.f.h(bArr));
        if (this.f59104f.get()) {
            return;
        }
        Handler handler = this.f59106h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: o3.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59097b.d(bArr);
                }
            });
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f59099a.getUuid().equals(((g) obj).f59099a.getUuid());
    }

    public int hashCode() {
        return Objects.hash(this.f59099a.getUuid());
    }

    void i() {
        this.f59104f.set(true);
        this.f59101c.clear();
        HandlerThread handlerThread = this.f59105g;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f59105g = null;
        }
        Handler handler = this.f59106h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f59106h = null;
        }
    }

    public void j(int i7) {
        this.f59103e = i7;
        t3.h.a("setBleToJpetLength() length:" + i7);
    }

    void k(a aVar) {
        this.f59100b = aVar;
    }

    void l(int i7) {
        this.f59102d = i7;
        t3.h.a("setMtu() mtu:" + i7);
    }
}
