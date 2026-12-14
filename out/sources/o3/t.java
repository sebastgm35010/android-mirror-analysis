package o3;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.os.Build;
import android.util.Log;
import com.mapbox.search.result.SearchAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BluetoothDevice f59174a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s3.a f59179f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BluetoothGatt f59184k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f59175b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f59176c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f59177d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f59178e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f59180g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f59181h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f59182i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f59183j = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f59185l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f59186m = 25;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f59187n = 20;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BluetoothGattCharacteristic f59188b;

        a(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            this.f59188b = bluetoothGattCharacteristic;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.this.o(this.f59188b);
        }
    }

    public void a() {
        this.f59175b.clear();
        this.f59176c.clear();
        Iterator it = this.f59181h.values().iterator();
        while (it.hasNext()) {
            ((Thread) it.next()).interrupt();
        }
        this.f59181h.clear();
        this.f59183j.clear();
        this.f59180g.clear();
        this.f59184k = null;
        this.f59174a = null;
        this.f59185l = 1;
    }

    public boolean b() {
        return this.f59177d.get();
    }

    public void c(BluetoothGattCharacteristic bluetoothGattCharacteristic, o3.a aVar, g gVar) {
        if (this.f59174a == null) {
            t3.h.b("putCommand return; because connectedDevice null");
            return;
        }
        if (this.f59185l == 2) {
            t3.h.b("putCommand allowPass fail ");
            return;
        }
        if (aVar == null) {
            t3.h.b("putCommand command == null ");
            return;
        }
        aVar.c();
        String strA = t3.f.a(aVar.d());
        List listB = gVar.b(aVar, bluetoothGattCharacteristic.getWriteType());
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.f59175b.get(bluetoothGattCharacteristic);
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            try {
                linkedBlockingQueue.add((byte[]) it.next());
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        t3.h.a("putCommand command:" + strA + ", uuid:" + bluetoothGattCharacteristic.getUuid() + ", id:" + bluetoothGattCharacteristic.getInstanceId() + ", isWaitingWriteFinish: " + this.f59177d.get());
    }

    public void d(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, g gVar) {
        if (this.f59174a == null) {
            t3.h.b("putVirtualCommand2 return; because connectedDevice null");
            return;
        }
        if (this.f59185l == 2) {
            t3.h.b("putVirtualCommand2 allowPass fail ");
            return;
        }
        if (bArr == null) {
            t3.h.b("putVirtualCommand2 data == null ");
            return;
        }
        List listB = t3.e.b(bArr, this.f59186m);
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.f59175b.get(bluetoothGattCharacteristic);
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            Iterator it2 = gVar.c(d.k((byte[]) it.next()), bluetoothGattCharacteristic.getWriteType()).iterator();
            while (it2.hasNext()) {
                try {
                    linkedBlockingQueue.add((byte[]) it2.next());
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        }
        t3.h.a("putVirtualCommand2 command:, uuid:" + bluetoothGattCharacteristic.getUuid() + ", id:" + bluetoothGattCharacteristic.getInstanceId() + ", isWaitingWriteFinish: " + this.f59177d.get());
    }

    public void e(boolean z6) {
        this.f59185l = z6 ? 1 : 2;
    }

    public void f(s3.a aVar) {
        this.f59179f = aVar;
    }

    public void g(int i7) {
        t3.h.a("setBleToJpetLength:" + i7);
        this.f59186m = i7;
    }

    public void h(BluetoothGatt bluetoothGatt) {
        this.f59184k = bluetoothGatt;
    }

    public void i(BluetoothDevice bluetoothDevice) {
        this.f59174a = bluetoothDevice;
    }

    public void j(boolean z6) {
        this.f59178e.set(z6);
    }

    public void k(boolean z6) {
        this.f59177d.set(z6);
    }

    public void l(int i7) {
        this.f59187n = i7;
    }

    public void m(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.f59183j.get(bluetoothGattCharacteristic) == null) {
            t3.h.b("mLocks.get(characteristic) == null");
            return;
        }
        if (this.f59180g.get(bluetoothGattCharacteristic) == null) {
            t3.h.b("mConditions.get(characteristic) == null");
            return;
        }
        ((Lock) this.f59183j.get(bluetoothGattCharacteristic)).lock();
        try {
            ((Condition) this.f59180g.get(bluetoothGattCharacteristic)).signalAll();
        } finally {
            ((Lock) this.f59183j.get(bluetoothGattCharacteristic)).unlock();
        }
    }

    public void n(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.f59182i.get(bluetoothGattCharacteristic) != null) {
            return;
        }
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f59183j.put(bluetoothGattCharacteristic, reentrantLock);
        this.f59180g.put(bluetoothGattCharacteristic, reentrantLock.newCondition());
        this.f59175b.put(bluetoothGattCharacteristic, new LinkedBlockingQueue());
        this.f59182i.put(bluetoothGattCharacteristic, Boolean.TRUE);
        Thread thread = new Thread(new a(bluetoothGattCharacteristic));
        this.f59181h.put(bluetoothGattCharacteristic, thread);
        thread.start();
    }

    /* JADX WARN: Code duplicated, block: B:73:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0026 A[SYNTHETIC] */
    public void o(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.f59174a == null) {
            t3.h.b("write return; because connectedDevice null");
            return;
        }
        if (this.f59184k == null) {
            t3.h.b("write return; because gatt null");
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.f59175b.get(bluetoothGattCharacteristic);
        Boolean bool = (Boolean) this.f59182i.get(bluetoothGattCharacteristic);
        while (bool.booleanValue()) {
            try {
                byte[] bArr = (byte[]) linkedBlockingQueue.poll(100L, TimeUnit.MILLISECONDS);
                if (this.f59184k == null) {
                    t3.h.b("write return; because gatt null");
                    return;
                }
                if (this.f59183j.get(bluetoothGattCharacteristic) == null) {
                    t3.h.b("mLocks.get(characteristic) == null");
                } else if (bArr == null) {
                    Log.e("ble_protocol", "bytes == null");
                } else if (this.f59180g.get(bluetoothGattCharacteristic) == null) {
                    t3.h.b("mConditions.get(characteristic) == null");
                } else {
                    ((Lock) this.f59183j.get(bluetoothGattCharacteristic)).lock();
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 33) {
                        t3.h.a("writeCharacteristic with " + i7 + SearchAddress.SEPARATOR + this.f59184k.writeCharacteristic(bluetoothGattCharacteristic, bArr, bluetoothGattCharacteristic.getWriteType()));
                    } else {
                        bluetoothGattCharacteristic.setValue(bArr);
                        t3.h.a("writeCharacteristic = " + this.f59184k.writeCharacteristic(bluetoothGattCharacteristic));
                    }
                    String strA = t3.f.a(bArr);
                    StringBuilder sb = new StringBuilder();
                    sb.append("verifyLoopSend write data = ");
                    sb.append(strA);
                    sb.append("isCallback:");
                    sb.append(bArr.length < Math.min(this.f59187n, this.f59186m));
                    sb.append("   bytes:");
                    sb.append(bArr.length);
                    Log.d("ble_protocol", sb.toString());
                    try {
                        try {
                            ((Condition) this.f59180g.get(bluetoothGattCharacteristic)).await(3L, TimeUnit.SECONDS);
                            if (this.f59183j.get(bluetoothGattCharacteristic) != null) {
                                ((Lock) this.f59183j.get(bluetoothGattCharacteristic)).unlock();
                            }
                        } catch (InterruptedException e7) {
                            t3.h.b("InterruptedException" + e7.getMessage());
                            if (this.f59183j.get(bluetoothGattCharacteristic) != null) {
                            }
                            if (strA.contains("24,64,")) {
                                byte b7 = bArr[3];
                                Log.d("ble_protocol", "verifyLoopSend fourthElement = " + ((int) b7));
                                if (this.f59179f == null) {
                                }
                            }
                        }
                        if (strA.contains("24,64,")) {
                            byte b8 = bArr[3];
                            Log.d("ble_protocol", "verifyLoopSend fourthElement = " + ((int) b8));
                            if (this.f59179f == null && Math.abs((int) b8) > 80) {
                                t3.h.a("queue is null");
                                this.f59179f.a();
                            }
                        }
                    } catch (Throwable th) {
                        if (this.f59183j.get(bluetoothGattCharacteristic) != null) {
                            ((Lock) this.f59183j.get(bluetoothGattCharacteristic)).unlock();
                        }
                        throw th;
                    }
                }
            } catch (InterruptedException e8) {
                t3.h.b("InterruptedException" + e8.getMessage());
            }
        }
    }
}
