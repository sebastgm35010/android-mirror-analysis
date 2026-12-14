package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.lang.reflect.Method;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import no.nordicsemi.android.ble.data.Data;

/* JADX INFO: loaded from: classes8.dex */
abstract class BleManagerHandler extends v0 {
    private d1 A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothDevice f58681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BluetoothGatt f58682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private no.nordicsemi.android.ble.b f58683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f58684e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Deque f58686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f58687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f58688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f58689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f58690k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f58692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f58693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f58694o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f58695p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f58696q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f58699t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Map f58702w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private k0 f58703x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private u0 f58704y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f58680a = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Deque f58685f = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f58691l = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f58697r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f58698s = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f58700u = 23;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f58701v = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final HashMap f58705z = new HashMap();
    private final BroadcastReceiver B = new a();
    private final BroadcastReceiver C = new b();
    private final BluetoothGattCallback D = new AnonymousClass3();

    /* JADX INFO: renamed from: no.nordicsemi.android.ble.BleManagerHandler$3, reason: invalid class name */
    class AnonymousClass3 extends BluetoothGattCallback {
        AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(BluetoothGatt bluetoothGatt, x5.b bVar) {
            bVar.d(bluetoothGatt.getDevice());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(int i7, BluetoothGatt bluetoothGatt) {
            if (i7 != BleManagerHandler.this.f58691l || !BleManagerHandler.this.f58692m || BleManagerHandler.this.f58687h || BleManagerHandler.this.f58689j || bluetoothGatt.getDevice().getBondState() == 11) {
                return;
            }
            BleManagerHandler.this.f58689j = true;
            BleManagerHandler.this.u1(2, "Discovering services...");
            BleManagerHandler.this.u1(3, "gatt.discoverServices()");
            bluetoothGatt.discoverServices();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(BluetoothGatt bluetoothGatt) {
            BleManagerHandler.this.F0(bluetoothGatt.getDevice(), BleManagerHandler.this.f58703x);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(BluetoothGatt bluetoothGatt) {
            BleManagerHandler.this.F0(bluetoothGatt.getDevice(), BleManagerHandler.this.f58703x);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0070  */
        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            boolean z6;
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (BleManagerHandler.this.g1(bluetoothGattCharacteristic)) {
                if (Build.VERSION.SDK_INT <= 30) {
                    BleManagerHandler.this.u1(4, "Service Changed indication received");
                    BleManagerHandler.this.f58694o = true;
                    BleManagerHandler.this.K1();
                    BleManagerHandler.this.F1();
                    BleManagerHandler.this.f58685f.clear();
                    BleManagerHandler.this.f58686g = null;
                    BleManagerHandler.this.f58689j = true;
                    BleManagerHandler.this.u1(2, "Discovering Services...");
                    BleManagerHandler.this.u1(3, "gatt.discoverServices()");
                    bluetoothGatt.discoverServices();
                    return;
                }
                return;
            }
            BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(no.nordicsemi.android.ble.b.f58714t);
            if (descriptor != null && descriptor.getValue() != null && descriptor.getValue().length == 2) {
                z6 = descriptor.getValue()[0] == 1;
            }
            String strC = y5.a.c(value);
            if (z6) {
                BleManagerHandler.this.u1(4, "Notification received from " + bluetoothGattCharacteristic.getUuid() + ", value: " + strC);
                BleManagerHandler.this.A1(bluetoothGatt, bluetoothGattCharacteristic);
            } else {
                BleManagerHandler.this.u1(4, "Indication received from " + bluetoothGattCharacteristic.getUuid() + ", value: " + strC);
                BleManagerHandler.this.z1(bluetoothGatt, bluetoothGattCharacteristic);
            }
            if (BleManagerHandler.this.A != null && BleManagerHandler.this.a1(bluetoothGattCharacteristic)) {
                BleManagerHandler.this.A.e(bluetoothGatt.getDevice(), value);
            }
            d1 d1Var = (d1) BleManagerHandler.this.f58705z.get(bluetoothGattCharacteristic);
            if (d1Var != null && d1Var.d(value)) {
                d1Var.e(bluetoothGatt.getDevice(), value);
            }
            BleManagerHandler.k0(BleManagerHandler.this);
            if (BleManagerHandler.this.q0()) {
                BleManagerHandler.this.w1(true);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i7) {
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (i7 == 0) {
                BleManagerHandler.this.u1(4, "Read Response received from " + bluetoothGattCharacteristic.getUuid() + ", value: " + y5.a.c(value));
                BleManagerHandler.this.B1(bluetoothGatt, bluetoothGattCharacteristic);
                if (BleManagerHandler.this.f58704y instanceof p0) {
                    p0 p0Var = (p0) BleManagerHandler.this.f58704y;
                    boolean zD = p0Var.D(value);
                    if (zD) {
                        p0Var.E(bluetoothGatt.getDevice(), value);
                    }
                    if (!zD || p0Var.B()) {
                        BleManagerHandler.this.t0(p0Var);
                    } else {
                        p0Var.w(bluetoothGatt.getDevice());
                    }
                }
            } else {
                if (i7 == 5 || i7 == 8 || i7 == 137) {
                    BleManagerHandler.this.u1(5, "Authentication required (" + i7 + ")");
                    if (bluetoothGatt.getDevice().getBondState() != 10) {
                        Log.w("BleManager", "Phone has lost bonding information");
                        BleManagerHandler.this.N1(new a0(bluetoothGatt, i7));
                        return;
                    }
                    return;
                }
                Log.e("BleManager", "onCharacteristicRead error " + i7);
                if (BleManagerHandler.this.f58704y instanceof p0) {
                    BleManagerHandler.this.f58704y.t(bluetoothGatt.getDevice(), i7);
                }
                BleManagerHandler.l0(BleManagerHandler.this, null);
                BleManagerHandler.this.H1(bluetoothGatt.getDevice(), "Error on reading characteristic", i7);
            }
            BleManagerHandler.this.q0();
            BleManagerHandler.this.w1(true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i7) {
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (i7 == 0) {
                BleManagerHandler.this.u1(4, "Data written to " + bluetoothGattCharacteristic.getUuid() + ", value: " + y5.a.c(value));
                BleManagerHandler.this.C1(bluetoothGatt, bluetoothGattCharacteristic);
                if (BleManagerHandler.this.f58704y instanceof g1) {
                    g1 g1Var = (g1) BleManagerHandler.this.f58704y;
                    if (!g1Var.H(bluetoothGatt.getDevice(), value)) {
                        BleManagerHandler.Y(BleManagerHandler.this);
                    }
                    if (g1Var.E()) {
                        BleManagerHandler.this.t0(g1Var);
                    } else {
                        g1Var.w(bluetoothGatt.getDevice());
                    }
                }
            } else {
                if (i7 == 5 || i7 == 8 || i7 == 137) {
                    BleManagerHandler.this.u1(5, "Authentication required (" + i7 + ")");
                    if (bluetoothGatt.getDevice().getBondState() != 10) {
                        Log.w("BleManager", "Phone has lost bonding information");
                        BleManagerHandler.this.N1(new a0(bluetoothGatt, i7));
                        return;
                    }
                    return;
                }
                Log.e("BleManager", "onCharacteristicWrite error " + i7);
                if (BleManagerHandler.this.f58704y instanceof g1) {
                    BleManagerHandler.this.f58704y.t(bluetoothGatt.getDevice(), i7);
                    BleManagerHandler.Y(BleManagerHandler.this);
                }
                BleManagerHandler.l0(BleManagerHandler.this, null);
                BleManagerHandler.this.H1(bluetoothGatt.getDevice(), "Error on writing characteristic", i7);
            }
            BleManagerHandler.this.q0();
            BleManagerHandler.this.w1(true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onConnectionStateChange(final BluetoothGatt bluetoothGatt, int i7, int i8) {
            BleManagerHandler.this.u1(3, "[Callback] Connection state changed with status: " + i7 + " and new state: " + i8 + " (" + y5.a.f(i8) + ")");
            int iV1 = 4;
            if (i7 == 0 && i8 == 2) {
                if (BleManagerHandler.this.f58681b == null) {
                    Log.e("BleManager", "Device received notification after disconnection.");
                    BleManagerHandler.this.u1(3, "gatt.close()");
                    try {
                        bluetoothGatt.close();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                BleManagerHandler.this.u1(4, "Connected to " + bluetoothGatt.getDevice().getAddress());
                BleManagerHandler.this.f58692m = true;
                BleManagerHandler.this.f58690k = 0L;
                BleManagerHandler.this.f58697r = 2;
                BleManagerHandler.this.N1(new c0(bluetoothGatt));
                BleManagerHandler.this.O1(new f() { // from class: no.nordicsemi.android.ble.d0
                    @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                    public final void a(x5.b bVar) {
                        BleManagerHandler.AnonymousClass3.e(bluetoothGatt, bVar);
                    }
                });
                if (BleManagerHandler.this.f58689j) {
                    return;
                }
                int iN = BleManagerHandler.this.f58683d.n(bluetoothGatt.getDevice().getBondState() == 12);
                if (iN > 0) {
                    BleManagerHandler.this.u1(3, "wait(" + iN + ")");
                }
                final int iK = BleManagerHandler.K(BleManagerHandler.this);
                BleManagerHandler.this.postDelayed(new Runnable() { // from class: no.nordicsemi.android.ble.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58738b.f(iK, bluetoothGatt);
                    }
                }, iN);
                return;
            }
            if (i8 == 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                boolean z6 = BleManagerHandler.this.f58690k > 0;
                boolean z7 = z6 && jElapsedRealtime > BleManagerHandler.this.f58690k + SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
                if (i7 != 0) {
                    BleManagerHandler.this.u1(5, "Error: (0x" + Integer.toHexString(i7) + "): " + w5.a.b(i7));
                }
                if (i7 != 0 && z6 && !z7 && BleManagerHandler.this.f58703x != null && BleManagerHandler.this.f58703x.B()) {
                    int iE = BleManagerHandler.this.f58703x.E();
                    if (iE > 0) {
                        BleManagerHandler.this.u1(3, "wait(" + iE + ")");
                    }
                    BleManagerHandler.this.postDelayed(new Runnable() { // from class: no.nordicsemi.android.ble.f0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f58746b.g(bluetoothGatt);
                        }
                    }, iE);
                    return;
                }
                if (BleManagerHandler.this.f58703x != null && BleManagerHandler.this.f58703x.I() && BleManagerHandler.this.f58696q && bluetoothGatt.getDevice().getBondState() == 12) {
                    BleManagerHandler.this.u1(3, "autoConnect = false called failed; retrying with autoConnect = true");
                    BleManagerHandler.this.post(new Runnable() { // from class: no.nordicsemi.android.ble.g0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f58751b.h(bluetoothGatt);
                        }
                    });
                    return;
                }
                BleManagerHandler.this.f58694o = true;
                BleManagerHandler.this.f58685f.clear();
                BleManagerHandler.this.f58686g = null;
                BleManagerHandler.this.f58693n = false;
                boolean z8 = BleManagerHandler.this.f58692m;
                boolean z9 = BleManagerHandler.this.f58688i;
                BleManagerHandler bleManagerHandler = BleManagerHandler.this;
                BluetoothDevice device = bluetoothGatt.getDevice();
                if (z7) {
                    iV1 = 10;
                } else if (!z9) {
                    iV1 = BleManagerHandler.this.v1(i7);
                }
                bleManagerHandler.x1(device, iV1);
                int i9 = -1;
                if (BleManagerHandler.this.f58704y != null && BleManagerHandler.this.f58704y.f58826d != u0.a.DISCONNECT && BleManagerHandler.this.f58704y.f58826d != u0.a.REMOVE_BOND) {
                    BleManagerHandler.this.f58704y.t(bluetoothGatt.getDevice(), i7 == 0 ? -1 : i7);
                    BleManagerHandler.this.f58704y = null;
                }
                BleManagerHandler.k0(BleManagerHandler.this);
                if (BleManagerHandler.this.f58703x != null) {
                    if (z9) {
                        i9 = -2;
                    } else if (i7 != 0) {
                        i9 = (i7 == 133 && z7) ? -5 : i7;
                    }
                    BleManagerHandler.this.f58703x.t(bluetoothGatt.getDevice(), i9);
                    BleManagerHandler.this.f58703x = null;
                }
                BleManagerHandler.this.f58694o = false;
                if (z8 && BleManagerHandler.this.f58696q) {
                    BleManagerHandler.this.F0(bluetoothGatt.getDevice(), null);
                } else {
                    BleManagerHandler.this.f58696q = false;
                    BleManagerHandler.this.w1(false);
                }
                if (z8 || i7 == 0) {
                    return;
                }
            } else if (i7 != 0) {
                BleManagerHandler.this.u1(6, "Error (0x" + Integer.toHexString(i7) + "): " + w5.a.b(i7));
            }
            BleManagerHandler.this.N1(new a0(bluetoothGatt, i7));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i7) {
            byte[] value = bluetoothGattDescriptor.getValue();
            if (i7 == 0) {
                BleManagerHandler.this.u1(4, "Read Response received from descr. " + bluetoothGattDescriptor.getUuid() + ", value: " + y5.a.c(value));
                BleManagerHandler.this.D1(bluetoothGatt, bluetoothGattDescriptor);
                if (BleManagerHandler.this.f58704y instanceof p0) {
                    p0 p0Var = (p0) BleManagerHandler.this.f58704y;
                    p0Var.E(bluetoothGatt.getDevice(), value);
                    if (p0Var.B()) {
                        BleManagerHandler.this.t0(p0Var);
                    } else {
                        p0Var.w(bluetoothGatt.getDevice());
                    }
                }
            } else {
                if (i7 == 5 || i7 == 8 || i7 == 137) {
                    BleManagerHandler.this.u1(5, "Authentication required (" + i7 + ")");
                    if (bluetoothGatt.getDevice().getBondState() != 10) {
                        Log.w("BleManager", "Phone has lost bonding information");
                        BleManagerHandler.this.N1(new a0(bluetoothGatt, i7));
                        return;
                    }
                    return;
                }
                Log.e("BleManager", "onDescriptorRead error " + i7);
                if (BleManagerHandler.this.f58704y instanceof p0) {
                    BleManagerHandler.this.f58704y.t(bluetoothGatt.getDevice(), i7);
                }
                BleManagerHandler.l0(BleManagerHandler.this, null);
                BleManagerHandler.this.H1(bluetoothGatt.getDevice(), "Error on reading descriptor", i7);
            }
            BleManagerHandler.this.q0();
            BleManagerHandler.this.w1(true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i7) {
            byte[] value = bluetoothGattDescriptor.getValue();
            if (i7 == 0) {
                BleManagerHandler.this.u1(4, "Data written to descr. " + bluetoothGattDescriptor.getUuid() + ", value: " + y5.a.c(value));
                if (BleManagerHandler.this.f1(bluetoothGattDescriptor)) {
                    BleManagerHandler.this.u1(4, "Service Changed notifications enabled");
                } else if (!BleManagerHandler.this.b1(bluetoothGattDescriptor)) {
                    BleManagerHandler.this.E1(bluetoothGatt, bluetoothGattDescriptor);
                } else if (value != null && value.length == 2 && value[1] == 0) {
                    byte b7 = value[0];
                    if (b7 == 0) {
                        BleManagerHandler.this.u1(4, "Notifications and indications disabled");
                    } else if (b7 == 1) {
                        BleManagerHandler.this.u1(4, "Notifications enabled");
                    } else if (b7 == 2) {
                        BleManagerHandler.this.u1(4, "Indications enabled");
                    }
                    BleManagerHandler.this.E1(bluetoothGatt, bluetoothGattDescriptor);
                }
                if (BleManagerHandler.this.f58704y instanceof g1) {
                    g1 g1Var = (g1) BleManagerHandler.this.f58704y;
                    if (!g1Var.H(bluetoothGatt.getDevice(), value)) {
                        BleManagerHandler.Y(BleManagerHandler.this);
                    }
                    if (g1Var.E()) {
                        BleManagerHandler.this.t0(g1Var);
                    } else {
                        g1Var.w(bluetoothGatt.getDevice());
                    }
                }
            } else {
                if (i7 == 5 || i7 == 8 || i7 == 137) {
                    BleManagerHandler.this.u1(5, "Authentication required (" + i7 + ")");
                    if (bluetoothGatt.getDevice().getBondState() != 10) {
                        Log.w("BleManager", "Phone has lost bonding information");
                        BleManagerHandler.this.N1(new a0(bluetoothGatt, i7));
                        return;
                    }
                    return;
                }
                Log.e("BleManager", "onDescriptorWrite error " + i7);
                if (BleManagerHandler.this.f58704y instanceof g1) {
                    BleManagerHandler.this.f58704y.t(bluetoothGatt.getDevice(), i7);
                    BleManagerHandler.Y(BleManagerHandler.this);
                }
                BleManagerHandler.l0(BleManagerHandler.this, null);
                BleManagerHandler.this.H1(bluetoothGatt.getDevice(), "Error on writing descriptor", i7);
            }
            BleManagerHandler.this.q0();
            BleManagerHandler.this.w1(true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i7, int i8) {
            if (i8 == 0) {
                BleManagerHandler.this.u1(4, "MTU changed to: " + i7);
                BleManagerHandler.this.f58700u = i7;
                BleManagerHandler.this.J1(bluetoothGatt, i7);
                if (BleManagerHandler.this.f58704y instanceof n0) {
                    ((n0) BleManagerHandler.this.f58704y).D(bluetoothGatt.getDevice(), i7);
                    BleManagerHandler.this.f58704y.w(bluetoothGatt.getDevice());
                }
            } else {
                Log.e("BleManager", "onMtuChanged error: " + i8 + ", mtu: " + i7);
                if (BleManagerHandler.this.f58704y instanceof n0) {
                    BleManagerHandler.this.f58704y.t(bluetoothGatt.getDevice(), i8);
                    BleManagerHandler.l0(BleManagerHandler.this, null);
                }
                BleManagerHandler.this.H1(bluetoothGatt.getDevice(), "Error on mtu request", i8);
            }
            BleManagerHandler.this.q0();
            if (BleManagerHandler.this.f58687h) {
                BleManagerHandler.this.w1(true);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onPhyRead(BluetoothGatt bluetoothGatt, int i7, int i8, int i9) {
            if (i9 == 0) {
                BleManagerHandler.this.u1(4, "PHY read (TX: " + y5.a.e(i7) + ", RX: " + y5.a.e(i8) + ")");
                u0 unused = BleManagerHandler.this.f58704y;
            } else {
                BleManagerHandler.this.u1(5, "PHY read failed with status " + i9);
                u0 unused2 = BleManagerHandler.this.f58704y;
                BleManagerHandler.l0(BleManagerHandler.this, null);
                BleManagerHandler.this.N1(new a0(bluetoothGatt, i9));
            }
            BleManagerHandler.this.q0();
            BleManagerHandler.this.w1(true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onPhyUpdate(BluetoothGatt bluetoothGatt, int i7, int i8, int i9) {
            if (i9 == 0) {
                BleManagerHandler.this.u1(4, "PHY updated (TX: " + y5.a.e(i7) + ", RX: " + y5.a.e(i8) + ")");
                u0 unused = BleManagerHandler.this.f58704y;
            } else {
                BleManagerHandler.this.u1(5, "PHY updated failed with status " + i9);
                u0 unused2 = BleManagerHandler.this.f58704y;
                BleManagerHandler.this.N1(new a0(bluetoothGatt, i9));
            }
            if (BleManagerHandler.this.q0()) {
                BleManagerHandler.this.w1(true);
            } else {
                u0 unused3 = BleManagerHandler.this.f58704y;
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i7, int i8) {
            if (i8 == 0) {
                BleManagerHandler.this.u1(4, "Remote RSSI received: " + i7 + " dBm");
                u0 unused = BleManagerHandler.this.f58704y;
            } else {
                BleManagerHandler.this.u1(5, "Reading remote RSSI failed with status " + i8);
                u0 unused2 = BleManagerHandler.this.f58704y;
                BleManagerHandler.l0(BleManagerHandler.this, null);
                BleManagerHandler.this.N1(new a0(bluetoothGatt, i8));
            }
            BleManagerHandler.this.q0();
            BleManagerHandler.this.w1(true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i7) {
            boolean z6 = BleManagerHandler.this.f58704y.f58826d == u0.a.EXECUTE_RELIABLE_WRITE;
            BleManagerHandler.this.f58699t = false;
            if (i7 != 0) {
                Log.e("BleManager", "onReliableWriteCompleted execute " + z6 + ", error " + i7);
                BleManagerHandler.this.f58704y.t(bluetoothGatt.getDevice(), i7);
                BleManagerHandler.this.H1(bluetoothGatt.getDevice(), "Error on Execute Reliable Write", i7);
            } else {
                if (!z6) {
                    BleManagerHandler.this.u1(5, "Reliable Write aborted");
                    BleManagerHandler.this.f58704y.w(bluetoothGatt.getDevice());
                    BleManagerHandler.Y(BleManagerHandler.this);
                    bluetoothGatt.getDevice();
                    throw null;
                }
                BleManagerHandler.this.u1(4, "Reliable Write executed");
                BleManagerHandler.this.f58704y.w(bluetoothGatt.getDevice());
            }
            BleManagerHandler.this.q0();
            BleManagerHandler.this.w1(true);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @Keep
        public final void onServiceChanged(@NonNull BluetoothGatt bluetoothGatt) {
            BleManagerHandler.this.u1(4, "Service changed, invalidating services");
            BleManagerHandler.this.f58694o = true;
            BleManagerHandler.this.K1();
            BleManagerHandler.this.F1();
            BleManagerHandler.this.f58685f.clear();
            BleManagerHandler.this.f58686g = null;
            BleManagerHandler.this.f58689j = true;
            BleManagerHandler.this.f58687h = false;
            BleManagerHandler.this.u1(2, "Discovering Services...");
            BleManagerHandler.this.u1(3, "gatt.discoverServices()");
            BleManagerHandler.this.f58682c.discoverServices();
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public final void onServicesDiscovered(final BluetoothGatt bluetoothGatt, int i7) {
            if (BleManagerHandler.this.f58689j) {
                BleManagerHandler.this.f58689j = false;
                if (i7 != 0) {
                    Log.e("BleManager", "onServicesDiscovered error " + i7);
                    BleManagerHandler.this.H1(bluetoothGatt.getDevice(), "Error on discovering services", i7);
                    if (BleManagerHandler.this.f58703x != null) {
                        BleManagerHandler.this.f58703x.t(bluetoothGatt.getDevice(), -4);
                        BleManagerHandler.this.f58703x = null;
                    }
                    BleManagerHandler.this.J0(-1);
                    return;
                }
                BleManagerHandler.this.u1(4, "Services discovered");
                BleManagerHandler.this.f58687h = true;
                if (!BleManagerHandler.this.e1(bluetoothGatt)) {
                    BleManagerHandler.this.u1(5, "Device is not supported");
                    BleManagerHandler.this.f58688i = true;
                    BleManagerHandler.this.N1(new c0(bluetoothGatt));
                    BleManagerHandler.this.J0(4);
                    return;
                }
                BleManagerHandler.this.u1(2, "Primary service found");
                BleManagerHandler.this.f58688i = false;
                final boolean zD1 = BleManagerHandler.this.d1(bluetoothGatt);
                if (zD1) {
                    BleManagerHandler.this.u1(2, "Secondary service found");
                }
                BleManagerHandler.this.N1(new e() { // from class: no.nordicsemi.android.ble.b0
                });
                BleManagerHandler.S(BleManagerHandler.this);
                BleManagerHandler.this.f58694o = true;
                BleManagerHandler bleManagerHandler = BleManagerHandler.this;
                bleManagerHandler.f58686g = bleManagerHandler.B0(bluetoothGatt);
                boolean z6 = BleManagerHandler.this.f58686g != null;
                if (z6) {
                    for (u0 u0Var : BleManagerHandler.this.f58686g) {
                        u0Var.y(BleManagerHandler.this);
                        u0Var.f58833k = true;
                    }
                }
                if (BleManagerHandler.this.f58686g == null) {
                    BleManagerHandler.this.f58686g = new LinkedBlockingDeque();
                }
                int i8 = Build.VERSION.SDK_INT;
                if (i8 == 26 || i8 == 27 || i8 == 28) {
                    BleManagerHandler.this.t0(u0.o().y(BleManagerHandler.this));
                    BleManagerHandler.this.f58694o = true;
                }
                if (z6) {
                    BleManagerHandler.this.f58683d.s();
                    BleManagerHandler.this.f58683d.getClass();
                }
                BleManagerHandler.this.C0();
                BleManagerHandler.this.w1(true);
            }
        }
    }

    class a extends BroadcastReceiver {
        a() {
        }

        private String a(int i7) {
            switch (i7) {
                case 10:
                    return "OFF";
                case 11:
                    return "TURNING ON";
                case 12:
                    return "ON";
                case 13:
                    return "TURNING OFF";
                default:
                    return "UNKNOWN (" + i7 + ")";
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 10);
            int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", 10);
            BleManagerHandler.this.u1(3, "[Broadcast] Action received: android.bluetooth.adapter.action.STATE_CHANGED, state changed to " + a(intExtra));
            if (intExtra == 10 || intExtra == 13) {
                if (intExtra2 == 13 || intExtra2 == 10) {
                    BleManagerHandler.this.r0();
                    return;
                }
                BleManagerHandler.this.f58694o = true;
                BleManagerHandler.this.f58685f.clear();
                BleManagerHandler.this.f58686g = null;
                BluetoothDevice bluetoothDevice = BleManagerHandler.this.f58681b;
                if (bluetoothDevice != null) {
                    if (BleManagerHandler.this.f58704y != null && BleManagerHandler.this.f58704y.f58826d != u0.a.DISCONNECT) {
                        BleManagerHandler.this.f58704y.t(bluetoothDevice, -100);
                        BleManagerHandler.this.f58704y = null;
                    }
                    BleManagerHandler.k0(BleManagerHandler.this);
                    if (BleManagerHandler.this.f58703x != null) {
                        BleManagerHandler.this.f58703x.t(bluetoothDevice, -100);
                        BleManagerHandler.this.f58703x = null;
                    }
                }
                BleManagerHandler.this.f58695p = true;
                BleManagerHandler.this.f58694o = false;
                if (bluetoothDevice != null) {
                    BleManagerHandler.this.x1(bluetoothDevice, 1);
                }
            }
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h() {
            BleManagerHandler.this.f58689j = true;
            BleManagerHandler.this.u1(2, "Discovering services...");
            BleManagerHandler.this.u1(3, "gatt.discoverServices()");
            BleManagerHandler.this.f58682c.discoverServices();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            final BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", -1);
            if (BleManagerHandler.this.f58681b == null || bluetoothDevice == null || !bluetoothDevice.getAddress().equals(BleManagerHandler.this.f58681b.getAddress())) {
                return;
            }
            BleManagerHandler.this.u1(3, "[Broadcast] Action received: android.bluetooth.device.action.BOND_STATE_CHANGED, bond state changed to: " + y5.a.a(intExtra) + " (" + intExtra + ")");
            switch (intExtra) {
                case 10:
                    if (intExtra2 == 11) {
                        BleManagerHandler.this.N1(new p(bluetoothDevice));
                        BleManagerHandler.this.M1(new d() { // from class: no.nordicsemi.android.ble.w
                            @Override // no.nordicsemi.android.ble.BleManagerHandler.d
                            public final void a(x5.a aVar) {
                                aVar.a(bluetoothDevice);
                            }
                        });
                        BleManagerHandler.this.u1(5, "Bonding failed");
                        if (BleManagerHandler.this.f58704y != null) {
                            BleManagerHandler.this.f58704y.t(bluetoothDevice, -4);
                            BleManagerHandler.this.f58704y = null;
                        }
                    } else if (intExtra2 == 12) {
                        if (BleManagerHandler.this.f58704y != null && BleManagerHandler.this.f58704y.f58826d == u0.a.REMOVE_BOND) {
                            BleManagerHandler.this.u1(4, "Bond information removed");
                            BleManagerHandler.this.f58704y.w(bluetoothDevice);
                            BleManagerHandler.this.f58704y = null;
                        }
                        BleManagerHandler.this.r0();
                    }
                    break;
                case 11:
                    BleManagerHandler.this.N1(new p(bluetoothDevice));
                    BleManagerHandler.this.M1(new d() { // from class: no.nordicsemi.android.ble.x
                        @Override // no.nordicsemi.android.ble.BleManagerHandler.d
                        public final void a(x5.a aVar) {
                            aVar.b(bluetoothDevice);
                        }
                    });
                    return;
                case 12:
                    BleManagerHandler.this.u1(4, "Device bonded");
                    BleManagerHandler.this.N1(new p(bluetoothDevice));
                    BleManagerHandler.this.M1(new d() { // from class: no.nordicsemi.android.ble.y
                        @Override // no.nordicsemi.android.ble.BleManagerHandler.d
                        public final void a(x5.a aVar) {
                            aVar.c(bluetoothDevice);
                        }
                    });
                    if (BleManagerHandler.this.f58704y != null && BleManagerHandler.this.f58704y.f58826d == u0.a.CREATE_BOND) {
                        BleManagerHandler.this.f58704y.w(bluetoothDevice);
                        BleManagerHandler.this.f58704y = null;
                    } else if (!BleManagerHandler.this.f58687h && !BleManagerHandler.this.f58689j) {
                        BleManagerHandler.this.post(new Runnable() { // from class: no.nordicsemi.android.ble.z
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f58841b.h();
                            }
                        });
                        return;
                    } else {
                        if (Build.VERSION.SDK_INT >= 26 || BleManagerHandler.this.f58704y == null) {
                            return;
                        }
                        BleManagerHandler bleManagerHandler = BleManagerHandler.this;
                        bleManagerHandler.t0(bleManagerHandler.f58704y);
                    }
                    break;
            }
            BleManagerHandler.this.w1(true);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f58709a;

        static {
            int[] iArr = new int[u0.a.values().length];
            f58709a = iArr;
            try {
                iArr[u0.a.NOTIFY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58709a[u0.a.INDICATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58709a[u0.a.WAIT_FOR_NOTIFICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58709a[u0.a.WAIT_FOR_INDICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58709a[u0.a.WAIT_FOR_READ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f58709a[u0.a.WAIT_FOR_WRITE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f58709a[u0.a.CONNECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f58709a[u0.a.DISCONNECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f58709a[u0.a.ENSURE_BOND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f58709a[u0.a.CREATE_BOND.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f58709a[u0.a.REMOVE_BOND.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f58709a[u0.a.SET.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f58709a[u0.a.READ.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f58709a[u0.a.WRITE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f58709a[u0.a.READ_DESCRIPTOR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f58709a[u0.a.WRITE_DESCRIPTOR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f58709a[u0.a.SET_VALUE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f58709a[u0.a.SET_DESCRIPTOR_VALUE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f58709a[u0.a.BEGIN_RELIABLE_WRITE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f58709a[u0.a.EXECUTE_RELIABLE_WRITE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f58709a[u0.a.ABORT_RELIABLE_WRITE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f58709a[u0.a.ENABLE_NOTIFICATIONS.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f58709a[u0.a.ENABLE_INDICATIONS.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f58709a[u0.a.DISABLE_NOTIFICATIONS.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f58709a[u0.a.DISABLE_INDICATIONS.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f58709a[u0.a.READ_BATTERY_LEVEL.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f58709a[u0.a.ENABLE_BATTERY_LEVEL_NOTIFICATIONS.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f58709a[u0.a.DISABLE_BATTERY_LEVEL_NOTIFICATIONS.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f58709a[u0.a.ENABLE_SERVICE_CHANGED_INDICATIONS.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f58709a[u0.a.REQUEST_MTU.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f58709a[u0.a.REQUEST_CONNECTION_PRIORITY.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f58709a[u0.a.SET_PREFERRED_PHY.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f58709a[u0.a.READ_PHY.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f58709a[u0.a.READ_RSSI.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f58709a[u0.a.REFRESH_CACHE.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f58709a[u0.a.SLEEP.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface d {
        void a(x5.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface e {
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f {
        void a(x5.b bVar);
    }

    BleManagerHandler() {
    }

    private boolean D0() {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m || !this.f58699t) {
            return false;
        }
        u1(2, "Aborting reliable write...");
        u1(3, "gatt.abortReliableWrite()");
        bluetoothGatt.abortReliableWrite();
        return true;
    }

    private boolean E0() {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m) {
            return false;
        }
        if (this.f58699t) {
            return true;
        }
        u1(2, "Beginning reliable write...");
        u1(3, "gatt.beginReliableWrite()");
        boolean zBeginReliableWrite = bluetoothGatt.beginReliableWrite();
        this.f58699t = zBeginReliableWrite;
        return zBeginReliableWrite;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F0(final BluetoothDevice bluetoothDevice, k0 k0Var) {
        boolean zIsEnabled = BluetoothAdapter.getDefaultAdapter().isEnabled();
        if (this.f58692m || !zIsEnabled) {
            BluetoothDevice bluetoothDevice2 = this.f58681b;
            if (zIsEnabled && bluetoothDevice2 != null && bluetoothDevice2.equals(bluetoothDevice)) {
                this.f58703x.w(bluetoothDevice);
            } else {
                k0 k0Var2 = this.f58703x;
                if (k0Var2 != null) {
                    k0Var2.t(bluetoothDevice, zIsEnabled ? -4 : -100);
                }
            }
            this.f58703x = null;
            w1(true);
            return true;
        }
        Context contextL = this.f58683d.l();
        synchronized (this.f58680a) {
            if (this.f58682c != null) {
                if (this.f58696q) {
                    this.f58696q = false;
                    this.f58690k = 0L;
                    this.f58697r = 1;
                    u1(2, "Connecting...");
                    N1(new p(bluetoothDevice));
                    O1(new f() { // from class: no.nordicsemi.android.ble.g
                        @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                        public final void a(x5.b bVar) {
                            bVar.e(bluetoothDevice);
                        }
                    });
                    u1(3, "gatt.connect()");
                    this.f58682c.connect();
                    return true;
                }
                u1(3, "gatt.close()");
                try {
                    this.f58682c.close();
                } catch (Throwable unused) {
                }
                this.f58682c = null;
                try {
                    u1(3, "wait(200)");
                    Thread.sleep(200L);
                } catch (InterruptedException unused2) {
                }
            } else if (k0Var != null) {
                contextL.registerReceiver(this.B, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
                contextL.registerReceiver(this.C, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
            }
            if (k0Var == null) {
                return false;
            }
            boolean zI = k0Var.I();
            this.f58695p = !zI;
            if (zI) {
                this.f58696q = true;
            }
            this.f58681b = bluetoothDevice;
            u1(2, k0Var.F() ? "Connecting..." : "Retrying...");
            this.f58697r = 1;
            N1(new p(bluetoothDevice));
            O1(new f() { // from class: no.nordicsemi.android.ble.h
                @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                public final void a(x5.b bVar) {
                    bVar.e(bluetoothDevice);
                }
            });
            this.f58690k = SystemClock.elapsedRealtime();
            int i7 = Build.VERSION.SDK_INT;
            if (i7 > 26) {
                int iD = k0Var.D();
                u1(3, "gatt = device.connectGatt(autoConnect = false, TRANSPORT_LE, " + y5.a.d(iD) + ")");
                this.f58682c = bluetoothDevice.connectGatt(contextL, false, this.D, 2, iD, this.f58684e);
            } else if (i7 == 26) {
                int iD2 = k0Var.D();
                u1(3, "gatt = device.connectGatt(autoConnect = false, TRANSPORT_LE, " + y5.a.d(iD2) + ")");
                this.f58682c = bluetoothDevice.connectGatt(contextL, false, this.D, 2, iD2);
            } else {
                u1(3, "gatt = device.connectGatt(autoConnect = false, TRANSPORT_LE)");
                this.f58682c = bluetoothDevice.connectGatt(contextL, false, this.D, 2);
            }
            return true;
        }
    }

    private boolean G0(boolean z6) {
        BluetoothDevice bluetoothDevice = this.f58681b;
        if (bluetoothDevice == null) {
            return false;
        }
        if (z6) {
            u1(2, "Ensuring bonding...");
        } else {
            u1(2, "Starting bonding...");
        }
        if (!z6 && bluetoothDevice.getBondState() == 12) {
            u1(5, "Bond information present on client, skipping bonding");
            this.f58704y.w(bluetoothDevice);
            w1(true);
            return true;
        }
        boolean zS0 = s0(bluetoothDevice);
        if (!z6 || zS0) {
            return zS0;
        }
        u0 u0VarY = u0.f().y(this);
        u0 u0Var = this.f58704y;
        u0VarY.f58830h = u0Var.f58830h;
        u0Var.getClass();
        this.f58704y.getClass();
        u0 u0Var2 = this.f58704y;
        u0VarY.f58832j = u0Var2.f58832j;
        u0Var2.getClass();
        u0 u0Var3 = this.f58704y;
        u0Var3.f58830h = null;
        u0Var3.getClass();
        this.f58704y.getClass();
        u0 u0Var4 = this.f58704y;
        u0Var4.f58832j = null;
        u0Var4.getClass();
        t0(u0VarY);
        t0(u0.x().y(this));
        w1(true);
        return true;
    }

    private boolean H0(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return I0(bluetoothGattCharacteristic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1(final BluetoothDevice bluetoothDevice, final String str, final int i7) {
        u1(6, "Error (0x" + Integer.toHexString(i7) + "): " + w5.a.a(i7));
        N1(new e() { // from class: no.nordicsemi.android.ble.o
        });
    }

    private boolean I0(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGattDescriptor bluetoothGattDescriptorX0;
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null || !this.f58692m || (bluetoothGattDescriptorX0 = x0(bluetoothGattCharacteristic, 48)) == null) {
            return false;
        }
        u1(3, "gatt.setCharacteristicNotification(" + bluetoothGattCharacteristic.getUuid() + ", false)");
        bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, false);
        bluetoothGattDescriptorX0.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
        u1(2, "Disabling notifications and indications for " + bluetoothGattCharacteristic.getUuid());
        u1(3, "gatt.writeDescriptor(" + no.nordicsemi.android.ble.b.f58714t + ", value=0x00-00)");
        return Z0(bluetoothGattDescriptorX0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J0(final int i7) {
        this.f58695p = true;
        this.f58696q = false;
        this.f58693n = false;
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt != null) {
            boolean z6 = this.f58692m;
            this.f58697r = 3;
            u1(2, z6 ? "Disconnecting..." : "Cancelling connection...");
            final BluetoothDevice device = bluetoothGatt.getDevice();
            if (z6) {
                N1(new p(device));
                O1(new f() { // from class: no.nordicsemi.android.ble.v
                    @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                    public final void a(x5.b bVar) {
                        bVar.f(device);
                    }
                });
            }
            u1(3, "gatt.disconnect()");
            bluetoothGatt.disconnect();
            if (z6) {
                return true;
            }
            this.f58697r = 0;
            u1(4, "Disconnected");
            r0();
            N1(new p(device));
            O1(new f() { // from class: no.nordicsemi.android.ble.f
                @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                public final void a(x5.b bVar) {
                    bVar.b(device, i7);
                }
            });
        }
        u0 u0Var = this.f58704y;
        if (u0Var != null && u0Var.f58826d == u0.a.DISCONNECT) {
            BluetoothDevice device2 = this.f58681b;
            if (device2 == null && bluetoothGatt == null) {
                u0Var.u();
            } else {
                if (device2 == null) {
                    device2 = bluetoothGatt.getDevice();
                }
                u0Var.w(device2);
            }
        }
        w1(true);
        return true;
    }

    static /* synthetic */ int K(BleManagerHandler bleManagerHandler) {
        int i7 = bleManagerHandler.f58691l + 1;
        bleManagerHandler.f58691l = i7;
        return i7;
    }

    private boolean K0(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGattDescriptor bluetoothGattDescriptorX0;
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null || !this.f58692m || (bluetoothGattDescriptorX0 = x0(bluetoothGattCharacteristic, 32)) == null) {
            return false;
        }
        u1(3, "gatt.setCharacteristicNotification(" + bluetoothGattCharacteristic.getUuid() + ", true)");
        bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true);
        bluetoothGattDescriptorX0.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
        u1(2, "Enabling indications for " + bluetoothGattCharacteristic.getUuid());
        u1(3, "gatt.writeDescriptor(" + no.nordicsemi.android.ble.b.f58714t + ", value=0x02-00)");
        return Z0(bluetoothGattDescriptorX0);
    }

    private boolean L0(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGattDescriptor bluetoothGattDescriptorX0;
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null || !this.f58692m || (bluetoothGattDescriptorX0 = x0(bluetoothGattCharacteristic, 16)) == null) {
            return false;
        }
        u1(3, "gatt.setCharacteristicNotification(" + bluetoothGattCharacteristic.getUuid() + ", true)");
        bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true);
        bluetoothGattDescriptorX0.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
        u1(2, "Enabling notifications for " + bluetoothGattCharacteristic.getUuid());
        u1(3, "gatt.writeDescriptor(" + no.nordicsemi.android.ble.b.f58714t + ", value=0x01-00)");
        return Z0(bluetoothGattDescriptorX0);
    }

    private boolean M0() {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m || !this.f58699t) {
            return false;
        }
        u1(2, "Executing reliable write...");
        u1(3, "gatt.executeReliableWrite()");
        return bluetoothGatt.executeReliableWrite();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M1(final d dVar) {
        final x5.a aVar = this.f58683d.f58721q;
        if (aVar != null) {
            post(new Runnable() { // from class: no.nordicsemi.android.ble.m
                @Override // java.lang.Runnable
                public final void run() {
                    dVar.a(aVar);
                }
            });
        }
    }

    private boolean N0() {
        BluetoothGattService service;
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m || (service = bluetoothGatt.getService(no.nordicsemi.android.ble.b.f58715u)) == null) {
            return false;
        }
        return O0(service.getCharacteristic(no.nordicsemi.android.ble.b.f58716v));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N1(e eVar) {
        this.f58683d.getClass();
    }

    private boolean O0(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null || !this.f58692m || (bluetoothGattCharacteristic.getProperties() & 2) == 0) {
            return false;
        }
        u1(2, "Reading characteristic " + bluetoothGattCharacteristic.getUuid());
        u1(3, "gatt.readCharacteristic(" + bluetoothGattCharacteristic.getUuid() + ")");
        return bluetoothGatt.readCharacteristic(bluetoothGattCharacteristic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O1(final f fVar) {
        final x5.b bVar = this.f58683d.f58722r;
        if (bVar != null) {
            post(new Runnable() { // from class: no.nordicsemi.android.ble.i
                @Override // java.lang.Runnable
                public final void run() {
                    fVar.a(bVar);
                }
            });
        }
    }

    private boolean P0(BluetoothGattDescriptor bluetoothGattDescriptor) {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || bluetoothGattDescriptor == null || !this.f58692m) {
            return false;
        }
        u1(2, "Reading descriptor " + bluetoothGattDescriptor.getUuid());
        u1(3, "gatt.readDescriptor(" + bluetoothGattDescriptor.getUuid() + ")");
        return bluetoothGatt.readDescriptor(bluetoothGattDescriptor);
    }

    private boolean Q0() {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m) {
            return false;
        }
        u1(2, "Reading PHY...");
        u1(3, "gatt.readPhy()");
        bluetoothGatt.readPhy();
        return true;
    }

    private boolean R0() {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m) {
            return false;
        }
        u1(2, "Reading remote RSSI...");
        u1(3, "gatt.readRemoteRssi()");
        return bluetoothGatt.readRemoteRssi();
    }

    static /* synthetic */ h0 S(BleManagerHandler bleManagerHandler) {
        bleManagerHandler.getClass();
        return null;
    }

    private boolean S0() {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null) {
            return false;
        }
        u1(2, "Refreshing device cache...");
        u1(3, "gatt.refresh() (hidden)");
        try {
            return bluetoothGatt.getClass().getMethod("refresh", new Class[0]).invoke(bluetoothGatt, new Object[0]) == Boolean.TRUE;
        } catch (Exception e7) {
            Log.w("BleManager", "An exception occurred while refreshing device", e7);
            u1(5, "gatt.refresh() method not found");
            return false;
        }
    }

    private boolean T0() {
        BluetoothDevice bluetoothDevice = this.f58681b;
        if (bluetoothDevice == null) {
            return false;
        }
        u1(2, "Removing bond information...");
        if (bluetoothDevice.getBondState() == 10) {
            u1(5, "Device is not bonded");
            this.f58704y.w(bluetoothDevice);
            w1(true);
            return true;
        }
        try {
            Method method = bluetoothDevice.getClass().getMethod("removeBond", new Class[0]);
            u1(3, "device.removeBond() (hidden)");
            return method.invoke(bluetoothDevice, new Object[0]) == Boolean.TRUE;
        } catch (Exception e7) {
            Log.w("BleManager", "An exception occurred while removing bond", e7);
            return false;
        }
    }

    private boolean U0(int i7) {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m) {
            return false;
        }
        u1(2, "Requesting new MTU...");
        u1(3, "gatt.requestMtu(" + i7 + ")");
        return bluetoothGatt.requestMtu(i7);
    }

    private boolean V0(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        return false;
    }

    private boolean W0(boolean z6) {
        BluetoothGattService service;
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m || (service = bluetoothGatt.getService(no.nordicsemi.android.ble.b.f58715u)) == null) {
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(no.nordicsemi.android.ble.b.f58716v);
        return z6 ? L0(characteristic) : I0(characteristic);
    }

    private boolean X0(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null || !this.f58692m || (bluetoothGattCharacteristic.getProperties() & 12) == 0) {
            return false;
        }
        u1(2, "Writing characteristic " + bluetoothGattCharacteristic.getUuid() + " (" + y5.a.g(bluetoothGattCharacteristic.getWriteType()) + ")");
        StringBuilder sb = new StringBuilder();
        sb.append("gatt.writeCharacteristic(");
        sb.append(bluetoothGattCharacteristic.getUuid());
        sb.append(")");
        u1(3, sb.toString());
        return bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
    }

    static /* synthetic */ w0 Y(BleManagerHandler bleManagerHandler) {
        bleManagerHandler.getClass();
        return null;
    }

    private boolean Y0(BluetoothGattDescriptor bluetoothGattDescriptor) {
        if (this.f58682c == null || bluetoothGattDescriptor == null || !this.f58692m) {
            return false;
        }
        u1(2, "Writing descriptor " + bluetoothGattDescriptor.getUuid());
        u1(3, "gatt.writeDescriptor(" + bluetoothGattDescriptor.getUuid() + ")");
        return Z0(bluetoothGattDescriptor);
    }

    private boolean Z0(BluetoothGattDescriptor bluetoothGattDescriptor) {
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || bluetoothGattDescriptor == null || !this.f58692m) {
            return false;
        }
        BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
        int writeType = characteristic.getWriteType();
        characteristic.setWriteType(2);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
        characteristic.setWriteType(writeType);
        return zWriteDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a1(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return bluetoothGattCharacteristic != null && no.nordicsemi.android.ble.b.f58716v.equals(bluetoothGattCharacteristic.getUuid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b1(BluetoothGattDescriptor bluetoothGattDescriptor) {
        return bluetoothGattDescriptor != null && no.nordicsemi.android.ble.b.f58714t.equals(bluetoothGattDescriptor.getUuid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f1(BluetoothGattDescriptor bluetoothGattDescriptor) {
        return bluetoothGattDescriptor != null && no.nordicsemi.android.ble.b.f58718x.equals(bluetoothGattDescriptor.getCharacteristic().getUuid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g1(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return bluetoothGattCharacteristic != null && no.nordicsemi.android.ble.b.f58718x.equals(bluetoothGattCharacteristic.getUuid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h1(final BluetoothDevice bluetoothDevice, Data data) {
        if (data.d() == 1) {
            final int iIntValue = data.a(17, 0).intValue();
            u1(4, "Battery Level received: " + iIntValue + "%");
            this.f58701v = iIntValue;
            y1(this.f58682c, iIntValue);
            N1(new e() { // from class: no.nordicsemi.android.ble.n
            });
        }
    }

    static /* synthetic */ no.nordicsemi.android.ble.a k0(BleManagerHandler bleManagerHandler) {
        bleManagerHandler.getClass();
        return null;
    }

    static /* synthetic */ no.nordicsemi.android.ble.a l0(BleManagerHandler bleManagerHandler, no.nordicsemi.android.ble.a aVar) {
        bleManagerHandler.getClass();
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1(u0 u0Var, BluetoothDevice bluetoothDevice) {
        if (this.f58704y == u0Var) {
            u0Var.t(bluetoothDevice, -5);
            w1(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o1(u0 u0Var, BluetoothDevice bluetoothDevice) {
        u1(4, "Cache refreshed");
        u0Var.w(bluetoothDevice);
        this.f58704y = null;
        this.f58685f.clear();
        this.f58686g = null;
        if (this.f58692m) {
            K1();
            F1();
            this.f58689j = true;
            this.f58687h = false;
            u1(2, "Discovering Services...");
            u1(3, "gatt.discoverServices()");
            this.f58682c.discoverServices();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q0() {
        return false;
    }

    private boolean s0(BluetoothDevice bluetoothDevice) {
        u1(3, "device.createBond()");
        return bluetoothDevice.createBond();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(u0 u0Var) {
        Deque deque = this.f58686g;
        if (deque == null) {
            deque = this.f58685f;
        }
        deque.addFirst(u0Var);
        u0Var.f58833k = true;
        this.f58694o = false;
    }

    private boolean u0() {
        BluetoothGattService service;
        BluetoothGattCharacteristic characteristic;
        BluetoothGatt bluetoothGatt = this.f58682c;
        if (bluetoothGatt == null || !this.f58692m || bluetoothGatt.getDevice().getBondState() != 12 || (service = bluetoothGatt.getService(no.nordicsemi.android.ble.b.f58717w)) == null || (characteristic = service.getCharacteristic(no.nordicsemi.android.ble.b.f58718x)) == null) {
            return false;
        }
        u1(4, "Service Changed characteristic found on a bonded device");
        return K0(characteristic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u1(int i7, String str) {
        this.f58683d.p(i7, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v1(int i7) {
        if (i7 == 0) {
            return 0;
        }
        if (i7 == 8) {
            return 10;
        }
        if (i7 != 19) {
            return i7 != 22 ? -1 : 1;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:134:0x0219 A[Catch: all -> 0x000b, TryCatch #1 {all -> 0x000b, blocks: (B:5:0x0004, B:7:0x0008, B:10:0x000e, B:14:0x0014, B:16:0x0017, B:18:0x001b, B:23:0x0026, B:25:0x002a, B:27:0x0035, B:28:0x0045, B:30:0x0049, B:31:0x0052, B:33:0x005b, B:36:0x0064, B:38:0x006e, B:41:0x007e, B:46:0x008f, B:134:0x0219, B:141:0x022d, B:137:0x021f, B:48:0x0094, B:49:0x00a1, B:50:0x00a2, B:52:0x00a8, B:53:0x00b4, B:55:0x00ba, B:56:0x00c6, B:58:0x00cd, B:59:0x00d3, B:62:0x00da, B:63:0x00db, B:65:0x00e2, B:68:0x00e7, B:69:0x00e8, B:70:0x00e9, B:73:0x00f1, B:74:0x00f3, B:75:0x00f4, B:77:0x00ff, B:78:0x0109, B:80:0x010d, B:83:0x011a, B:84:0x0120, B:85:0x0126, B:86:0x012c, B:87:0x0132, B:88:0x013a, B:89:0x0142, B:90:0x014a, B:91:0x0152, B:92:0x0158, B:93:0x015e, B:95:0x0164, B:98:0x016e, B:99:0x0171, B:100:0x0172, B:101:0x0175, B:102:0x0176, B:104:0x017d, B:105:0x0186, B:106:0x018c, B:107:0x0194, B:109:0x019b, B:110:0x01ab, B:111:0x01b0, B:112:0x01b7, B:115:0x01bf, B:116:0x01c4, B:117:0x01c9, B:118:0x01ce, B:119:0x01d3, B:120:0x01e3, B:122:0x01ea, B:124:0x01f7, B:126:0x01fd, B:127:0x0206, B:131:0x0211, B:40:0x007b, B:144:0x0237), top: B:152:0x0004, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x021d  */
    /* JADX WARN: Code duplicated, block: B:137:0x021f A[Catch: all -> 0x000b, TryCatch #1 {all -> 0x000b, blocks: (B:5:0x0004, B:7:0x0008, B:10:0x000e, B:14:0x0014, B:16:0x0017, B:18:0x001b, B:23:0x0026, B:25:0x002a, B:27:0x0035, B:28:0x0045, B:30:0x0049, B:31:0x0052, B:33:0x005b, B:36:0x0064, B:38:0x006e, B:41:0x007e, B:46:0x008f, B:134:0x0219, B:141:0x022d, B:137:0x021f, B:48:0x0094, B:49:0x00a1, B:50:0x00a2, B:52:0x00a8, B:53:0x00b4, B:55:0x00ba, B:56:0x00c6, B:58:0x00cd, B:59:0x00d3, B:62:0x00da, B:63:0x00db, B:65:0x00e2, B:68:0x00e7, B:69:0x00e8, B:70:0x00e9, B:73:0x00f1, B:74:0x00f3, B:75:0x00f4, B:77:0x00ff, B:78:0x0109, B:80:0x010d, B:83:0x011a, B:84:0x0120, B:85:0x0126, B:86:0x012c, B:87:0x0132, B:88:0x013a, B:89:0x0142, B:90:0x014a, B:91:0x0152, B:92:0x0158, B:93:0x015e, B:95:0x0164, B:98:0x016e, B:99:0x0171, B:100:0x0172, B:101:0x0175, B:102:0x0176, B:104:0x017d, B:105:0x0186, B:106:0x018c, B:107:0x0194, B:109:0x019b, B:110:0x01ab, B:111:0x01b0, B:112:0x01b7, B:115:0x01bf, B:116:0x01c4, B:117:0x01c9, B:118:0x01ce, B:119:0x01d3, B:120:0x01e3, B:122:0x01ea, B:124:0x01f7, B:126:0x01fd, B:127:0x0206, B:131:0x0211, B:40:0x007b, B:144:0x0237), top: B:152:0x0004, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0229  */
    /* JADX WARN: Code duplicated, block: B:140:0x022b  */
    public synchronized void w1(boolean z6) {
        final u0 u0Var;
        boolean zV0;
        int i7;
        boolean z7;
        if (z6) {
            try {
                if (this.f58694o) {
                    this.f58694o = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f58694o) {
            return;
        }
        final BluetoothDevice bluetoothDevice = this.f58681b;
        try {
            Deque deque = this.f58686g;
            u0Var = deque != null ? (u0) deque.poll() : null;
        } catch (Exception unused) {
        }
        if (u0Var == null) {
            if (this.f58686g != null) {
                this.f58686g = null;
                this.f58694o = true;
                this.f58693n = true;
                G1();
                if (bluetoothDevice != null) {
                    N1(new p(bluetoothDevice));
                    O1(new f() { // from class: no.nordicsemi.android.ble.q
                        @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                        public final void a(x5.b bVar) {
                            bVar.a(bluetoothDevice);
                        }
                    });
                }
                k0 k0Var = this.f58703x;
                if (k0Var != null) {
                    k0Var.w(k0Var.C());
                    this.f58703x = null;
                }
            }
            try {
                u0Var = (u0) this.f58685f.remove();
            } catch (Exception unused2) {
                this.f58694o = false;
                this.f58704y = null;
                I1();
                return;
            }
        }
        this.f58694o = true;
        this.f58704y = u0Var;
        if (u0Var.f58826d == u0.a.CONNECT) {
            k0 k0Var2 = (k0) u0Var;
            k0Var2.v(k0Var2.C());
        } else {
            if (bluetoothDevice == null) {
                u0Var.u();
                w1(true);
                return;
            }
            u0Var.v(bluetoothDevice);
        }
        int i8 = c.f58709a[u0Var.f58826d.ordinal()];
        if (i8 == 1 || i8 == 2) {
            g1 g1Var = (g1) u0Var;
            BluetoothGattCharacteristic bluetoothGattCharacteristic = u0Var.f58827e;
            if (bluetoothGattCharacteristic != null) {
                bluetoothGattCharacteristic.setValue(g1Var.C(this.f58700u));
                Map map = this.f58702w;
                if (map != null && map.containsKey(bluetoothGattCharacteristic)) {
                    this.f58702w.put(bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue());
                }
            }
            zV0 = V0(u0Var.f58827e, u0Var.f58826d == u0.a.INDICATE);
        } else {
            switch (i8) {
                case 7:
                    k0 k0Var3 = (k0) u0Var;
                    this.f58703x = k0Var3;
                    this.f58704y = null;
                    zV0 = F0(k0Var3.C(), k0Var3);
                    break;
                case 8:
                    zV0 = J0(0);
                    break;
                case 9:
                    zV0 = G0(true);
                    break;
                case 10:
                    zV0 = G0(false);
                    break;
                case 11:
                    zV0 = T0();
                    break;
                case 12:
                    com.google.android.libraries.navigation.internal.zi.q.a(u0Var);
                    w1(true);
                    return;
                case 13:
                    zV0 = O0(u0Var.f58827e);
                    break;
                case 14:
                    g1 g1Var2 = (g1) u0Var;
                    BluetoothGattCharacteristic bluetoothGattCharacteristic2 = u0Var.f58827e;
                    if (bluetoothGattCharacteristic2 != null) {
                        bluetoothGattCharacteristic2.setValue(g1Var2.C(this.f58700u));
                        bluetoothGattCharacteristic2.setWriteType(g1Var2.D());
                    }
                    zV0 = X0(bluetoothGattCharacteristic2);
                    break;
                case 15:
                    zV0 = P0(u0Var.f58828f);
                    break;
                case 16:
                    g1 g1Var3 = (g1) u0Var;
                    BluetoothGattDescriptor bluetoothGattDescriptor = u0Var.f58828f;
                    if (bluetoothGattDescriptor != null) {
                        bluetoothGattDescriptor.setValue(g1Var3.C(this.f58700u));
                    }
                    zV0 = Y0(bluetoothGattDescriptor);
                    break;
                case 17:
                    com.google.android.libraries.navigation.internal.zi.q.a(u0Var);
                    throw null;
                case 18:
                    com.google.android.libraries.navigation.internal.zi.q.a(u0Var);
                    throw null;
                case 19:
                    zV0 = E0();
                    if (zV0) {
                        this.f58704y.w(bluetoothDevice);
                        w1(true);
                        return;
                    }
                    break;
                case 20:
                    zV0 = M0();
                    break;
                case 21:
                    zV0 = D0();
                    break;
                case 22:
                    zV0 = L0(u0Var.f58827e);
                    break;
                case 23:
                    zV0 = K0(u0Var.f58827e);
                    break;
                case 24:
                    zV0 = I0(u0Var.f58827e);
                    break;
                case 25:
                    zV0 = H0(u0Var.f58827e);
                    break;
                case 26:
                    zV0 = N0();
                    break;
                case 27:
                    zV0 = W0(true);
                    break;
                case 28:
                    zV0 = W0(false);
                    break;
                case 29:
                    zV0 = u0();
                    break;
                case 30:
                    n0 n0Var = (n0) u0Var;
                    if (this.f58700u == n0Var.B()) {
                        z7 = this.f58692m;
                        if (z7) {
                            n0Var.D(bluetoothDevice, this.f58700u);
                            n0Var.w(bluetoothDevice);
                            w1(true);
                            return;
                        }
                        zV0 = z7;
                    } else {
                        zV0 = U0(n0Var.B());
                    }
                    break;
                case 31:
                    com.google.android.libraries.navigation.internal.zi.q.a(u0Var);
                    this.f58698s = Build.VERSION.SDK_INT >= 26;
                    throw null;
                case 32:
                    com.google.android.libraries.navigation.internal.zi.q.a(u0Var);
                    if (Build.VERSION.SDK_INT >= 26 || (z7 = this.f58692m)) {
                        throw null;
                    }
                    zV0 = z7;
                    break;
                case 33:
                    com.google.android.libraries.navigation.internal.zi.q.a(u0Var);
                    if (Build.VERSION.SDK_INT < 26) {
                        z7 = this.f58692m;
                        if (z7) {
                            throw null;
                        }
                        zV0 = z7;
                    } else {
                        zV0 = Q0();
                    }
                    break;
                case 34:
                    zV0 = R0();
                    if (zV0) {
                        postDelayed(new Runnable() { // from class: no.nordicsemi.android.ble.s
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f58813b.n1(u0Var, bluetoothDevice);
                            }
                        }, 1000L);
                    }
                    break;
                case 35:
                    zV0 = S0();
                    if (zV0) {
                        postDelayed(new Runnable() { // from class: no.nordicsemi.android.ble.t
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f58818b.o1(u0Var, bluetoothDevice);
                            }
                        }, 200L);
                    }
                    break;
                case 36:
                    com.google.android.libraries.navigation.internal.zi.q.a(u0Var);
                    new StringBuilder().append("sleep(");
                    throw null;
                default:
                    if (bluetoothDevice != null) {
                        if (this.f58692m) {
                            i7 = -3;
                        } else if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
                            i7 = -1;
                        } else {
                            i7 = -100;
                        }
                        u0Var.t(bluetoothDevice, i7);
                        this.f58698s = false;
                        w1(true);
                    }
            }
        }
        if (!zV0) {
            if (bluetoothDevice != null) {
                if (this.f58692m) {
                    i7 = -3;
                } else if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
                    i7 = -1;
                } else {
                    i7 = -100;
                }
                u0Var.t(bluetoothDevice, i7);
                this.f58698s = false;
                w1(true);
            }
        }
    }

    private static BluetoothGattDescriptor x0(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i7) {
        if (bluetoothGattCharacteristic == null || (i7 & bluetoothGattCharacteristic.getProperties()) == 0) {
            return null;
        }
        return bluetoothGattCharacteristic.getDescriptor(no.nordicsemi.android.ble.b.f58714t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x1(final BluetoothDevice bluetoothDevice, final int i7) {
        boolean z6 = this.f58692m;
        this.f58692m = false;
        this.f58687h = false;
        this.f58689j = false;
        this.f58688i = false;
        this.f58700u = 23;
        this.f58697r = 0;
        q0();
        if (!z6) {
            u1(5, "Connection attempt timed out");
            r0();
            N1(new p(bluetoothDevice));
            O1(new f() { // from class: no.nordicsemi.android.ble.j
                @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                public final void a(x5.b bVar) {
                    bVar.c(bluetoothDevice, i7);
                }
            });
        } else if (this.f58695p) {
            u1(4, "Disconnected");
            r0();
            N1(new p(bluetoothDevice));
            O1(new f() { // from class: no.nordicsemi.android.ble.k
                @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                public final void a(x5.b bVar) {
                    bVar.b(bluetoothDevice, i7);
                }
            });
            u0 u0Var = this.f58704y;
            if (u0Var != null && u0Var.f58826d == u0.a.DISCONNECT) {
                u0Var.w(bluetoothDevice);
            }
        } else {
            u1(5, "Connection lost");
            N1(new p(bluetoothDevice));
            final int i8 = i7 != 2 ? 3 : 2;
            O1(new f() { // from class: no.nordicsemi.android.ble.l
                @Override // no.nordicsemi.android.ble.BleManagerHandler.f
                public final void a(x5.b bVar) {
                    bVar.b(bluetoothDevice, i8);
                }
            });
        }
        K1();
        F1();
    }

    void A0(no.nordicsemi.android.ble.b bVar, Handler handler) {
        this.f58683d = bVar;
        this.f58684e = handler;
    }

    protected void A1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
    }

    protected Deque B0(BluetoothGatt bluetoothGatt) {
        return null;
    }

    protected void B1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
    }

    protected void C0() {
    }

    protected void C1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
    }

    protected void D1(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor) {
    }

    protected void E1(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor) {
    }

    protected void F1() {
    }

    protected void G1() {
    }

    protected void I1() {
    }

    protected void J1(BluetoothGatt bluetoothGatt, int i7) {
    }

    protected abstract void K1();

    final void L1(int i7) {
        this.f58700u = i7;
    }

    @Override // no.nordicsemi.android.ble.j0
    public void a(Runnable runnable) {
        this.f58684e.removeCallbacks(runnable);
    }

    @Override // no.nordicsemi.android.ble.v0
    final void b(u0 u0Var) {
        Deque deque = this.f58686g;
        if (deque == null) {
            deque = this.f58685f;
        }
        deque.add(u0Var);
        u0Var.f58833k = true;
        w1(false);
    }

    @Override // no.nordicsemi.android.ble.v0
    final void c(a1 a1Var) {
        this.f58704y = null;
        u0.a aVar = a1Var.f58826d;
        if (aVar == u0.a.CONNECT) {
            this.f58703x = null;
            J0(10);
        } else if (aVar == u0.a.DISCONNECT) {
            r0();
        } else {
            w1(true);
        }
    }

    final boolean c1() {
        return this.f58692m;
    }

    protected boolean d1(BluetoothGatt bluetoothGatt) {
        return false;
    }

    protected abstract boolean e1(BluetoothGatt bluetoothGatt);

    @Override // no.nordicsemi.android.ble.j0
    public void post(Runnable runnable) {
        this.f58684e.post(runnable);
    }

    @Override // no.nordicsemi.android.ble.j0
    public void postDelayed(Runnable runnable, long j7) {
        this.f58684e.postDelayed(runnable, j7);
    }

    void r0() {
        try {
            Context contextL = this.f58683d.l();
            contextL.unregisterReceiver(this.B);
            contextL.unregisterReceiver(this.C);
        } catch (Exception unused) {
        }
        synchronized (this.f58680a) {
            try {
                if (this.f58682c != null) {
                    if (this.f58683d.z()) {
                        if (S0()) {
                            u1(4, "Cache refreshed");
                        } else {
                            u1(5, "Refreshing failed");
                        }
                    }
                    u1(3, "gatt.close()");
                    try {
                        this.f58682c.close();
                    } catch (Throwable unused2) {
                    }
                    this.f58682c = null;
                }
                this.f58699t = false;
                this.f58696q = false;
                this.f58705z.clear();
                this.f58685f.clear();
                this.f58686g = null;
                this.f58681b = null;
                this.f58692m = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    u5.b v0() {
        return new u5.b() { // from class: no.nordicsemi.android.ble.u
            @Override // u5.b
            public final void a(BluetoothDevice bluetoothDevice, Data data) {
                this.f58822b.h1(bluetoothDevice, data);
            }
        };
    }

    public BluetoothDevice w0() {
        return this.f58681b;
    }

    final int y0() {
        return this.f58697r;
    }

    protected void y1(BluetoothGatt bluetoothGatt, int i7) {
    }

    d1 z0(Object obj) {
        d1 d1Var = (d1) this.f58705z.get(obj);
        if (d1Var == null) {
            d1Var = new d1(this);
            if (obj != null) {
                this.f58705z.put(obj, d1Var);
            }
        }
        return d1Var.b();
    }

    protected void z1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
    }
}
