package l2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import java.util.Set;
import java.util.Vector;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class v {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static v f53306k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f53307a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f53309c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TelephonyManager f53312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f53313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f53314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f53315i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Vector f53308b = new Vector();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53310d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f53311e = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f53316j = false;

    private final class b extends PhoneStateListener {
        private b() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i7, String str) {
            L.d("PhoneListenerUtils", String.format("api:%s onCallStateChanged() state:%s, %s", Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i7), (str == null || str.length() <= 0) ? "not has number" : "has number"));
            v.this.f53309c = str;
            if (i7 == 0) {
                L.d("PhoneListenerUtils", "CALL_STATE_IDLE");
                v.this.f53310d = false;
                v.this.f53311e = false;
                v.this.j();
                return;
            }
            if (i7 == 1) {
                L.d("PhoneListenerUtils", "CALL_STATE_RINGING");
                v.this.f53310d = true;
                v.this.l();
            } else {
                if (i7 != 2) {
                    return;
                }
                L.d("PhoneListenerUtils", "CALL_STATE_OFFHOOK");
                v.this.f53311e = true;
                v.this.k();
            }
        }
    }

    private final class c extends TelephonyCallback implements TelephonyCallback.CallStateListener {
        private c() {
        }

        public void onCallStateChanged(int i7) {
            L.d("PhoneListenerUtils", String.format("api:%s (>=31) onCallStateChanged() state:%s", Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i7)));
            if (i7 == 0) {
                L.d("PhoneListenerUtils", "CALL_STATE_IDLE");
                v.this.f53310d = false;
                v.this.f53311e = false;
                v.this.j();
                return;
            }
            if (i7 == 1) {
                L.d("PhoneListenerUtils", "CALL_STATE_IDLE");
                v.this.f53310d = true;
                v.this.l();
            } else {
                if (i7 != 2) {
                    return;
                }
                L.d("PhoneListenerUtils", "CALL_STATE_IDLE");
                v.this.f53311e = true;
                v.this.k();
            }
        }
    }

    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            v.this.t(intent);
        }
    }

    private v(Context context) {
        this.f53307a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        for (i2.d dVar : new Vector(this.f53308b)) {
            if (dVar != null) {
                dVar.m();
            }
        }
        this.f53307a.sendBroadcast(new Intent().setAction("phone_end"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        for (i2.d dVar : new Vector(this.f53308b)) {
            if (dVar != null) {
                dVar.i(this.f53309c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        for (i2.d dVar : new Vector(this.f53308b)) {
            if (dVar != null) {
                dVar.h(this.f53309c);
            }
        }
    }

    public static v m(Context context) {
        if (f53306k == null) {
            synchronized (v.class) {
                try {
                    if (f53306k == null) {
                        f53306k = new v(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f53306k;
    }

    private TelephonyManager n() {
        Context context;
        if (this.f53312f == null && (context = this.f53307a) != null) {
            this.f53312f = (TelephonyManager) context.getApplicationContext().getSystemService(PalaceGridItemLocal.KEY_PHONE);
        }
        return this.f53312f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        TelephonyManager telephonyManagerN = n();
        if (telephonyManagerN != null) {
            if (this.f53307a.getApplicationInfo().targetSdkVersion < 31 || Build.VERSION.SDK_INT < 31) {
                if (this.f53313g == null) {
                    this.f53313g = new b();
                }
                telephonyManagerN.listen(this.f53313g, 32);
                this.f53316j = true;
            } else if (this.f53307a.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                if (this.f53314h == null) {
                    this.f53314h = new c();
                }
                telephonyManagerN.registerTelephonyCallback(this.f53307a.getMainExecutor(), this.f53314h);
                if (this.f53315i == null) {
                    this.f53315i = new d();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PHONE_STATE");
                    intentFilter.addAction("android.intent.action.NEW_OUTGOING_CALL");
                    this.f53307a.registerReceiver(this.f53315i, intentFilter, 2);
                    this.f53316j = true;
                } else {
                    this.f53316j = false;
                    L.d("PhoneListenerUtils", "not have permission READ_PHONE_STATE");
                }
            }
            L.d("PhoneListenerUtils", "startListener");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        TelephonyManager telephonyManagerN = n();
        if (telephonyManagerN != null) {
            if (this.f53307a.getApplicationInfo().targetSdkVersion < 31 || Build.VERSION.SDK_INT < 31) {
                b bVar = this.f53313g;
                if (bVar != null) {
                    telephonyManagerN.listen(bVar, 0);
                    this.f53313g = null;
                }
            } else {
                c cVar = this.f53314h;
                if (cVar != null) {
                    telephonyManagerN.unregisterTelephonyCallback(cVar);
                    this.f53314h = null;
                }
                d dVar = this.f53315i;
                if (dVar != null) {
                    this.f53307a.unregisterReceiver(dVar);
                    this.f53315i = null;
                }
            }
            L.d("PhoneListenerUtils", "stopListen");
            this.f53316j = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(Intent intent) {
        Set<String> setKeySet;
        L.w("PhoneListenerUtils", "action: " + intent.getAction());
        Bundle extras = intent.getExtras();
        if (extras == null || (setKeySet = extras.keySet()) == null || setKeySet.size() <= 0) {
            L.w("PhoneListenerUtils", "extras null");
            return;
        }
        for (String str : setKeySet) {
            L.v("PhoneListenerUtils", "key:" + str + " value:" + extras.get(str));
        }
    }

    public synchronized void i(i2.d dVar) {
        if (!this.f53308b.contains(dVar)) {
            this.f53308b.add(dVar);
        }
    }

    public boolean o() {
        return this.f53310d;
    }

    public boolean p() {
        return this.f53311e;
    }

    public boolean q() {
        return this.f53310d || this.f53311e;
    }

    public synchronized void u(i2.d dVar) {
        this.f53308b.remove(dVar);
    }

    public void v() {
        net.easyconn.carman.j.p(new Runnable() { // from class: l2.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f53304b.r();
            }
        });
    }

    public void w() {
        net.easyconn.carman.j.p(new Runnable() { // from class: l2.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f53305b.s();
            }
        });
        this.f53308b.clear();
    }
}
