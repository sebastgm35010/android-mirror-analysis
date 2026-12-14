package com.ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.common.primitives.SignedBytes;
import com.ta.utdid2.a.a.f;
import com.ta.utdid2.a.a.g;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f45808a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f45809e = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f45810k = ".UTSystemConfig" + File.separator + "Global";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.ta.utdid2.b.a.c f1345a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private d f1346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.ta.utdid2.b.a.c f45811b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f45813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f45814j;
    private Context mContext;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f45812h = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Pattern f1347b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    private c(Context context) {
        this.mContext = null;
        this.f1346a = null;
        this.f45813i = "xx_utdid_key";
        this.f45814j = "xx_utdid_domain";
        this.f1345a = null;
        this.f45811b = null;
        this.mContext = context;
        this.f45811b = new com.ta.utdid2.b.a.c(context, f45810k, "Alvin2", false, true);
        this.f1345a = new com.ta.utdid2.b.a.c(context, ".DataStorage", "ContextData", false, true);
        this.f1346a = new d();
        this.f45813i = String.format("K_%d", Integer.valueOf(g.a(this.f45813i)));
        this.f45814j = String.format("D_%d", Integer.valueOf(g.a(this.f45814j)));
    }

    public static c a(Context context) {
        if (context != null && f45808a == null) {
            synchronized (f45809e) {
                try {
                    if (f45808a == null) {
                        c cVar = new c(context);
                        f45808a = cVar;
                        cVar.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f45808a;
    }

    private boolean b(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f1347b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    private void c() throws Throwable {
        boolean z6;
        com.ta.utdid2.b.a.c cVar = this.f45811b;
        if (cVar != null) {
            if (g.m2446a(cVar.getString("UTDID2"))) {
                String string = this.f45811b.getString("UTDID");
                if (!g.m2446a(string)) {
                    f(string);
                }
            }
            boolean z7 = true;
            if (g.m2446a(this.f45811b.getString("DID"))) {
                z6 = false;
            } else {
                this.f45811b.remove("DID");
                z6 = true;
            }
            if (g.m2446a(this.f45811b.getString("EI"))) {
                z7 = z6;
            } else {
                this.f45811b.remove("EI");
            }
            if (!g.m2446a(this.f45811b.getString("SI"))) {
                this.f45811b.remove("SI");
            } else if (!z7) {
                return;
            }
            this.f45811b.commit();
        }
    }

    private void f(String str) throws Throwable {
        com.ta.utdid2.b.a.c cVar;
        if (b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() != 24 || (cVar = this.f45811b) == null) {
                return;
            }
            cVar.putString("UTDID2", str);
            this.f45811b.commit();
        }
    }

    private void g(String str) throws Throwable {
        com.ta.utdid2.b.a.c cVar;
        if (str == null || (cVar = this.f1345a) == null || str.equals(cVar.getString(this.f45813i))) {
            return;
        }
        this.f1345a.putString(this.f45813i, str);
        this.f1345a.commit();
    }

    private void h(String str) {
        String string;
        if (f() && b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                try {
                    string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                    string = null;
                }
                if (b(string)) {
                    return;
                }
                try {
                    Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                } catch (Exception unused2) {
                }
            }
        }
    }

    private void i(String str) {
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused) {
            string = null;
        }
        if (str.equals(string)) {
            return;
        }
        try {
            Settings.System.putString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp", str);
        } catch (Exception unused2) {
        }
    }

    private void j(String str) {
        if (!f() || str == null) {
            return;
        }
        i(str);
    }

    public synchronized String getValue() {
        String str = this.f45812h;
        if (str != null) {
            return str;
        }
        return h();
    }

    public synchronized String i() {
        String string;
        boolean z6;
        String string2 = "";
        try {
            string2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (b(string2)) {
            return string2;
        }
        e eVar = new e();
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            string = null;
        }
        if (g.m2446a(string)) {
            z6 = true;
        } else {
            String strE = eVar.e(string);
            if (b(strE)) {
                h(strE);
                return strE;
            }
            String strD = eVar.d(string);
            if (b(strD)) {
                String strC = this.f1346a.c(strD);
                if (!g.m2446a(strC)) {
                    j(strC);
                    try {
                        string = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String strD2 = this.f1346a.d(string);
            if (b(strD2)) {
                this.f45812h = strD2;
                f(strD2);
                g(string);
                h(this.f45812h);
                return this.f45812h;
            }
            z6 = false;
        }
        String strG = g();
        if (b(strG)) {
            String strC2 = this.f1346a.c(strG);
            if (z6) {
                j(strC2);
            }
            h(strG);
            g(strC2);
            this.f45812h = strG;
            return strG;
        }
        String string3 = this.f1345a.getString(this.f45813i);
        if (!g.m2446a(string3)) {
            String strD3 = eVar.d(string3);
            if (!b(strD3)) {
                strD3 = this.f1346a.d(string3);
            }
            if (b(strD3)) {
                String strC3 = this.f1346a.c(strD3);
                if (!g.m2446a(strD3)) {
                    this.f45812h = strD3;
                    if (z6) {
                        j(strC3);
                    }
                    f(this.f45812h);
                    return this.f45812h;
                }
            }
        }
        return null;
    }

    public static String b(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, SignedBytes.MAX_POWER_OF_TWO, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, SignedBytes.MAX_POWER_OF_TWO, -104, 74, -49, 106, 85, -38, -93};
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(f.a(bArr2), mac.getAlgorithm()));
        return com.ta.utdid2.a.a.b.encodeToString(mac.doFinal(bArr), 2);
    }

    private String g() throws Throwable {
        com.ta.utdid2.b.a.c cVar = this.f45811b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (g.m2446a(string) || this.f1346a.c(string) == null) {
            return null;
        }
        return string;
    }

    private boolean f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }

    public synchronized String h() {
        String strI = i();
        this.f45812h = strI;
        if (!TextUtils.isEmpty(strI)) {
            return this.f45812h;
        }
        try {
            byte[] bArrM2453c = m2453c();
            if (bArrM2453c != null) {
                String strEncodeToString = com.ta.utdid2.a.a.b.encodeToString(bArrM2453c, 2);
                this.f45812h = strEncodeToString;
                f(strEncodeToString);
                String strC = this.f1346a.c(bArrM2453c);
                if (strC != null) {
                    j(strC);
                    g(strC);
                }
                return this.f45812h;
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private byte[] m2453c() throws Exception {
        String strA;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bytes = com.ta.utdid2.a.a.d.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = com.ta.utdid2.a.a.d.getBytes(iNextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            strA = com.ta.utdid2.a.a.e.a(this.mContext);
        } catch (Exception unused) {
            strA = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(com.ta.utdid2.a.a.d.getBytes(g.a(strA)), 0, 4);
        byteArrayOutputStream.write(com.ta.utdid2.a.a.d.getBytes(g.a(b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }
}
