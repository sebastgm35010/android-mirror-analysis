package i1;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import java.io.File;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d f47902a;

    private d() {
        f.e();
    }

    private void b(e eVar, String str, File file, a aVar) throws Throwable {
        try {
            String strB = c.b(eVar.f(), String.format("cmd=onlinecheck&hardware_id=%s&client_set=%s&sn=%s&conn_phone_imei=%s&conn_phone_model=%s", eVar.c(), "", str, "", ""));
            L.d("LicenseManager", "response: " + strB);
            b bVarD = f.d(strB);
            if (bVarD == null || !bVarD.a()) {
                d(eVar, file, aVar);
            } else if (aVar != null) {
                aVar.c();
            }
        } catch (Exception e7) {
            L.e("LicenseManager", e7);
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    private void c(e eVar, a aVar) throws Throwable {
        try {
            String strB = c.b(eVar.f(), String.format("cmd=checkstatus&hardware_id=%s&password=%s&client_set=%s", eVar.c(), eVar.e(), ""));
            L.d("LicenseManager", "response: " + strB);
            b bVarD = f.d(strB);
            if (bVarD == null || !bVarD.a()) {
                g(eVar, aVar);
            } else {
                e(eVar, aVar);
            }
        } catch (Exception e7) {
            L.e("LicenseManager", e7);
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    private void d(e eVar, File file, a aVar) throws Throwable {
        boolean zDelete = file.delete();
        L.d("LicenseManager", "local saved license error, delete file: " + zDelete);
        if (zDelete) {
            c(eVar, aVar);
        }
    }

    private void e(e eVar, a aVar) throws Throwable {
        try {
            String strB = c.b(eVar.f(), String.format("cmd=downloadcert&hardware_id=%s&password=%s&client_set=%s&version=%s&sn=%s", eVar.c(), eVar.e(), "", "", ""));
            L.d("LicenseManager", "response: " + strB);
            b bVarD = f.d(strB);
            if (bVarD != null && bVarD.a()) {
                h(eVar, aVar, bVarD.f47900b);
            } else if (aVar != null && bVarD != null) {
                aVar.b(bVarD.f47899a, bVarD.f47900b, eVar.a(), eVar.g());
            }
        } catch (Exception e7) {
            L.e("LicenseManager", e7);
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public static d f() {
        if (f47902a == null) {
            synchronized (d.class) {
                try {
                    if (f47902a == null) {
                        f47902a = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f47902a;
    }

    private void g(e eVar, a aVar) throws Throwable {
        try {
            String strB = c.b(eVar.f(), String.format("cmd=reg&hardware_id=%s&password=%s&client_set=%s&version=%s&reg_phone_imei=%s", eVar.c(), eVar.e(), "", "", eVar.d()));
            L.d("LicenseManager", "response: " + strB);
            b bVarD = f.d(strB);
            if (bVarD != null && bVarD.a()) {
                h(eVar, aVar, bVarD.f47900b);
            } else if (aVar != null && bVarD != null) {
                aVar.b(bVarD.f47899a, bVarD.f47900b, eVar.a(), eVar.g());
            }
        } catch (Exception e7) {
            L.e("LicenseManager", e7);
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    private void h(e eVar, a aVar, String str) throws Throwable {
        String str2 = new String(f.b(Base64.decode(str, 2)), StandardCharsets.UTF_8);
        L.d("LicenseManager", "license data from server: " + str2);
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 4) {
            if (aVar != null) {
                aVar.a();
                return;
            }
            return;
        }
        if (TextUtils.equals(eVar.g(), strArrSplit[3].split("\\.")[1])) {
            if (aVar != null) {
                aVar.c();
            }
            String strB = eVar.b();
            if (strB != null) {
                L.d("LicenseManager", "write license to file: " + f.g(new File(FileStorageManager.getLicenseDir(), strB), str));
            }
        }
    }

    public void a(e eVar, a aVar) throws Throwable {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            L.e("LicenseManager", "Must not call in main thread.");
            return;
        }
        if (eVar == null) {
            return;
        }
        String strB = eVar.b();
        if (strB == null) {
            L.e("LicenseManager", "requestData is invalid: " + eVar);
            return;
        }
        File file = new File(FileStorageManager.getLicenseDir(), strB);
        if (!file.exists()) {
            c(eVar, aVar);
            return;
        }
        String str = new String(f.b(Base64.decode(f.f(file), 2)), StandardCharsets.UTF_8);
        L.d("LicenseManager", "license data from local: " + str);
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length < 4) {
            d(eVar, file, aVar);
            return;
        }
        if (TextUtils.equals(eVar.g(), strArrSplit[3].split("\\.")[1])) {
            b(eVar, strArrSplit[0], file, aVar);
        } else {
            d(eVar, file, aVar);
        }
    }
}
