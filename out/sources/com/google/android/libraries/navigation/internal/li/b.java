package com.google.android.libraries.navigation.internal.li;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.ku.ai;
import com.google.android.libraries.navigation.internal.ku.aj;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static b f28320b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28321a;

    private b(Context context) {
        this.f28321a = context;
    }

    @Nullable
    public static synchronized b a(Context context) {
        try {
            Context contextA = a.a(context);
            b bVar = f28320b;
            if (bVar == null || bVar.f28321a != contextA) {
                b bVar2 = null;
                try {
                    PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                    aj ajVarA = aj.a(contextA);
                    if (packageInfo != null && (ajVarA.b(packageInfo, false) || (ajVarA.b(packageInfo, true) && ai.d(ajVarA.f27860a)))) {
                        PackageManager packageManager = contextA.getPackageManager();
                        String authority = c.f28322a.getAuthority();
                        ba.j(authority);
                        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(authority, 0);
                        if (providerInfoResolveContentProvider != null && providerInfoResolveContentProvider.packageName.equals("com.google.android.gms")) {
                            bVar2 = new b(contextA);
                        }
                    } else {
                        String str = packageInfo.packageName;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                f28320b = bVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f28320b;
    }

    @VisibleForTesting
    public static synchronized void b() {
        f28320b = null;
    }
}
