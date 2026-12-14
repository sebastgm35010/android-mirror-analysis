package b3;

import android.content.Context;
import android.util.Log;
import android.widget.EditText;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f1711b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f1712c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static e f1713d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f1714a;

    public a() {
        try {
            this.f1714a = (e) d.class.newInstance();
        } catch (Exception unused) {
            Log.e("GoogleBridge", "not support ".concat("net.easyconn.carman.google.map.bridge.GoogleBridgeImpl"));
        }
    }

    public static e r() {
        if (f1713d == null) {
            synchronized (a.class) {
                try {
                    if (f1713d == null) {
                        f1713d = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f1713d;
    }

    @Override // b3.e
    public void a(EditText editText) {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.a(editText);
        }
    }

    @Override // b3.e
    public void b() {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // b3.e
    public void c(int i7) {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.c(i7);
        }
    }

    @Override // b3.e
    public void d() {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // b3.e
    public void e() {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // b3.e
    public void f(Context context) {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.f(context);
        }
    }

    @Override // b3.e
    public boolean g() {
        e eVar = this.f1714a;
        if (eVar != null) {
            return eVar.g();
        }
        return false;
    }

    @Override // b3.e
    public boolean h() {
        e eVar = this.f1714a;
        if (eVar != null) {
            return eVar.h();
        }
        return false;
    }

    @Override // b3.e
    public void i(ArrayList arrayList) {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.i(arrayList);
        }
    }

    @Override // b3.e
    public void j() {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.j();
        }
    }

    @Override // b3.e
    public boolean k(Context context) {
        e eVar = this.f1714a;
        if (eVar != null) {
            return eVar.k(context);
        }
        return false;
    }

    @Override // b3.e
    public int l() {
        e eVar = this.f1714a;
        if (eVar != null) {
            return eVar.l();
        }
        return 0;
    }

    @Override // b3.e
    public boolean m() {
        e eVar = this.f1714a;
        if (eVar != null) {
            return eVar.m();
        }
        return true;
    }

    @Override // b3.e
    public void n(boolean z6, Context context) {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.n(z6, context);
        }
    }

    @Override // b3.e
    public int o() {
        e eVar = this.f1714a;
        if (eVar != null) {
            return eVar.o();
        }
        return 0;
    }

    @Override // b3.e
    public void p() {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.p();
        }
    }

    @Override // b3.e
    public void q(f fVar) {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.q(fVar);
        }
    }

    @Override // b3.e
    public void showToast(String str) {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.showToast(str);
        }
    }

    @Override // b3.e
    public void startNavigation() {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.startNavigation();
        }
    }

    @Override // b3.e
    public void stopNavigation() {
        e eVar = this.f1714a;
        if (eVar != null) {
            eVar.stopNavigation();
        }
    }

    @Override // b3.e
    public boolean supportCarInput() {
        e eVar = this.f1714a;
        if (eVar != null) {
            return eVar.supportCarInput();
        }
        return false;
    }
}
