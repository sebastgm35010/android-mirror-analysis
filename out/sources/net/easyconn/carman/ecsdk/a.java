package net.easyconn.carman.ecsdk;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.response.ProjectConfigResponse;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f55213d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile a f55214e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.a f55215a = new t2.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NetworkReceiver.a f55216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55217c;

    /* JADX INFO: renamed from: net.easyconn.carman.ecsdk.a$a, reason: collision with other inner class name */
    class C0284a implements v2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f55218a;

        C0284a(Context context) {
            this.f55218a = context;
        }

        @Override // v2.a
        public void onError(int i7, String str) {
            L.d("SDKDispatcher", "onError message" + str);
            if (a.this.f55215a.a() == null && i7 != -100) {
                a.this.f55215a.d(ProjectConfigResponse.convert2Object(SpUtil.getString(x.a(), a.this.f55217c, "")));
            }
            a.this.f(i7, str);
        }

        @Override // v2.a
        public void onSuccess() {
            L.d("SDKDispatcher", "onSuccess mCacheConfig = " + a.this.f55215a.a());
            if (a.this.f55215a.a() == null || a.this.f55215a.a().size() <= 2) {
                a.this.f55215a.d(ProjectConfigResponse.convert2Object(SpUtil.getString(this.f55218a, a.this.f55217c, "")));
            }
            a.this.g();
        }
    }

    private static class b implements NetworkReceiver.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u2.b f55220a;

        public b(u2.b bVar) {
            this.f55220a = bVar;
        }

        @Override // net.easyconn.carman.ecsdk.NetworkReceiver.a
        public boolean a() {
            L.e("SDKDispatcher", "onConnect isIsFirstInitHttpConfig  = " + u2.b.e());
            if (!u2.b.e()) {
                return true;
            }
            j.i().g(this.f55220a, 1000);
            return true;
        }
    }

    private a() {
    }

    private void e(int i7, String str) {
        List<v2.a> list = f55213d;
        synchronized (list) {
            try {
                for (v2.a aVar : list) {
                    L.d("SDKDispatcher", "callBackFail callBack = " + aVar);
                    if (aVar != null) {
                        aVar.onError(i7, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i7, String str) {
        List<v2.a> list = f55213d;
        synchronized (list) {
            try {
                for (v2.a aVar : list) {
                    L.d("SDKDispatcher", "callBackFailAndClear callBack = " + aVar);
                    if (aVar != null) {
                        aVar.onError(i7, str);
                    }
                }
                f55213d.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        List<v2.a> list = f55213d;
        synchronized (list) {
            try {
                for (v2.a aVar : list) {
                    L.d("SDKDispatcher", "callBackSuccess callBack = " + aVar);
                    if (aVar != null) {
                        aVar.onSuccess();
                    }
                }
                f55213d.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static a i() {
        if (f55214e == null) {
            synchronized (a.class) {
                try {
                    if (f55214e == null) {
                        f55214e = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f55214e;
    }

    public void h(u2.a aVar) {
        Application applicationA = x.a();
        if (!TextUtils.isEmpty(SpUtil.getString(applicationA, this.f55217c, ""))) {
            if (k()) {
                L.d("SDKDispatcher", "firstInit sdkKey valid");
                if (aVar != null) {
                    aVar.c();
                    return;
                }
                return;
            }
            L.d("SDKDispatcher", "firstInit sdkKey invalid");
            if (aVar != null) {
                aVar.b();
                return;
            }
            return;
        }
        boolean zE = u2.b.e();
        if (aVar != null) {
            aVar.a();
        }
        String string = SpUtil.getString(applicationA, this.f55217c, "");
        L.d("SDKDispatcher", "firstInit sdkKey empty isIsFirstInitHttpConfig = " + zE + ", sdkKey = " + string);
        if (zE) {
            j(aVar);
        } else if (TextUtils.isEmpty(string)) {
            List list = f55213d;
            synchronized (list) {
                list.add(aVar);
            }
        }
    }

    public void j(v2.a aVar) {
        if (aVar != null) {
            List list = f55213d;
            synchronized (list) {
                list.add(aVar);
            }
        }
        Application applicationA = x.a();
        u2.b bVar = new u2.b(this.f55217c, new C0284a(applicationA), this.f55215a.b());
        if (NetUtils.isOpenNetWorkByTry(applicationA)) {
            j.i().f(bVar);
            return;
        }
        if (!this.f55215a.c()) {
            e(-100, "no network");
        }
        L.d("SDKDispatcher", "register");
        if (this.f55216b == null) {
            this.f55216b = new b(bVar);
        }
        NetworkReceiver.a().e(this.f55216b);
    }

    public boolean k() {
        return this.f55215a.c();
    }

    public void l(String str) {
        Application applicationA = x.a();
        this.f55217c = str;
        this.f55215a.d(ProjectConfigResponse.convert2Object(SpUtil.getString(applicationA, str, "")));
        L.d("SDKDispatcher", "mCacheConfig = " + this.f55215a);
    }
}
