package r2;

import net.easyconn.carman.j;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f60081a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60082b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60083c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f60084d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f60085e = 4;

    public void d(final String str) {
        L.d("BluetoothConnectManager", "callbackRequestBluetoothEnable() carBtName:" + str + ", mEventCallback: " + ((Object) null));
        j.p(new Runnable() { // from class: r2.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f60079b.f(str);
            }
        });
    }

    public void e(final String str) {
        L.d("BluetoothConnectManager", "callbackRequestBluetoothPermission() carBtName:" + str + ", mEventCallback: " + ((Object) null));
        j.p(new Runnable() { // from class: r2.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f60077b.g(str);
            }
        });
    }

    public void i(final boolean z6) {
        L.d("BluetoothConnectManager", "callbackRequestBluetoothIsConnected isConnect:" + z6 + ", mEventCallback: " + ((Object) null));
        j.p(new Runnable() { // from class: r2.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f60075b.h(z6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(boolean z6) {
    }
}
