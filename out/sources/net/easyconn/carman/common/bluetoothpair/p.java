package net.easyconn.carman.common.bluetoothpair;

import android.app.Activity;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardNoTitleDialog;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.dialog.CommonDialog;
import net.easyconn.carman.common.utils.BlueToothPhoneTools;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.BackgroundStartUtil;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.WeakReferenceHandler;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class p {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static boolean f54834w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static p f54835x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54841f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f54843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BluetoothReceiver f54844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BluetoothProfile f54845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f54846k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e f54847l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MirrorFloatMirrorStandardDialog f54851p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MirrorStandardNoTitleDialog f54855t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f54836a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54837b = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f54842g = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private s f54848m = new s();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f54850o = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f54852q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f54853r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f54854s = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f54856u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f54857v = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f54849n = new g(this, null);

    class a extends net.easyconn.carman.b.AbstractC0272b {
        a() {
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityResume(Activity activity) {
            super.onActivityResume(activity);
            p.this.f54853r = false;
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public boolean removeWhenCallback(String str) {
            if ("resume".equals(str)) {
                return true;
            }
            return super.removeWhenCallback(str);
        }
    }

    class b extends MirrorStandardDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f54859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f54860b;

        b(boolean z6, Activity activity) {
            this.f54859a = z6;
            this.f54860b = activity;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCancelClick() {
            p.this.f54838c = true;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCenterEnterClick() {
            p.this.f54838c = true;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onEnterClick() {
            p.this.f54838c = true;
            if (this.f54859a) {
                BlueToothPhoneTools.e(this.f54860b);
            } else {
                p.this.f54855t.dismiss();
            }
        }
    }

    class c extends i2.h {
        c() {
        }

        @Override // i2.h
        public void onCenterEnterClick() {
            super.onCenterEnterClick();
            p.this.K0();
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BluetoothDevice f54863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f54864b;

        d() {
        }

        public BluetoothDevice a() {
            return this.f54863a;
        }

        public int b() {
            return this.f54864b;
        }

        public void c(BluetoothDevice bluetoothDevice) {
            this.f54863a = bluetoothDevice;
        }

        public void d(int i7) {
            this.f54864b = i7;
        }
    }

    public interface e {
        void a();
    }

    static class f implements BluetoothProfile.ServiceListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference f54865a;

        /* synthetic */ f(p pVar, a aVar) {
            this(pVar);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i7, BluetoothProfile bluetoothProfile) {
            WeakReference weakReference = this.f54865a;
            if (weakReference == null || weakReference.get() == null || i7 != 2) {
                return;
            }
            if (((p) this.f54865a.get()).f54845j != null) {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(2, ((p) this.f54865a.get()).f54845j);
            }
            ((p) this.f54865a.get()).f54845j = bluetoothProfile;
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i7) {
        }

        private f(p pVar) {
            this.f54865a = new WeakReference(pVar);
        }
    }

    static class g extends WeakReferenceHandler {
        /* synthetic */ g(p pVar, a aVar) {
            this(pVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Reference reference = this.mWeakReferenceInstance;
            if (reference == null || reference.get() == null) {
                return;
            }
            p pVar = (p) this.mWeakReferenceInstance.get();
            int i7 = message.what;
            if (i7 == 3) {
                removeMessages(3);
                if (o0.z().O()) {
                    pVar.H0();
                    return;
                } else {
                    sendEmptyMessageDelayed(3, 200L);
                    return;
                }
            }
            if (i7 == 4) {
                removeMessages(4);
                if (!pVar.S()) {
                    p.t0(x.a());
                    return;
                } else if (pVar.f54845j != null) {
                    pVar.P();
                    return;
                } else {
                    pVar.Q();
                    sendMessageDelayed(obtainMessage(4, message.obj), 4000L);
                    return;
                }
            }
            if (i7 == 5) {
                pVar.x0();
                return;
            }
            if (i7 != 7) {
                return;
            }
            if (pVar.f54841f > 0) {
                pVar.I();
                p.y(pVar);
            } else {
                removeMessages(7);
                L.e("BluetoothAutoLinkHelper", "discover bluetooth device fail!");
                pVar.p0(null, -1, true);
            }
        }

        private g(p pVar) {
            super(pVar, Looper.getMainLooper());
        }
    }

    public interface h {
        boolean onConnected();

        void onTimeOut();
    }

    static class i extends WeakReferenceHandler {
        /* synthetic */ i(p pVar, Looper looper, a aVar) {
            this(pVar, looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Reference reference = this.mWeakReferenceInstance;
            if (reference == null || reference.get() == null) {
                return;
            }
            p pVar = (p) this.mWeakReferenceInstance.get();
            int i7 = message.what;
            if (i7 == 1) {
                pVar.G((BluetoothDevice) message.obj);
                return;
            }
            if (i7 == 2) {
                pVar.y0((BluetoothDevice) message.obj);
                return;
            }
            if (i7 == 6) {
                removeMessages(6);
                Activity activityP = net.easyconn.carman.b.n().p();
                if ((activityP instanceof BaseActivity) && ((BaseActivity) activityP).w()) {
                    pVar.O();
                    return;
                } else {
                    sendEmptyMessageDelayed(6, 2000L);
                }
            }
            switch (i7) {
                case 8:
                    removeMessages(8);
                    pVar.D();
                    break;
                case 9:
                    pVar.k0();
                    break;
                case 10:
                    removeMessages(10);
                    pVar.C();
                    break;
                case 11:
                    pVar.j0();
                    break;
            }
        }

        private i(p pVar, Looper looper) {
            super(pVar, looper);
        }
    }

    private p() {
        EventBus.getDefault().register(this);
    }

    private void A() {
        if (net.easyconn.carman.b.n().q()) {
            this.f54853r = false;
        } else {
            net.easyconn.carman.b.n().m(new a());
        }
    }

    private boolean E() {
        if (ContextCompat.checkSelfPermission(x.a(), "android.permission.BLUETOOTH_ADMIN") == 0 || this.f54837b) {
            return true;
        }
        this.f54849n.sendEmptyMessage(5);
        this.f54837b = true;
        return false;
    }

    static boolean F(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        return str.replace(":", "").equalsIgnoreCase(str2.replace(":", ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(BluetoothDevice bluetoothDevice) {
        if (ContextCompat.checkSelfPermission(x.a(), "android.permission.BLUETOOTH_ADMIN") != 0 || BluetoothAdapter.getDefaultAdapter() == null) {
            return;
        }
        BluetoothAdapter.getDefaultAdapter().cancelDiscovery();
        BluetoothProfile bluetoothProfile = this.f54845j;
        if (bluetoothProfile != null) {
            try {
                r.a(bluetoothProfile, bluetoothDevice);
            } catch (Exception e7) {
                L.e("BluetoothAutoLinkHelper", e7);
            }
            Handler handler = this.f54846k;
            if (handler != null) {
                this.f54846k.sendMessageDelayed(handler.obtainMessage(2, bluetoothDevice), 4000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        L.d("BluetoothAutoLinkHelper", "showNoPairDialog, isDialogShowed: " + this.f54838c + ", isDialogShowing: " + this.f54839d);
        if (BlueToothPhoneTools.b()) {
            this.f54838c = true;
            L.d("BluetoothAutoLinkHelper", "skip show when bluetooth connect!");
            w0("bluetooth connected");
            return;
        }
        Application applicationA = x.a();
        if (OpenMirrorAppBridge.getImpl().isFloatMirror()) {
            L.d("BluetoothAutoLinkHelper", "isFloatMirror");
            return;
        }
        if (h0.k(applicationA).m().d0()) {
            L.d("BluetoothAutoLinkHelper", "isEcTrueMirror");
            return;
        }
        final boolean zO0 = h0.k(x.a()).m().O0();
        final Activity activityO = net.easyconn.carman.b.n().o();
        if (!(activityO instanceof BaseActivity) || this.f54838c || this.f54839d) {
            return;
        }
        activityO.runOnUiThread(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f54824b.g0(zO0, activityO);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        if (BluetoothAdapter.getDefaultAdapter() != null) {
            BluetoothAdapter.getDefaultAdapter().startDiscovery();
            L.e("BluetoothAutoLinkHelper", "discover times left = " + this.f54841f);
            this.f54849n.sendEmptyMessageDelayed(7, 12000L);
            L.e("BluetoothAutoLinkHelper", "startDiscovery!");
        }
    }

    public static synchronized p N() {
        try {
            if (f54835x == null) {
                f54835x = new p();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54835x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        s sVar = this.f54848m;
        if (sVar != null) {
            TextUtils.isEmpty(sVar.b());
        }
        p0(null, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        BluetoothProfile bluetoothProfile = this.f54845j;
        if (bluetoothProfile != null) {
            List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
            L.e("BluetoothAutoLinkHelper", "size = " + connectedDevices.size());
            if (V()) {
                s0(null, 1);
                L.e("BluetoothAutoLinkHelper", "onSuccess ");
                return;
            }
            if (!connectedDevices.isEmpty()) {
                L.e("BluetoothAutoLinkHelper", "onFail ");
                p0(null, -1, false);
                return;
            }
            BluetoothReceiver.c(this.f54848m);
            BluetoothReceiver bluetoothReceiver = new BluetoothReceiver();
            this.f54844i = bluetoothReceiver;
            bluetoothReceiver.f(x.a());
            L.e("BluetoothAutoLinkHelper", "findOnMain ");
            if (E()) {
                I();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (this.f54845j != null || BluetoothAdapter.getDefaultAdapter() == null) {
            return;
        }
        if (this.f54843h == null) {
            this.f54843h = new f(this, null);
        }
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(x.a(), this.f54843h, 2);
    }

    public static boolean R() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            return defaultAdapter != null && defaultAdapter.isEnabled() && defaultAdapter.getProfileConnectionState(1) == 2;
        } catch (Throwable th) {
            L.e("BluetoothAutoLinkHelper", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S() {
        if (BluetoothAdapter.getDefaultAdapter() == null) {
            return false;
        }
        return BluetoothAdapter.getDefaultAdapter().isEnabled();
    }

    private boolean U() {
        return h0.k(x.a()).m().n();
    }

    private boolean V() {
        BluetoothProfile bluetoothProfile;
        List<BluetoothDevice> connectedDevices;
        if (!TextUtils.isEmpty(this.f54848m.b()) && (bluetoothProfile = this.f54845j) != null && (connectedDevices = bluetoothProfile.getConnectedDevices()) != null && connectedDevices.size() > 0) {
            for (BluetoothDevice bluetoothDevice : connectedDevices) {
                if (bluetoothDevice != null && F(this.f54848m.b(), bluetoothDevice.getAddress())) {
                    this.f54840e = 0;
                    return true;
                }
            }
        }
        return false;
    }

    private boolean X() {
        if (Build.VERSION.SDK_INT >= 31) {
            return PermissionCheck.checkPermissionGrant("android.permission.BLUETOOTH_CONNECT");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0() {
        MirrorFloatMirrorStandardDialog mirrorFloatMirrorStandardDialog = this.f54851p;
        if (mirrorFloatMirrorStandardDialog == null || !mirrorFloatMirrorStandardDialog.isShowing()) {
            return;
        }
        this.f54851p.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0() {
        if (this.f54847l == null || T()) {
            return;
        }
        this.f54847l.a();
        this.f54847l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() {
        if (this.f54847l == null || T()) {
            return;
        }
        this.f54847l.a();
        this.f54847l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(int i7) {
        this.f54851p = null;
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f54831b.c0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0() {
        if (this.f54847l == null || T()) {
            return;
        }
        this.f54847l.a();
        this.f54847l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(int i7) {
        L.d("BluetoothAutoLinkHelper", "onDismiss, dismissType is: " + i7);
        if (i7 == 3) {
            this.f54838c = true;
        }
        this.f54839d = false;
        this.f54855t = null;
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f54832b.e0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(boolean z6, Activity activity) {
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = (MirrorStandardNoTitleDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorStandardNoTitleDialog.class);
        this.f54855t = mirrorStandardNoTitleDialog;
        if (mirrorStandardNoTitleDialog != null) {
            mirrorStandardNoTitleDialog.setContent(z6 ? R.string.c2p_bluetooth_no_link_title : R.string.bluetooth_connect_content);
            if (z6) {
                this.f54855t.setCancelText(R.string.ec_usb_cancel);
                this.f54855t.setEnterText(R.string.tosetting);
            } else {
                this.f54855t.setCenterEnterText(R.string.dialog_enter);
            }
            this.f54855t.setActionListener(new b(z6, activity));
            this.f54855t.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.common.bluetoothpair.j
                @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                public final void a(int i7) {
                    this.f54829a.f0(i7);
                }
            });
            this.f54839d = true;
            this.f54855t.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h0(Context context) {
        CommonDialog commonDialog = (CommonDialog) net.easyconn.carman.common.dialog.c.a(CommonDialog.class);
        if (commonDialog != null) {
            commonDialog.setContent(context.getText(R.string.port_used), null);
            commonDialog.setCanceledOnTouchOutside(true);
            commonDialog.setButton(null, context.getString(R.string.dialog_enter));
            commonDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i0() {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO != null) {
            try {
                activityO.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_DISCOVERABLE"), 10014);
                L.d("BluetoothAutoLinkHelper", "startDiscovery android.bluetooth.adapter.action.REQUEST_DISCOVERABLE");
            } catch (Throwable th) {
                L.e("BluetoothAutoLinkHelper", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        L.d("BluetoothAutoLinkHelper", "notifyConnected");
        synchronized (this.f54857v) {
            this.f54857v.removeIf(new Predicate() { // from class: net.easyconn.carman.common.bluetoothpair.k
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((p.h) obj).onConnected();
                }
            });
        }
        MirrorBasePresentation.m();
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f54830b.a0();
            }
        });
    }

    private void m0() {
        f54834w = false;
        BluetoothReceiver.c(null);
    }

    private void n0() {
        BluetoothReceiver bluetoothReceiver = this.f54844i;
        if (bluetoothReceiver != null) {
            bluetoothReceiver.g(x.a());
        }
        Handler handler = this.f54846k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f54849n.removeCallbacks(null);
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        if (this.f54845j != null) {
            BluetoothAdapter.getDefaultAdapter().closeProfileProxy(2, this.f54845j);
            this.f54845j = null;
        }
    }

    public static void t0(Context context) {
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).q0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        try {
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO != null) {
                ActivityCompat.requestPermissions(activityO, new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", "android.permission.BLUETOOTH_PRIVILEGED"}, 10025);
            }
        } catch (Exception e7) {
            L.e("BluetoothAutoLinkHelper", e7);
        }
    }

    static /* synthetic */ int y(p pVar) {
        int i7 = pVar.f54841f;
        pVar.f54841f = i7 - 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(BluetoothDevice bluetoothDevice) {
        if (V()) {
            s0(null, 1);
            return;
        }
        int i7 = this.f54840e - 1;
        this.f54840e = i7;
        if (i7 <= 0) {
            p0(bluetoothDevice, -1, true);
            return;
        }
        Handler handler = this.f54846k;
        if (handler != null) {
            handler.obtainMessage(1, bluetoothDevice).sendToTarget();
        }
    }

    public void A0(int i7) {
        this.f54850o = i7;
    }

    public void B() {
        this.f54847l = null;
    }

    public void B0(e eVar) {
        this.f54847l = eVar;
    }

    public void C() {
        Handler handler = this.f54846k;
        if (handler == null) {
            L.d("BluetoothAutoLinkHelper", "checkConnect mHandler null");
            return;
        }
        if (handler.hasMessages(8)) {
            this.f54846k.removeMessages(8);
        }
        b0 b0VarM = h0.k(x.a()).m();
        if (!BluetoothUtil.isBlueToothOpen()) {
            if (b0VarM.s0()) {
                int i7 = this.f54856u;
                this.f54856u = i7 + 1;
                if (i7 >= 8) {
                    this.f54846k.sendEmptyMessage(9);
                    return;
                }
            }
            this.f54846k.sendEmptyMessageDelayed(10, 2000L);
            return;
        }
        if (!Y()) {
            if (U()) {
                D0(4);
            }
            this.f54846k.sendEmptyMessage(11);
            return;
        }
        if (b0VarM.s0()) {
            int i8 = this.f54856u;
            this.f54856u = i8 + 1;
            if (i8 >= 8) {
                this.f54846k.sendEmptyMessage(9);
                return;
            }
        }
        this.f54846k.sendEmptyMessageDelayed(10, 2000L);
    }

    public void C0(boolean z6) {
        this.f54852q = z6;
    }

    public void D() {
        L.d("BluetoothAutoLinkHelper", "checkConnectAlways");
        if (!U()) {
            L.d("BluetoothAutoLinkHelper", "pxc not connecting");
            return;
        }
        if (this.f54846k == null) {
            L.d("BluetoothAutoLinkHelper", "checkConnectAlways mHandler null");
            return;
        }
        if (!BluetoothUtil.isBlueToothOpen()) {
            this.f54846k.sendEmptyMessageDelayed(8, 2000L);
            return;
        }
        if (Y()) {
            this.f54846k.sendEmptyMessageDelayed(8, 2000L);
            return;
        }
        this.f54846k.sendEmptyMessage(11);
        if (U()) {
            D0(4);
        }
    }

    public synchronized void D0(int i7) {
        this.f54836a |= i7;
        L.d("BluetoothAutoLinkHelper", "add flag = " + i7 + ",new flag = " + this.f54836a);
    }

    public void E0(boolean z6) {
        this.f54842g = z6;
        L.d("BluetoothAutoLinkHelper", "setShowJumpDialog: " + z6);
    }

    public void F0() {
        L.d("BluetoothAutoLinkHelper", "isShowing = " + o0.I());
        G0();
    }

    public synchronized void G0() {
        try {
            b0 b0VarM = h0.k(x.a()).m();
            if (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0() && this.f54851p == null) {
                this.f54851p = (MirrorFloatMirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorFloatMirrorStandardDialog.class);
            }
            L.d("BluetoothAutoLinkHelper", "showMirrorAutoPairDialog isFloatMirror = " + OpenMirrorAppBridge.getImpl().isFloatMirror() + ", isEcTrueMirror = " + b0VarM.d0() + ", supportFloatingMirror = " + b0VarM.U0());
            MirrorFloatMirrorStandardDialog mirrorFloatMirrorStandardDialog = this.f54851p;
            if (mirrorFloatMirrorStandardDialog != null) {
                mirrorFloatMirrorStandardDialog.setTitle("");
                this.f54851p.setCancelable(false);
                this.f54851p.setCanceledOnTouchOutside(false);
                this.f54851p.setContent((h0.k(x.a()).m().d0() || OpenMirrorAppBridge.getImpl().isFloatMirror()) ? R.string.bluetooth_connect_content_float : R.string.bluetooth_connect_content);
                this.f54851p.setCenterEnterText(R.string.ok);
                this.f54851p.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.common.bluetoothpair.i
                    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                    public final void a(int i7) {
                        this.f54828a.d0(i7);
                    }
                });
                this.f54851p.setActionListener(new c());
                this.f54851p.show();
                if (!L(2)) {
                    D0(2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void H(Activity activity) {
        L.d("BluetoothAutoLinkHelper", "enableBlueTooth : " + this.f54854s + ", isOPPO = " + BackgroundStartUtil.isOppo());
        if (this.f54854s) {
            if (BluetoothUtil.isBlueToothOpen()) {
                this.f54854s = true;
                b0 b0VarM = h0.k(x.a()).m();
                if (b0VarM.n() && b0VarM.s0()) {
                    J0();
                    return;
                }
                return;
            }
            this.f54854s = false;
            try {
                activity.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 10001);
                L.d("BluetoothAutoLinkHelper", "enableBlueTooth by adapter ");
            } catch (Exception e7) {
                L.e("BluetoothAutoLinkHelper", e7);
            }
        }
    }

    public void I0(final Context context) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.o
            @Override // java.lang.Runnable
            public final void run() {
                p.h0(context);
            }
        });
    }

    public String J() {
        return this.f54848m.c();
    }

    public void J0() {
        try {
            BluetoothAdapter defaultBluetoothAdapter = BluetoothUtil.getDefaultBluetoothAdapter();
            if (defaultBluetoothAdapter != null && defaultBluetoothAdapter.isEnabled() && !defaultBluetoothAdapter.isDiscovering() && defaultBluetoothAdapter.getProfileConnectionState(2) != 2 && defaultBluetoothAdapter.getProfileConnectionState(1) != 2) {
                boolean zStartDiscovery = defaultBluetoothAdapter.startDiscovery();
                L.d("BluetoothAutoLinkHelper", "startDiscovery " + zStartDiscovery + ", isStartDiscoverable = " + this.f54853r);
                if (!zStartDiscovery || this.f54853r) {
                    return;
                }
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        p.i0();
                    }
                });
            }
        } catch (Exception e7) {
            L.e("BluetoothAutoLinkHelper", e7);
        }
    }

    public int K() {
        return this.f54850o;
    }

    public synchronized void K0() {
        try {
            b0 b0VarM = h0.k(x.a()).m();
            int i7 = (b0VarM.U0() && (OpenMirrorAppBridge.getImpl().isFloatMirror() || b0VarM.d0())) ? 16 : 8;
            L.d("BluetoothAutoLinkHelper", "toJumpOver jumpType = " + i7);
            D0(i7);
            j0();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean L(int i7) {
        return (this.f54836a & i7) == i7;
    }

    public Handler M() {
        return this.f54849n;
    }

    public boolean T() {
        BaseCoverLayout baseCoverLayoutT;
        Activity activityO = net.easyconn.carman.b.n().o();
        if ((activityO instanceof BaseActivity) && (baseCoverLayoutT = ((BaseActivity) activityO).t()) != null) {
            int childCount = baseCoverLayoutT.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                if (baseCoverLayoutT.getChildAt(i7) instanceof AutoPairCover) {
                    return true;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("is mAutoPairDialog showing ");
        MirrorFloatMirrorStandardDialog mirrorFloatMirrorStandardDialog = this.f54851p;
        sb.append(mirrorFloatMirrorStandardDialog != null && mirrorFloatMirrorStandardDialog.isShowing());
        L.d("BluetoothAutoLinkHelper", sb.toString());
        MirrorFloatMirrorStandardDialog mirrorFloatMirrorStandardDialog2 = this.f54851p;
        if (mirrorFloatMirrorStandardDialog2 != null && mirrorFloatMirrorStandardDialog2.isShowing()) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("is standardDialog Showing() ");
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = this.f54855t;
        sb2.append(mirrorStandardNoTitleDialog != null && mirrorStandardNoTitleDialog.isShowing());
        L.d("BluetoothAutoLinkHelper", sb2.toString());
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog2 = this.f54855t;
        return mirrorStandardNoTitleDialog2 != null && mirrorStandardNoTitleDialog2.isShowing();
    }

    public boolean W(String str) {
        BluetoothReceiver bluetoothReceiver = this.f54844i;
        if (bluetoothReceiver == null) {
            return false;
        }
        for (BluetoothDevice bluetoothDevice : bluetoothReceiver.d()) {
            if (bluetoothDevice != null && bluetoothDevice.getAddress().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean Y() {
        b0 b0VarM = h0.k(x.a()).m();
        boolean zN = b0VarM.n();
        boolean zW0 = b0VarM.w0();
        boolean z6 = (b0VarM.d0() || OpenMirrorAppBridge.getImpl().isFloatMirror()) && o0.z().T();
        boolean zM0 = b0VarM.m0();
        boolean zB = BlueToothPhoneTools.b();
        boolean zIsBlueToothHeadsetConnected = BluetoothUtil.isBlueToothHeadsetConnected();
        boolean zIsBlueToothA2DPConnected = BluetoothUtil.isBlueToothA2DPConnected();
        boolean zP = f2.b.e().p();
        boolean zX = X();
        boolean z7 = zN && (!zB && !zP && !zW0 && !z6 && !zM0);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isClientConnected", zB);
            jSONObject.put("isBlueToothHeadsetConnected", zIsBlueToothHeadsetConnected);
            jSONObject.put("isBlueToothA2DPConnected", zIsBlueToothA2DPConnected);
            jSONObject.put("isCloseBluetoothPair", zP);
            jSONObject.put("isVirtualMap", zW0);
            jSONObject.put("isMirrorMode", z6);
            jSONObject.put("isPhoneMusicAudioDownload2Car", zM0);
            jSONObject.put("isPxcConnecting", zN);
            jSONObject.put("isShow", z7);
            jSONObject.put("isPermissionGrantForAndroid12", zX);
            L.d("BluetoothAutoLinkHelper", "isShowFloatBluetoothCover() " + jSONObject.toString(2));
        } catch (JSONException e7) {
            L.e("BluetoothAutoLinkHelper", "isShowFloatBluetoothCover = " + e7);
        }
        if (!z7 || !zX) {
            return false;
        }
        if (!L(16) && !L(4)) {
            return true;
        }
        L.d("BluetoothAutoLinkHelper", "isShowFloatBluetoothCover showBluetoothDialogFlag:" + this.f54836a);
        return false;
    }

    public boolean Z() {
        return this.f54842g;
    }

    void k0() {
        L.d("BluetoothAutoLinkHelper", "notifyTimeOut");
        this.f54856u = 0;
        synchronized (this.f54857v) {
            try {
                Iterator it = this.f54857v.iterator();
                while (it.hasNext()) {
                    ((h) it.next()).onTimeOut();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Handler handler = this.f54846k;
        if (handler == null) {
            L.d("BluetoothAutoLinkHelper", "notifyTimeOut mHandler null");
        } else {
            handler.removeCallbacksAndMessages(null);
            this.f54846k.sendEmptyMessage(8);
        }
    }

    public void l0(int i7, int i8) {
        if (10001 != i7) {
            if (10008 == i7) {
                this.f54852q = true;
            }
        } else if (i8 != -1) {
            p0(null, -1, false);
        } else {
            this.f54849n.obtainMessage(4, this.f54848m).sendToTarget();
            L.p("BluetoothAutoLinkHelper", "onActivityResult = result OK");
        }
    }

    public void o0() {
        L.p("BluetoothAutoLinkHelper", "onEcDisconnected ");
        A();
        MirrorBasePresentation.m();
    }

    @Subscribe
    public void onEvent(g2.a aVar) {
        if (aVar.b() == 1005) {
            this.f54849n.removeMessages(7);
            if (aVar.a() instanceof d) {
                d dVar = (d) aVar.a();
                BluetoothDevice bluetoothDeviceA = dVar.a();
                if (dVar.b() != 0) {
                    if (1 == dVar.b()) {
                        p0(bluetoothDeviceA, -1, true);
                        return;
                    } else {
                        if (2 == dVar.b()) {
                            s0(bluetoothDeviceA, 0);
                            return;
                        }
                        return;
                    }
                }
                if (bluetoothDeviceA.getBondState() == 10) {
                    bluetoothDeviceA.fetchUuidsWithSdp();
                    try {
                        L.e("BluetoothAutoLinkHelper", "createBond " + bluetoothDeviceA);
                        r.b(bluetoothDeviceA.getClass(), bluetoothDeviceA);
                        return;
                    } catch (Exception unused) {
                        p0(bluetoothDeviceA, 0, false);
                        return;
                    }
                }
                if (bluetoothDeviceA.getBondState() == 12) {
                    try {
                        L.e("BluetoothAutoLinkHelper", "createBond 2 " + bluetoothDeviceA);
                        r.b(bluetoothDeviceA.getClass(), bluetoothDeviceA);
                    } catch (Exception e7) {
                        L.e("BluetoothAutoLinkHelper", e7);
                    }
                    L.e("BluetoothAutoLinkHelper", "onSuccess ");
                    s0(bluetoothDeviceA, 0);
                }
            }
        }
    }

    public void p0(BluetoothDevice bluetoothDevice, int i7, boolean z6) {
        g gVar;
        L.e("BluetoothAutoLinkHelper", "ECP_CAR_STATE_UNCONNECTED :  device = " + bluetoothDevice + ", action = " + i7);
        if (i7 == 0) {
            Handler handler = this.f54846k;
            if (handler != null) {
                this.f54846k.sendMessageDelayed(handler.obtainMessage(1, bluetoothDevice), 4000L);
                return;
            }
            return;
        }
        L.e("BluetoothAutoLinkHelper", "ECP_CAR_STATE_UNCONNECTED : mainHandler = " + this.f54849n);
        if (!BlueToothNoPairDialog.getCheckSatete(x.a()) && (gVar = this.f54849n) != null) {
            gVar.sendEmptyMessageDelayed(3, 200L);
        }
        m0();
        if (z6) {
            n0();
        }
    }

    public void q0(boolean z6) {
        BaseCoverLayout baseCoverLayoutT;
        if (z6) {
            return;
        }
        MirrorFloatMirrorStandardDialog mirrorFloatMirrorStandardDialog = this.f54851p;
        if (mirrorFloatMirrorStandardDialog != null) {
            mirrorFloatMirrorStandardDialog.dismiss();
        }
        Activity activityB = l2.g.b();
        if ((activityB instanceof BaseActivity) && (baseCoverLayoutT = ((BaseActivity) activityB).t()) != null) {
            baseCoverLayoutT.hideCoverByTag("AutoPairCover");
        }
        B();
    }

    public void r0(int i7, int[] iArr) {
        if (i7 != 10025 || iArr == null) {
            return;
        }
        for (int i8 : iArr) {
            if (i8 != 0) {
                p0(null, -1, false);
                return;
            }
        }
        I();
    }

    public void s0(BluetoothDevice bluetoothDevice, int i7) {
        if (i7 == 0) {
            G(bluetoothDevice);
        } else {
            m0();
            n0();
        }
    }

    public void u0() {
        L.d("BluetoothAutoLinkHelper", "openBluetoothSetting");
        Activity activityO = net.easyconn.carman.b.n().o();
        if (this.f54852q && (activityO instanceof BaseActivity) && l2.g.k()) {
            Intent intent = new Intent();
            intent.setAction("android.settings.BLUETOOTH_SETTINGS");
            try {
                activityO.startActivityForResult(intent, 10008);
                J0();
                C0(false);
            } catch (Throwable th) {
                L.e("BluetoothAutoLinkHelper", th);
            }
        }
    }

    public void v0(h hVar) {
        synchronized (this.f54857v) {
            this.f54857v.remove(hVar);
        }
        this.f54849n.postDelayed(new Runnable() { // from class: net.easyconn.carman.common.bluetoothpair.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f54827b.b0();
            }
        }, 100L);
    }

    public void w0(String str) {
        L.d("BluetoothAutoLinkHelper", "removeShowDialogMessage: " + str);
        Handler handler = this.f54846k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(3);
            MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = this.f54855t;
            if (mirrorStandardNoTitleDialog == null || !mirrorStandardNoTitleDialog.isShowing()) {
                return;
            }
            this.f54855t.dismiss();
            this.f54838c = true;
            L.d("BluetoothAutoLinkHelper", "set isDialogShowed = true");
        }
    }

    public void z(h hVar) {
        synchronized (this.f54857v) {
            if (hVar != null) {
                try {
                    if (!this.f54857v.contains(hVar)) {
                        this.f54857v.add(hVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void z0(s sVar) {
        f54834w = true;
        L.e("BluetoothAutoLinkHelper", "initAutoLink" + sVar + "\n");
        this.f54840e = 5;
        this.f54841f = 3;
        this.f54848m.a(sVar);
        if (this.f54846k == null) {
            HandlerThread handlerThread = new HandlerThread("connectThread");
            handlerThread.setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
            handlerThread.start();
            this.f54846k = new i(this, handlerThread.getLooper(), null);
        }
        this.f54846k.sendEmptyMessage(6);
    }
}
