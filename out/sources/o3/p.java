package o3;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import javax.jmdns.impl.constants.DNSConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class p {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Handler f59135w = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f59136a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BluetoothGatt f59139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BluetoothDevice f59140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f59141f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r3.a f59143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Handler f59144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Handler f59145j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private s3.a f59147l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final r f59152q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private e f59156u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f59137b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f59138c = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f59142g = 23;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f59146k = 25;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final t f59148m = new t();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f59149n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f59150o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59151p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f59153r = 5000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f59154s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f59155t = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g.a f59157v = new c();

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 1) {
                if (message.obj instanceof BluetoothGattCharacteristic) {
                    boolean zB = p.this.f59148m.b();
                    t3.h.a("handleMessage isWaitingWriteFinish ：" + zB);
                    if (zB) {
                        p.this.f59148m.k(false);
                    }
                    q3.m mVar = new q3.m();
                    mVar.a(h.b(p.this.f59136a));
                    t3.h.a("handleMessage phoneInfo ： " + new Gson().toJson(mVar));
                    p.this.f59148m.c((BluetoothGattCharacteristic) message.obj, o3.d.f(mVar), p.this.s((BluetoothGattCharacteristic) message.obj));
                    return;
                }
                return;
            }
            if (i7 != 2) {
                return;
            }
            t3.h.a("  handleMessage  needVerify = " + p.this.f59150o);
            if (p.this.f59140e == null) {
                t3.h.b("verifyOldRunnable connectedDevice null");
                return;
            }
            if (p.this.f59150o) {
                p.this.f59149n = 2;
                p pVar = p.this;
                pVar.M(pVar.f59140e);
            }
            if (p.this.f59143h != null) {
                t3.h.a("  handleMessage  needVerify = " + p.this.f59150o);
                p.this.f59143h.onBleHandShakeResponse(null, p.this.f59152q.c());
                p.this.f59143h.onReceiveNaviHud(true, 53, 0);
            }
        }
    }

    class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BluetoothDevice f59159a;

        b(BluetoothDevice bluetoothDevice) {
            this.f59159a = bluetoothDevice;
        }

        @Override // o3.m.a
        /* JADX INFO: renamed from: i */
        public void g(int i7, String str, Throwable th) {
            t3.h.b(" verifyOld onFailure message = " + str);
            p.this.f59138c.put(this.f59159a.getAddress(), Integer.valueOf(i7));
            if (p.this.f59143h != null) {
                p.this.f59143h.verifyResult(false, str);
            }
        }

        @Override // o3.m.a
        /* JADX INFO: renamed from: j */
        public void h(JSONObject jSONObject) {
            t3.h.a(" verifyOld onSuccess");
            p.this.f59138c.put(this.f59159a.getAddress(), 0);
            if (p.this.f59143h != null) {
                p.this.f59143h.verifyResult(true, null);
            }
        }
    }

    class c implements g.a {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(int i7, byte[] bArr, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            if (p.this.f59143h != null) {
                t3.h.a("onReceiveCommand:" + i7);
                if (i7 == 1) {
                    p.this.f59143h.onReceiveSyncTime();
                }
                if (i7 == 2) {
                    p.this.f59143h.onReceiveQueryWeather();
                    return;
                }
                if (i7 == 3) {
                    p.this.f59143h.onReceiveLocation();
                    return;
                }
                if (i7 == 4) {
                    p.this.f59143h.d();
                    return;
                }
                if (i7 == 5) {
                    p.this.f59143h.g();
                    return;
                }
                if (i7 == 7) {
                    p.this.f59143h.onReceiveQueryAltitude();
                    return;
                }
                if (i7 == 8) {
                    p.this.f59143h.a();
                    return;
                }
                if (i7 == 20) {
                    Map mapF = o3.e.f(bArr);
                    t3.h.a("COMMAND_NAVI_HUD  temp= " + new Gson().toJson(mapF));
                    boolean z6 = p.this.E((Integer) mapF.get("hudOpened")) == 1;
                    int iE = p.this.E((Integer) mapF.get("maxNaviIcon"));
                    p pVar = p.this;
                    pVar.f59155t = pVar.E((Integer) mapF.get("function"));
                    if (p.this.f59143h != null) {
                        p.this.f59143h.onReceiveNaviHud(z6, iE, p.this.f59155t);
                        return;
                    }
                    return;
                }
                if (i7 == 32) {
                    p.this.f59143h.onReceiveCallConfig(o3.e.b(bArr));
                    return;
                }
                if (i7 == 80) {
                    t3.h.a("Command.COMMAND_EC_BTP_REQUEST_BUILD_NET:" + new String(bArr, StandardCharsets.UTF_8));
                    p pVar2 = p.this;
                    o3.c.c(bArr);
                    pVar2.u(null);
                    return;
                }
                if (i7 == 34) {
                    q3.b bVarA = o3.e.a(bArr, false);
                    if (bVarA != null) {
                        p.this.f59154s = false;
                        p.this.f59143h.h(bVarA);
                        return;
                    }
                    return;
                }
                if (i7 == 35) {
                    p.this.f59143h.c();
                    return;
                }
                if (i7 == 82) {
                    p.this.f59143h.e();
                    return;
                }
                if (i7 == 83) {
                    p.this.f59143h.onReceiveEcBtpNotifyCarNetInfo(o3.c.e(bArr));
                    return;
                }
                switch (i7) {
                    case 48:
                        p.this.x(bluetoothGattCharacteristic, o3.e.d(bArr));
                        break;
                    case 49:
                        p.this.f59143h.onReceiveVanReportSupportMode();
                        break;
                    case 50:
                        p.this.f59143h.b(o3.c.k(bArr));
                        break;
                    case 51:
                        p.this.f59143h.i(o3.c.k(bArr));
                        break;
                    case 52:
                        p.this.f59143h.f();
                        break;
                    case 53:
                        p.this.f59143h.onReceiveConsumeOilHistory(o3.c.j(bArr));
                        break;
                    default:
                        switch (i7) {
                            case 85:
                                p.this.f59143h.onReceiveQueryTime();
                                break;
                            case 86:
                                p.this.f59143h.onReceiveQueryWeatherNew();
                                break;
                            case 87:
                                p.this.f59143h.onReceiveQueryGps();
                                break;
                            case 88:
                                q3.f fVarE = o3.e.e(bArr);
                                if (fVarE.a() > 0) {
                                    p.this.D(fVarE.a());
                                }
                                if (fVarE instanceof q3.e) {
                                    q3.e eVar = (q3.e) fVarE;
                                    eVar.h(t3.g.a(eVar.g()));
                                }
                                p.this.x(bluetoothGattCharacteristic, fVarE);
                                break;
                            case 89:
                                p.this.x(bluetoothGattCharacteristic, o3.e.c(bArr));
                                break;
                            default:
                                switch (i7) {
                                    case 99:
                                        q3.b bVarA2 = o3.e.a(bArr, true);
                                        if (bVarA2 != null) {
                                            p.this.f59154s = true;
                                            p.this.f59143h.h(bVarA2);
                                        }
                                        break;
                                    case 100:
                                        t3.h.a("Command.COMMAND_CREATE_VIRTUAL_VIEW");
                                        p.this.f59143h.onReceiveCreateVirtualView(new String(bArr, 0, bArr.length, StandardCharsets.UTF_8));
                                        break;
                                    case 101:
                                        t3.h.a("Command.COMMAND_DESTROY_VIRTUAL_VIEW");
                                        p.this.f59143h.onReceiveDestroyVirtualView();
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
        }

        @Override // o3.g.a
        public void a(final BluetoothGattCharacteristic bluetoothGattCharacteristic, final int i7, final byte[] bArr) {
            p.f59135w.post(new Runnable() { // from class: o3.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59166b.c(i7, bArr, bluetoothGattCharacteristic);
                }
            });
        }
    }

    private class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && p.this.f59140e != null && p.this.f59149n == 2 && p.this.f59150o) {
                p.this.f59144i.removeMessages(2);
                p.this.f59144i.sendEmptyMessageDelayed(2, 5000L);
            }
        }

        /* synthetic */ e(p pVar, a aVar) {
            this();
        }
    }

    public p(Context context) {
        this.f59136a = context.getApplicationContext();
        this.f59152q = new r(context);
        F();
        HandlerThread handlerThread = new HandlerThread("ProtocolManagerWrapper");
        HandlerThread handlerThread2 = new HandlerThread("BleProtocolManagerWrapper");
        handlerThread.start();
        handlerThread2.start();
        this.f59145j = new Handler(handlerThread2.getLooper());
        this.f59144i = new a(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int E(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private void F() {
        if (this.f59156u == null) {
            this.f59156u = new e(this, null);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.f59136a.registerReceiver(this.f59156u, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte b7, String str) {
        q3.n nVar = new q3.n();
        nVar.c(b7);
        if (!TextUtils.isEmpty(str)) {
            nVar.d(str);
        }
        if (bluetoothGattCharacteristic != null) {
            this.f59148m.c(bluetoothGattCharacteristic, o3.d.j(nVar), s(bluetoothGattCharacteristic));
        }
    }

    private void r(final BluetoothGattCharacteristic bluetoothGattCharacteristic, final q3.f fVar) {
        new Thread(new Runnable() { // from class: o3.o
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f59132b.v(bluetoothGattCharacteristic, fVar);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g s(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        UUID uuid = bluetoothGattCharacteristic.getUuid();
        g gVar = (g) this.f59137b.get(uuid);
        if (gVar == null) {
            gVar = new g(bluetoothGattCharacteristic);
            gVar.k(this.f59157v);
            gVar.l(this.f59142g);
        }
        this.f59137b.put(uuid, gVar);
        return gVar;
    }

    private i1.e t(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.f fVar) {
        String strValueOf;
        i1.e eVar = new i1.e();
        String strC = fVar.c();
        if (fVar instanceof q3.e) {
            q3.e eVar2 = (q3.e) fVar;
            strValueOf = t3.g.a(eVar2.g());
            eVar2.h(strValueOf);
        } else {
            strValueOf = null;
        }
        if (fVar instanceof q3.c) {
            q3.c cVar = (q3.c) fVar;
            strValueOf = String.valueOf(cVar.h());
            if (cVar.g() != 1 && cVar.i() == 1) {
                H(bluetoothGattCharacteristic);
            }
        }
        eVar.j(2);
        eVar.h(strValueOf);
        eVar.l(strC);
        eVar.k(h.d());
        eVar.i(h.b(this.f59136a));
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.f fVar) throws Throwable {
        i1.d.f().a(t(bluetoothGattCharacteristic, fVar), new d(bluetoothGattCharacteristic, fVar));
    }

    void A(BluetoothDevice bluetoothDevice, List list, r3.b bVar) {
        this.f59148m.k(false);
        this.f59148m.j(false);
        String string = "";
        if (list.size() > 0 && list.get(0) != null) {
            string = ((UUID) list.get(0)).toString();
        }
        this.f59141f = string;
        this.f59140e = bluetoothDevice;
        this.f59155t = 0;
        this.f59148m.i(bluetoothDevice);
        t3.h.b("mConnectedDevice = " + this.f59140e);
        this.f59152q.d(bluetoothDevice.getAddress());
    }

    void B() {
        t3.h.a("onDisconnected");
        this.f59148m.k(false);
        this.f59148m.j(false);
        this.f59140e = null;
        this.f59139d = null;
        this.f59142g = 23;
        Iterator it = this.f59137b.values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).i();
        }
        this.f59137b.clear();
        this.f59148m.a();
        this.f59138c.clear();
        Handler handler = this.f59144i;
        if (handler != null) {
            handler.removeMessages(2);
        }
    }

    void C(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        this.f59139d = bluetoothGatt;
        this.f59148m.h(bluetoothGatt);
        this.f59148m.n(bluetoothGattCharacteristic);
        if (this.f59146k > 125) {
            try {
                Log.d("HudProtocolManagerWrapper", "requestConnectionPriority CONNECTION_PRIORITY_HIGH");
                this.f59139d.requestConnectionPriority(1);
            } catch (Exception e7) {
                Log.e("HudProtocolManagerWrapper", e7.getMessage());
            }
        }
        o3.a.f59093c = z6;
        G(bluetoothGattCharacteristic);
    }

    void D(int i7) {
        this.f59142g = i7;
        for (g gVar : this.f59137b.values()) {
            gVar.j(this.f59146k);
            gVar.l(i7);
        }
        this.f59148m.l(i7);
    }

    protected void G(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        t3.h.a("sendBleHandShake");
        this.f59144i.removeMessages(1);
        this.f59144i.sendMessageDelayed(this.f59144i.obtainMessage(1, bluetoothGattCharacteristic), 1000L);
        this.f59144i.removeMessages(2);
        this.f59144i.sendEmptyMessageDelayed(2, DNSConstants.SERVICE_INFO_TIMEOUT);
    }

    public void H(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        q3.i iVar = new q3.i();
        if (bluetoothGattCharacteristic == null) {
            t3.h.b("characteristic null");
            return;
        }
        iVar.d(t3.a.c());
        iVar.c(t3.i.b());
        this.f59148m.c(bluetoothGattCharacteristic, o3.d.d(iVar), s(bluetoothGattCharacteristic));
    }

    public void J(s3.a aVar) {
        this.f59147l = aVar;
        this.f59148m.f(aVar);
    }

    void K(int i7) {
        this.f59146k = i7;
        this.f59148m.g(i7);
    }

    public void L(r3.a aVar) {
        this.f59143h = aVar;
    }

    public void M(BluetoothDevice bluetoothDevice) {
        t3.h.a("verifyOld ");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("uuid", this.f59141f);
            jSONObject2.put("mac", bluetoothDevice.getAddress());
            jSONObject.put("context", jSONObject2);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        b bVar = new b(bluetoothDevice);
        m mVar = new m(this.f59136a);
        mVar.l(bVar);
        mVar.j("hud", jSONObject);
    }

    void N(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i7) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.d.a(i7), s(bluetoothGattCharacteristic));
    }

    void O(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.a aVar) {
        if (this.f59154s) {
            this.f59148m.c(bluetoothGattCharacteristic, o3.d.c(aVar), s(bluetoothGattCharacteristic));
        } else {
            this.f59148m.c(bluetoothGattCharacteristic, o3.d.b(aVar), s(bluetoothGattCharacteristic));
        }
    }

    public void P(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        if (z6) {
            this.f59148m.c(bluetoothGattCharacteristic, o3.b.a(), s(bluetoothGattCharacteristic));
        }
    }

    public void Q(BluetoothGattCharacteristic bluetoothGattCharacteristic, String str, String str2, String str3, String str4) {
        q3.l lVar = new q3.l(str, str2, str3, str4);
        t3.h.a("writeEcBtpRequestBuildNet   apInfo = " + new Gson().toJson(lVar));
        this.f59148m.c(bluetoothGattCharacteristic, o3.b.b(new Gson().toJson(lVar).getBytes(StandardCharsets.UTF_8)), s(bluetoothGattCharacteristic));
    }

    public void R(BluetoothGattCharacteristic bluetoothGattCharacteristic, String str, String str2, String str3, String str4, String str5) {
        q3.l lVar = new q3.l(str, str2, str3, str4, str5);
        t3.h.a("writeEcBtpRequestBuildNet   apInfo = " + new Gson().toJson(lVar));
        this.f59148m.c(bluetoothGattCharacteristic, o3.b.b(new Gson().toJson(lVar).getBytes(StandardCharsets.UTF_8)), s(bluetoothGattCharacteristic));
    }

    void S(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.j jVar) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.d.e(jVar), s(bluetoothGattCharacteristic));
    }

    void T(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.d.g(), s(bluetoothGattCharacteristic));
    }

    void U(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.k kVar) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.d.h(kVar, this.f59151p, p3.a.a(this.f59155t)), s(bluetoothGattCharacteristic));
    }

    public void V(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.b.c(Long.valueOf(System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset()))), s(bluetoothGattCharacteristic));
    }

    void W(BluetoothGattCharacteristic bluetoothGattCharacteristic, String str) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.d.i(str), s(bluetoothGattCharacteristic));
    }

    public void X(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.b.d(bArr), s(bluetoothGattCharacteristic));
    }

    void Y(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        this.f59148m.d(bluetoothGattCharacteristic, bArr, s(bluetoothGattCharacteristic));
    }

    void Z(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.o oVar) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.d.l(oVar), s(bluetoothGattCharacteristic));
    }

    void a0(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.o oVar) {
        this.f59148m.c(bluetoothGattCharacteristic, o3.d.m(oVar), s(bluetoothGattCharacteristic));
    }

    public void u(q3.g gVar) {
        if (this.f59143h == null) {
            t3.h.b("mReceiveCallback = null");
        } else {
            t3.h.b("info is null");
        }
    }

    public void w(boolean z6) {
        t3.h.a("  needVerifyBle  needVerify = " + z6);
        this.f59150o = z6;
    }

    public void x(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.f fVar) {
        t3.h.b("onBleHandShakeResponse " + new Gson().toJson(fVar));
        if (fVar != null) {
            this.f59149n = 3;
            if (fVar.b() == 48) {
                if (fVar instanceof q3.d) {
                    q3.d dVar = (q3.d) fVar;
                    if (dVar.g() != 0) {
                        this.f59144i.removeMessages(2);
                        BluetoothDevice bluetoothDevice = this.f59140e;
                        if (bluetoothDevice != null) {
                            this.f59152q.a(bluetoothDevice.getAddress());
                        }
                    }
                    if (!dVar.j() || this.f59143h == null) {
                        return;
                    }
                    t3.h.b("onBleHandShakeResponse 0x30 ble net");
                    this.f59143h.onBleHandShakeResponse(new Gson().toJson(fVar), this.f59152q.c());
                    return;
                }
                return;
            }
            if (fVar.b() == 88 && (fVar instanceof q3.e)) {
                this.f59144i.removeMessages(2);
                this.f59151p = true;
                BluetoothDevice bluetoothDevice2 = this.f59140e;
                if (bluetoothDevice2 != null) {
                    this.f59152q.a(bluetoothDevice2.getAddress());
                }
                r(bluetoothGattCharacteristic, fVar);
                if (this.f59143h != null) {
                    t3.h.b("onBleHandShakeResponse 0x58");
                    this.f59143h.onBleHandShakeResponse(new Gson().toJson(fVar), this.f59152q.c());
                    return;
                }
                return;
            }
            if (fVar.b() == 89 && (fVar instanceof q3.c)) {
                this.f59144i.removeMessages(2);
                this.f59151p = true;
                BluetoothDevice bluetoothDevice3 = this.f59140e;
                if (bluetoothDevice3 != null) {
                    this.f59152q.a(bluetoothDevice3.getAddress());
                }
                if (((q3.c) fVar).g() == 1) {
                    r(bluetoothGattCharacteristic, fVar);
                }
                if (this.f59143h != null) {
                    t3.h.b("onBleHandShakeResponse 0x59");
                    this.f59143h.onBleHandShakeResponse(new Gson().toJson(fVar), this.f59152q.c());
                }
            }
        }
    }

    void y(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        g gVarS = s(bluetoothGattCharacteristic);
        gVarS.f59107i = z6;
        gVarS.e(bluetoothGattCharacteristic.getValue());
    }

    void z(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.f59148m.k(false);
        this.f59148m.m(bluetoothGattCharacteristic);
    }

    private class d implements i1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BluetoothGattCharacteristic f59162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q3.f f59163b;

        d(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.f fVar) {
            this.f59162a = bluetoothGattCharacteristic;
            this.f59163b = fVar;
        }

        @Override // i1.a
        public void b(String str, String str2, String str3, String str4) {
            t3.h.a("onSendVerifyFail ");
            p.this.I(this.f59162a, (byte) 1, str2);
            p.this.f59148m.e(false);
            if (p.this.f59143h != null) {
                p.this.f59143h.verifyResult(false, str3 + "+" + str4);
            }
        }

        @Override // i1.a
        public void c() {
            t3.h.a("onSendVerifySuccess ");
            p.this.I(this.f59162a, (byte) 0, null);
            p.this.f59148m.e(true);
            if (p.this.f59143h != null) {
                p.this.f59143h.verifyResult(true, null);
            }
            q3.f fVar = this.f59163b;
            if (fVar instanceof q3.c) {
                q3.c cVar = (q3.c) fVar;
                if (cVar.g() == 1 || cVar.i() != 1) {
                    return;
                }
                p.this.H(this.f59162a);
            }
        }

        @Override // i1.a
        public void a() {
        }
    }
}
