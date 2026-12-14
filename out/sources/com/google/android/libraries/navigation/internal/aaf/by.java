package com.google.android.libraries.navigation.internal.aaf;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import net.easyconn.carman.mirror.MirrorGoogleCard;

/* JADX INFO: loaded from: classes4.dex */
public final class by {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hw f6380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final be f6381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6384e;

    public by(@NonNull be beVar, @NonNull hw hwVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
        this.f6381b = beVar;
        this.f6380a = hwVar;
        this.f6382c = null;
        this.f6383d = false;
        this.f6384e = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static boolean d(String str, PackageManager packageManager) {
        try {
            packageManager.getPackageInfo(str, 1);
            int applicationEnabledSetting = packageManager.getApplicationEnabledSetting(str);
            if (applicationEnabledSetting == 1) {
                return true;
            }
            if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3 && applicationEnabledSetting != 4) {
                try {
                    return packageManager.getApplicationInfo(str, 0).enabled;
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused2) {
            return false;
        }
    }

    public final void a(CameraPosition cameraPosition, @Nullable ew ewVar, boolean z6) {
        String str;
        LatLng latLngG;
        c();
        if (z6) {
            if (ewVar == null) {
                this.f6380a.c(com.google.android.libraries.navigation.internal.aav.b.INTENT_VIEW_MULTIPLE_MARKERS_NONE_SELECTED);
            } else {
                this.f6380a.c(com.google.android.libraries.navigation.internal.aav.b.INTENT_VIEW_MULTIPLE_MARKERS_ONE_SELECTED);
            }
        } else if (ewVar != null) {
            this.f6380a.c(com.google.android.libraries.navigation.internal.aav.b.INTENT_VIEW_ONE_MARKER);
        } else {
            this.f6380a.c(com.google.android.libraries.navigation.internal.aav.b.INTENT_VIEW_NO_MARKERS);
        }
        LatLng latLng = cameraPosition.target;
        String str2 = "geo:" + latLng.latitude + "," + latLng.longitude + "?z=";
        if (this.f6383d) {
            str = str2 + cameraPosition.zoom;
        } else {
            str = str2 + ((int) Math.floor(cameraPosition.zoom));
        }
        if (ewVar != null && (latLngG = ewVar.g()) != null) {
            str = str + "&q=" + latLngG.latitude + "," + latLngG.longitude;
            String strJ = ewVar.j();
            if (!com.google.android.libraries.navigation.internal.aad.x.a(strJ) && this.f6384e) {
                str = str + "(" + strJ + ")";
            }
        }
        b(str);
    }

    public final void b(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.addFlags(268435456);
        be beVar = this.f6381b;
        Context context = beVar.f6308a;
        String str2 = this.f6382c;
        if (str2 == null) {
            Toast.makeText(context, beVar.n(com.google.android.gms.maps.am.f3371g), 0).show();
        } else {
            intent.setPackage(str2);
            context.startActivity(intent);
        }
    }

    public final void c() {
        PackageManager packageManager = this.f6381b.f6308a.getPackageManager();
        if (d("com.google.android.apps.gmm", packageManager)) {
            this.f6382c = "com.google.android.apps.gmm";
        } else if (d(MirrorGoogleCard.PACKAGE_NAME, packageManager)) {
            this.f6382c = MirrorGoogleCard.PACKAGE_NAME;
        } else {
            this.f6382c = d("com.google.android.apps.mapslite", packageManager) ? "com.google.android.apps.mapslite" : null;
        }
        String str = this.f6382c;
        if (str != null) {
            boolean z6 = true;
            try {
                int i7 = packageManager.getPackageInfo(str, 1).versionCode;
                this.f6383d = i7 > 700000000;
                if (i7 <= 703000000) {
                    z6 = false;
                }
                this.f6384e = z6;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }
}
