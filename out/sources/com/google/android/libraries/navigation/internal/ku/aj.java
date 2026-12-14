package com.google.android.libraries.navigation.internal.ku;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class aj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static aj f27857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile Set f27858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Set f27859d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27860a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile String f27861e;

    public aj(Context context) {
        this.f27860a = context.getApplicationContext();
    }

    public static aj a(Context context) {
        ba.j(context);
        synchronized (aj.class) {
            try {
                if (f27857b == null) {
                    s.c(context);
                    f27857b = new aj(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f27857b;
    }

    static final o d(PackageInfo packageInfo, o... oVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        p pVar = new p(packageInfo.signatures[0].toByteArray());
        for (int i7 = 0; i7 < oVarArr.length; i7++) {
            if (oVarArr[i7].equals(pVar)) {
                return oVarArr[i7];
            }
        }
        return null;
    }

    public final boolean b(PackageInfo packageInfo, boolean z6) {
        boolean z7;
        if (z6) {
            z7 = packageInfo == null;
            if (packageInfo != null && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z6 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
        } else {
            z7 = packageInfo == null;
        }
        if (true != z7 && packageInfo.signatures != null) {
            if ((z6 ? d(packageInfo, r.f27882a) : d(packageInfo, r.f27882a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(String str) {
        aa aaVarC;
        aa aaVarB;
        ApplicationInfo applicationInfo;
        String strConcat;
        aa aaVarC2;
        if (str == null) {
            aaVarC = aa.b("null pkg");
        } else if (str.equals(this.f27861e)) {
            aaVarC = aa.f27846a;
        } else {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                s.d();
                boolean zG = s.f27887e.g();
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                if (zG) {
                    boolean zD = ai.d(this.f27860a);
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                    try {
                        ba.j(s.f27888f);
                        try {
                            s.d();
                            try {
                                v vVarE = s.f27887e.e(new t(str, zD, false, new com.google.android.libraries.navigation.internal.lg.n(s.f27888f), false, true));
                                if (vVarE.f27896a) {
                                    vVarE.a();
                                    aaVarC2 = new aa(true, null, null);
                                } else {
                                    String str2 = vVarE.f27897b;
                                    PackageManager.NameNotFoundException nameNotFoundException = vVarE.b() == 4 ? new PackageManager.NameNotFoundException() : null;
                                    if (str2 == null) {
                                        str2 = "error checking package certificate";
                                    }
                                    vVarE.a();
                                    vVarE.b();
                                    aaVarC2 = new aa(false, str2, nameNotFoundException);
                                }
                            } catch (RemoteException e7) {
                                e = e7;
                                strConcat = "module call";
                                aaVarC2 = aa.c(strConcat, e);
                            }
                        } catch (com.google.android.libraries.navigation.internal.lh.j e8) {
                            e = e8;
                            strConcat = "module init: ".concat(String.valueOf(e.getMessage()));
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                        aaVarB = aaVarC2;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                        throw th;
                    }
                } else {
                    try {
                        PackageInfo packageInfo = this.f27860a.getPackageManager().getPackageInfo(str, 64);
                        boolean zD2 = ai.d(this.f27860a);
                        if (packageInfo == null) {
                            aaVarB = aa.b("null pkg");
                        } else {
                            Signature[] signatureArr = packageInfo.signatures;
                            if (signatureArr == null || signatureArr.length != 1) {
                                aaVarB = aa.b("single cert required");
                            } else {
                                p pVar = new p(packageInfo.signatures[0].toByteArray());
                                String str3 = packageInfo.packageName;
                                aa aaVarA = s.a(str3, pVar, zD2, false);
                                aaVarB = (!aaVarA.f27847b || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !s.a(str3, pVar, false, true).f27847b) ? aaVarA : aa.b("debuggable release cert app rejected");
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e9) {
                        aaVarC = aa.c("no pkg ".concat(str), e9);
                    }
                }
            } catch (RemoteException | com.google.android.libraries.navigation.internal.lh.j unused) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            } catch (Throwable th2) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th2;
            }
            if (aaVarB.f27847b) {
                this.f27861e = str;
            }
            aaVarC = aaVarB;
        }
        if (!aaVarC.f27847b && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (aaVarC.f27849d != null) {
                aaVarC.a();
            } else {
                aaVarC.a();
            }
        }
        return aaVarC.f27847b;
    }
}
