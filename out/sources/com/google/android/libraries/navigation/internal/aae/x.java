package com.google.android.libraries.navigation.internal.aae;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6203a = "x";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f6204b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static volatile String f6205c = null;

    private x() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c A[PHI: r3 r10
  0x004c: PHI (r3v4 java.lang.String) = (r3v11 java.lang.String), (r3v8 java.lang.String) binds: [B:17:0x004a, B:11:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r10v5 android.database.Cursor) = (r10v4 android.database.Cursor), (r10v11 android.database.Cursor) binds: [B:17:0x004a, B:11:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v2 */
    private static String d(Context context) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        StrictMode.ThreadPolicy threadPolicyA = com.google.android.libraries.navigation.internal.aad.w.f6123a.a();
        ?? r6 = 0;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.google.settings/partner"), new String[]{EasyDriveProp.VALUE}, com.google.android.libraries.navigation.internal.b.b.g("maps_client_id", "name='", "'"), null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(EasyDriveProp.VALUE));
                        }
                    } catch (Error | RuntimeException unused) {
                        com.google.android.libraries.navigation.internal.aad.p.f(f6203a, 3);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                th = th2;
                r6 = context;
                if (r6 != 0) {
                    r6.close();
                }
                com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyA);
                throw th;
            }
        } catch (Error | RuntimeException unused2) {
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r6 != 0) {
                r6.close();
            }
            com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyA);
            throw th;
        }
        com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyA);
        return string;
    }

    public final PackageInfo a(@NonNull Context context, @NonNull String str) {
        com.google.android.libraries.navigation.internal.aad.s.k(context, "context");
        com.google.android.libraries.navigation.internal.aad.s.k(str, "packageName");
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e7) {
            throw new AssertionError(e7);
        }
    }

    @NonNull
    public final String b(@NonNull Context context) throws Throwable {
        com.google.android.libraries.navigation.internal.aad.s.k(context, "context");
        String strD = d(context);
        StringBuilder sb = new StringBuilder();
        if (strD == null || strD.length() == 0) {
            sb.append("Web");
        } else {
            sb.append(strD);
        }
        return sb.toString();
    }

    @NonNull
    public final String c(boolean z6) {
        String str = String.format("android:%s-%s-%s", Build.MANUFACTURER.replace('-', '_'), Build.DEVICE.replace('-', '_'), Build.MODEL.replace('-', '_'));
        return z6 ? str.concat("-wear") : str;
    }
}
