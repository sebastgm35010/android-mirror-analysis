package com.google.android.libraries.navigation.internal.aac;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.ah;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.s;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.android.libraries.navigation.internal.aae.d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6037a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6039c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Context f6040m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6041n;

    public c(Context context, String str, String str2) {
        super(context, ah.d("atsc"));
        this.f6041n = false;
        this.f6040m = context;
        this.f6038b = str;
        this.f6039c = str2;
    }

    private final void e() {
        String str;
        if (this.f6041n) {
            return;
        }
        p.c("Authorization failure.  Please see https://developers.google.com/maps/documentation/android-sdk/start for how to correctly set up the map.");
        String strA = com.google.android.libraries.navigation.internal.aad.d.a(this.f6040m.getPackageManager(), this.f6039c);
        if (strA == null) {
            str = null;
        } else {
            String strB = com.google.android.libraries.navigation.internal.ya.c.b(strA);
            int length = strB.length();
            String strConcat = "";
            for (int i7 = 0; i7 < length; i7++) {
                strConcat = strConcat + strB.charAt(i7);
                if (i7 > 0 && i7 % 2 == 1 && i7 < length - 1) {
                    strConcat = strConcat.concat(":");
                }
            }
            str = strConcat;
        }
        p.c("In the Google Developer Console (https://console.developers.google.com)\nEnsure that the \"Maps SDK for Android\" is enabled.\nEnsure that the following Android Key exists:\n\tAPI Key: " + this.f6038b + "\n\tAndroid Application (<cert_fingerprint>;<package_name>): " + str + ";" + this.f6039c);
        this.f6041n = true;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.d
    protected final /* synthetic */ IInterface a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.auth.IApiTokenService");
        return iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lp.b ? (com.google.android.libraries.navigation.internal.lp.b) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lp.a(iBinder);
    }

    @Override // com.google.android.libraries.navigation.internal.aac.h
    public final void b(g gVar) {
        boolean zBindService;
        com.google.android.libraries.navigation.internal.aae.b bVar = new com.google.android.libraries.navigation.internal.aae.b(new b(this, gVar));
        synchronized (this.f6137j) {
            try {
                int i7 = this.f6139l;
                if (i7 != 1) {
                    if (i7 == 2) {
                        this.f6134g.add(bVar);
                        return;
                    } else if (i7 == 3) {
                        this.f6133f.execute(bVar);
                        return;
                    } else {
                        if (i7 != 4) {
                            throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(i7, "Unknown state: "));
                        }
                        p.f(com.google.android.libraries.navigation.internal.aae.d.f6131d, 3);
                        return;
                    }
                }
                Intent className = new Intent().setClassName(this.f6135h, this.f6136i);
                synchronized (this.f6137j) {
                    try {
                        s.d(this.f6139l == 1, "Binding has already been attempted");
                        this.f6139l = 2;
                        zBindService = this.f6132e.bindService(className, this.f6137j, 1);
                        if (!zBindService) {
                            p.f(com.google.android.libraries.navigation.internal.aae.d.f6131d, 6);
                            this.f6139l = 4;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (zBindService) {
                    this.f6134g.add(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @VisibleForTesting
    final void c(Bundle bundle, g gVar) {
        short s6 = bundle.getShort("ERROR_CODE", (short) -1);
        if (s6 == -1) {
            String string = bundle.getString("API_TOKEN");
            if (string == null) {
                gVar.h();
                return;
            }
            long j7 = bundle.getLong("VALIDITY_DURATION");
            p.f(f6037a, 4);
            f fVar = (f) gVar;
            fVar.f6053h = -1L;
            long jCurrentTimeMillis = System.currentTimeMillis() + j7;
            fVar.e(string, jCurrentTimeMillis, j7);
            fVar.f6054i.c(fVar.f6052g, string, jCurrentTimeMillis);
            return;
        }
        if (s6 == 1) {
            e();
            gVar.h();
            return;
        }
        if (s6 == 2) {
            e();
            gVar.h();
            return;
        }
        if (s6 == 3) {
            e();
            gVar.h();
        } else if (s6 == 4) {
            e();
            gVar.h();
        } else if (s6 != 5) {
            e();
            gVar.h();
        } else {
            p.f(f6037a, 6);
            ((f) gVar).d();
        }
    }
}
