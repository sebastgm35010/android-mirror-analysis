package net.easyconn.carman.sdk_communication;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import j$.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.i1;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;

/* JADX INFO: loaded from: classes8.dex */
public class g implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f56934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f56935b;

    private static class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56936b = 5;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final Context f56937f0 = net.easyconn.carman.common.base.x.a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final b0 f56938g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final String f56939h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final String f56940i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private final String f56941j0;

        public a(b0 b0Var, String str, String str2, String str3, String str4) {
            this.f56938g0 = b0Var;
            this.f56941j0 = str + FileUtils.FILE_EXTENSION_SEPARATOR + str2;
            this.f56939h0 = str3;
            this.f56940i0 = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (g.l(this.f56937f0)) {
                    int i7 = this.f56936b;
                    this.f56936b = i7 - 1;
                    if (i7 > 0) {
                        if (TextUtils.isEmpty(w0.b())) {
                            a0 a0VarL = h0.k(this.f56937f0).l();
                            if (!a0VarL.n() || !a0VarL.D()) {
                                net.easyconn.carman.j.i().g(this, 1000);
                                return;
                            }
                        }
                        String strI = w0.i(String.format("cmd=checkstatus&hardware_id=%s&password=%s&client_set=%s", g.k(this.f56941j0), g.k(this.f56939h0), g.k(this.f56940i0)));
                        if (TextUtils.isEmpty(strI)) {
                            return;
                        }
                        L.e("CarActivateCallBack", "checkstatus resp:" + strI);
                        w0.d dVarH = w0.h(strI);
                        if (dVarH != null) {
                            j4.m mVar = new j4.m(this.f56937f0);
                            mVar.c(this.f56941j0);
                            mVar.d(dVarH.f57123c);
                            String str = dVarH.f57121a;
                            if (str != null) {
                                if (str.hashCode() == 49 && str.equals("1")) {
                                    mVar.e(true);
                                    mVar.a(0);
                                    mVar.b("");
                                    this.f56938g0.e(mVar);
                                    return;
                                }
                                mVar.e(false);
                                mVar.a(Integer.parseInt(dVarH.f57121a));
                                mVar.b(dVarH.f57122b);
                                this.f56938g0.e(mVar);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                L.e("CarActivateCallBack", th);
                net.easyconn.carman.k.a(th);
            }
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56942b = 5;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final Context f56943f0 = net.easyconn.carman.common.base.x.a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final b0 f56944g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final String f56945h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final String f56946i0;

        public b(b0 b0Var, String str, String str2) {
            this.f56944g0 = b0Var;
            this.f56945h0 = str;
            this.f56946i0 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strK;
            try {
                if (g.l(this.f56943f0)) {
                    int i7 = this.f56942b;
                    this.f56942b = i7 - 1;
                    if (i7 > 0) {
                        if (TextUtils.isEmpty(w0.b())) {
                            a0 a0VarL = h0.k(this.f56943f0).l();
                            if (!a0VarL.n() || !a0VarL.D()) {
                                net.easyconn.carman.j.i().g(this, 1000);
                                return;
                            }
                        }
                        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = this.f56944g0.M();
                        if (ecp_c2p_client_infoM != null) {
                            strK = g.k(ecp_c2p_client_infoM.t() + FileUtils.FILE_EXTENSION_SEPARATOR + ecp_c2p_client_infoM.w());
                        } else {
                            strK = "";
                        }
                        String strI = w0.i(String.format("cmd=onlinecheck&hardware_id=%s&client_set=%s&sn=%s&conn_phone_imei=%s&conn_phone_model=%s", strK, g.k(this.f56945h0), g.k(this.f56946i0), g.k(f2.a.g(this.f56943f0)), g.k(Build.MODEL)));
                        if (TextUtils.isEmpty(strI)) {
                            L.e("CarActivateCallBack", "certInfo is null");
                        } else {
                            L.e("CarActivateCallBack", "onlinecheck resp:" + strI);
                            w0.d dVarH = w0.h(strI);
                            if (dVarH != null) {
                                j4.n nVar = new j4.n(this.f56943f0);
                                nVar.e(this.f56946i0);
                                if (dVarH.f57121a != null) {
                                    i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "CHECK_SN-" + dVarH.f57121a);
                                    nVar.c(dVarH.f57123c);
                                    String str = dVarH.f57121a;
                                    if (str.hashCode() == 49 && str.equals("1")) {
                                        nVar.d(true);
                                        nVar.a(0);
                                        nVar.b("");
                                        this.f56944g0.e(nVar);
                                        return;
                                    }
                                    nVar.d(false);
                                    nVar.a(Integer.parseInt(dVarH.f57121a));
                                    nVar.b(dVarH.f57122b);
                                    this.f56944g0.e(nVar);
                                    return;
                                }
                            } else {
                                L.e("CarActivateCallBack", "certInfo.status is null");
                            }
                        }
                    }
                }
                j4.n nVar2 = new j4.n(this.f56943f0);
                nVar2.d(true);
                nVar2.e(this.f56946i0);
                nVar2.a(Integer.parseInt("-100"));
                nVar2.b("Network Not Available");
                this.f56944g0.e(nVar2);
                i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "CHECK_SN--100");
            } catch (Throwable th) {
                L.e("CarActivateCallBack", th);
                j4.n nVar3 = new j4.n(this.f56943f0);
                nVar3.d(true);
                nVar3.e(this.f56946i0);
                nVar3.a(Integer.parseInt("-101"));
                nVar3.b(th.getMessage());
                this.f56944g0.e(nVar3);
                net.easyconn.carman.k.a(th);
                i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "CHECK_SN-" + th.getMessage());
            }
        }
    }

    private static class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56947b = 5;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final Context f56948f0 = net.easyconn.carman.common.base.x.a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final b0 f56949g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final String f56950h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final String f56951i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private final String f56952j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private final String f56953k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private final String f56954l0;

        public c(b0 b0Var, String str, String str2, String str3, String str4, String str5, String str6) {
            this.f56949g0 = b0Var;
            this.f56952j0 = str + FileUtils.FILE_EXTENSION_SEPARATOR + str2;
            this.f56950h0 = str3;
            this.f56951i0 = str4;
            this.f56953k0 = str5;
            this.f56954l0 = str6;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (g.l(this.f56948f0)) {
                    int i7 = this.f56947b;
                    this.f56947b = i7 - 1;
                    if (i7 > 0) {
                        if (TextUtils.isEmpty(w0.b())) {
                            a0 a0VarL = h0.k(this.f56948f0).l();
                            if (!a0VarL.n() || !a0VarL.D()) {
                                net.easyconn.carman.j.i().g(this, 1000);
                                return;
                            }
                        }
                        String strI = w0.i(String.format("cmd=downloadcert&hardware_id=%s&password=%s&client_set=%s&version=%s&sn=%s", g.k(this.f56952j0), g.k(this.f56950h0), g.k(this.f56951i0), g.k(this.f56953k0), g.k(this.f56954l0.replace("-", "").toUpperCase())));
                        if (TextUtils.isEmpty(strI)) {
                            L.e("CarActivateCallBack", "certInfo is null");
                        } else {
                            L.e("CarActivateCallBack", "downloadcert resp:" + strI);
                            w0.d dVarH = w0.h(strI);
                            if (dVarH != null) {
                                j4.p pVar = new j4.p(this.f56948f0);
                                pVar.c(this.f56952j0);
                                if (dVarH.f57121a != null) {
                                    i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "DOWNLOAD-" + dVarH.f57121a);
                                    pVar.d(dVarH.f57123c);
                                    String str = dVarH.f57121a;
                                    if (str.hashCode() == 49 && str.equals("1")) {
                                        pVar.f(true);
                                        pVar.a(0);
                                        pVar.b("");
                                        pVar.e(dVarH.f57122b);
                                        this.f56949g0.e(pVar);
                                        return;
                                    }
                                    pVar.f(false);
                                    pVar.a(Integer.parseInt(dVarH.f57121a));
                                    pVar.b(dVarH.f57122b);
                                    this.f56949g0.e(pVar);
                                    this.f56949g0.f57155m.y0(dVarH.f57121a);
                                    return;
                                }
                            } else {
                                L.e("CarActivateCallBack", "certInfo.status is null");
                            }
                        }
                    }
                }
                i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "DOWNLOAD--100");
            } catch (Throwable th) {
                L.e("CarActivateCallBack", th);
                i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "DOWNLOAD-" + th.getMessage());
                net.easyconn.carman.k.a(th);
            }
        }
    }

    private static class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56955b = 5;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final Context f56956f0 = net.easyconn.carman.common.base.x.a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final b0 f56957g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final String f56958h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final String f56959i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private final String f56960j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private final String f56961k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private final String f56962l0;

        public d(b0 b0Var, String str, String str2, String str3, String str4, String str5) {
            this.f56957g0 = b0Var;
            this.f56960j0 = str + FileUtils.FILE_EXTENSION_SEPARATOR + str2;
            this.f56958h0 = str3;
            this.f56959i0 = str4;
            this.f56961k0 = str5;
            this.f56962l0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (g.l(this.f56956f0)) {
                    int i7 = this.f56955b;
                    this.f56955b = i7 - 1;
                    if (i7 > 0) {
                        if (TextUtils.isEmpty(w0.b())) {
                            a0 a0VarL = h0.k(this.f56956f0).l();
                            if (!a0VarL.n() || !a0VarL.D()) {
                                net.easyconn.carman.j.i().g(this, 1000);
                                return;
                            }
                        }
                        String strK = g.k(this.f56960j0);
                        String strK2 = g.k(this.f56958h0);
                        String strK3 = g.k(this.f56959i0);
                        String strK4 = g.k(this.f56961k0);
                        String strK5 = g.k(f2.a.g(this.f56956f0));
                        String strI = w0.i(String.format("cmd=reg&hardware_id=%s&password=%s&client_set=%s&version=%s&reg_phone_imei=%s", strK, strK2, strK3, strK4, strK5));
                        if (!TextUtils.isEmpty(strI)) {
                            L.e("CarActivateCallBack", "reg resp:" + strI);
                            w0.d dVarH = w0.h(strI);
                            if (dVarH != null) {
                                String strI2 = w0.i(String.format("cmd=getalllicensecount&reg_phone_imei=%s&model_id=%s", strK5, g.k(this.f56962l0)));
                                L.e("CarActivateCallBack", "getalllicensecount resp:" + strI2);
                                w0.d dVarH2 = w0.h(strI2);
                                j4.b0 b0Var = new j4.b0(this.f56956f0);
                                b0Var.c(this.f56960j0);
                                if (dVarH.f57121a != null) {
                                    i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "REGISTER-" + dVarH.f57121a);
                                    String str = dVarH.f57121a;
                                    if (str.hashCode() == 49 && str.equals("1")) {
                                        b0Var.f(true);
                                        b0Var.a(0);
                                        b0Var.d(dVarH.f57123c);
                                        if (dVarH2 != null) {
                                            if ("1".equalsIgnoreCase(dVarH2.f57121a)) {
                                                String str2 = dVarH2.f57122b;
                                                if (str2 != null) {
                                                    String[] strArrSplit = str2.split(":");
                                                    if (strArrSplit.length == 2) {
                                                        b0Var.b(strArrSplit[1]);
                                                    } else {
                                                        b0Var.b(dVarH2.f57121a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + dVarH2.f57122b);
                                                    }
                                                }
                                            } else {
                                                b0Var.b(dVarH2.f57121a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + dVarH2.f57122b);
                                            }
                                        }
                                        b0Var.e(dVarH.f57122b);
                                        this.f56957g0.e(b0Var);
                                        return;
                                    }
                                    b0Var.f(false);
                                    b0Var.a(Integer.parseInt(dVarH.f57121a));
                                    String str3 = dVarH.f57122b;
                                    if (dVarH2 != null) {
                                        str3 = str3 + "\nstatus:" + dVarH2.f57121a + "\n" + dVarH2.f57122b;
                                    }
                                    b0Var.b(str3);
                                    this.f56957g0.e(b0Var);
                                    this.f56957g0.f57155m.y0(dVarH.f57121a);
                                    return;
                                }
                                L.e("CarActivateCallBack", "certInfo.status is null");
                            } else {
                                L.e("CarActivateCallBack", "certInfo is null");
                            }
                        }
                    }
                }
                i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "REGISTER--100");
            } catch (Throwable th) {
                L.e("CarActivateCallBack", th);
                i1.onAction(h2.a.ECP_C2P_SAE_LICENSE, "REGISTER-" + th.getMessage());
                net.easyconn.carman.k.a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(String str) {
        return URLEncoder.encode(str, StandardCharsets.UTF_8.name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(Context context) {
        return NetUtils.isOpenNetWork(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(String str, String str2, String str3, String str4) {
        this.f56935b.b(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(String str, String str2) {
        this.f56935b.d(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f56935b.c(str, str2, str3, str4, str5, str6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str, String str2, String str3, String str4, String str5) {
        this.f56935b.a(str, str2, str3, str4, str5);
    }

    @Override // net.easyconn.carman.sdk_communication.o
    public void a(final String str, final String str2, final String str3, final String str4, final String str5) {
        if (this.f56935b != null) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.sdk_communication.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56903b.p(str, str2, str3, str4, str5);
                }
            });
        } else {
            net.easyconn.carman.j.r(new d(this.f56934a, str, str2, str3, str4, str5));
        }
    }

    @Override // net.easyconn.carman.sdk_communication.o
    public void b(final String str, final String str2, final String str3, final String str4) {
        if (this.f56935b != null) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.sdk_communication.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56913b.m(str, str2, str3, str4);
                }
            });
        } else {
            net.easyconn.carman.j.r(new a(this.f56934a, str, str2, str3, str4));
        }
    }

    @Override // net.easyconn.carman.sdk_communication.o
    public void c(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        if (this.f56935b != null) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.sdk_communication.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56920b.o(str, str2, str3, str4, str5, str6);
                }
            });
        } else {
            net.easyconn.carman.j.r(new c(this.f56934a, str, str2, str3, str4, str5, str6));
        }
    }

    @Override // net.easyconn.carman.sdk_communication.o
    public void d(final String str, final String str2) {
        if (this.f56935b != null) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.sdk_communication.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56909b.n(str, str2);
                }
            });
        } else {
            net.easyconn.carman.j.r(new b(this.f56934a, str, str2));
        }
    }

    void q(b0 b0Var) {
        this.f56934a = b0Var;
    }
}
