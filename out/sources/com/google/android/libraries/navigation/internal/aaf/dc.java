package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.content.pm.PackageManager;
import android.widget.Toast;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6495a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f6496b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ExecutorService f6497c = com.google.android.libraries.navigation.internal.aad.ah.f6073a;

    @VisibleForTesting(otherwise = 3)
    public static synchronized void a(be beVar, final m mVar) {
        if (!f6496b) {
            f6496b = true;
            Context context = beVar.f6308a;
            Cif cif = mVar.f6998b;
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            String[] strArr = Cif.f6978b;
            int length = strArr.length;
            for (int i7 = 0; i7 < 2; i7++) {
                String str = strArr[i7];
                try {
                    packageManager.getPermissionInfo(str, 128);
                    if (context.checkCallingOrSelfPermission(str) != 0) {
                        arrayList.add(str);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    com.google.android.libraries.navigation.internal.aad.p.f(Cif.f6977a, 6);
                }
            }
            if (!arrayList.isEmpty()) {
                StringBuilder sb = new StringBuilder("The Maps SDK for Android requires the additional following permissions to be set in  the AndroidManifest.xml to ensure a correct behavior:");
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    sb.append("\n<uses-permission android:name=\"" + ((String) arrayList.get(i8)) + "\"/>");
                }
                throw new SecurityException(sb.toString());
            }
            if (com.google.android.libraries.navigation.internal.aad.y.b() || com.google.android.libraries.navigation.internal.aad.y.c(context)) {
                try {
                    context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
                    f6497c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.da
                        @Override // java.lang.Runnable
                        public final void run() {
                            m mVar2 = mVar;
                            final com.google.android.libraries.navigation.internal.ya.br brVar = mVar2.f6997a.f6303b;
                            mVar2.f7003g.b(new com.google.android.libraries.navigation.internal.aae.e() { // from class: com.google.android.libraries.navigation.internal.aaf.db
                                @Override // com.google.android.libraries.navigation.internal.aae.e
                                public final void a(com.google.android.libraries.navigation.internal.aae.f fVar) {
                                    int i9 = dc.f6495a;
                                    ((com.google.android.libraries.navigation.internal.aae.q) brVar.a()).u();
                                }
                            });
                        }
                    });
                } catch (PackageManager.NameNotFoundException unused2) {
                    com.google.android.libraries.navigation.internal.aad.p.c("Google Play services is not present on this device.");
                }
            } else {
                com.google.android.libraries.navigation.internal.aad.p.c("Google Maps SDK for Android only supports devices with OpenGL ES 2.0 and above");
            }
            com.google.android.libraries.navigation.internal.aad.d.f6088a.b(context, context.getPackageName());
            if (mVar.f7002f.f6839g) {
                Toast.makeText(beVar.f6308a, beVar.n(com.google.android.gms.maps.am.f3365a), 1).show();
            }
        }
    }
}
