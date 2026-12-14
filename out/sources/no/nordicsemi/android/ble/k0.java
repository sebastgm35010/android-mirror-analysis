package no.nordicsemi.android.ble;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes8.dex */
public class k0 extends a1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final BluetoothDevice f58768p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f58769q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f58770r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f58771s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f58772t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f58773u;

    k0(u0.a aVar, BluetoothDevice bluetoothDevice) {
        super(aVar);
        this.f58770r = 0;
        this.f58771s = 0;
        this.f58772t = 0;
        this.f58773u = false;
        this.f58768p = bluetoothDevice;
        this.f58769q = 1;
    }

    boolean B() {
        int i7 = this.f58771s;
        if (i7 <= 0) {
            return false;
        }
        this.f58771s = i7 - 1;
        return true;
    }

    public BluetoothDevice C() {
        return this.f58768p;
    }

    int D() {
        return this.f58769q;
    }

    int E() {
        return this.f58772t;
    }

    boolean F() {
        int i7 = this.f58770r;
        this.f58770r = i7 + 1;
        return i7 == 0;
    }

    public k0 G(int i7, int i8) {
        this.f58771s = i7;
        this.f58772t = i8;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // no.nordicsemi.android.ble.u0
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public k0 y(v0 v0Var) {
        super.A(v0Var);
        return this;
    }

    boolean I() {
        return this.f58773u;
    }

    public k0 J(boolean z6) {
        this.f58773u = z6;
        return this;
    }
}
