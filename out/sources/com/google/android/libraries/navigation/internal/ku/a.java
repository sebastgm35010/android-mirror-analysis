package com.google.android.libraries.navigation.internal.ku;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ay;
import com.google.android.libraries.navigation.internal.kz.az;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.mlsdk.common.internal.client.event.MonitorResult;
import com.mapbox.navigation.core.routerefresh.RouteRefreshExtra;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.la.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f27842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final PendingIntent f27844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f27845e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27841a = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new b();

    public a(int i7, int i8, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        this.f27842b = i7;
        this.f27843c = i8;
        this.f27844d = pendingIntent;
        this.f27845e = str;
    }

    @NonNull
    public static String a(int i7) {
        if (i7 == 99) {
            return "UNFINISHED";
        }
        if (i7 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i7) {
            case -1:
                return GrsBaseInfo.CountryCodeSource.UNKNOWN;
            case 0:
                return MonitorResult.SUCCESS;
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i7) {
                    case 13:
                        return RouteRefreshExtra.REFRESH_STATE_CANCELED;
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return com.google.android.libraries.navigation.internal.b.b.j(i7, "UNKNOWN_ERROR_CODE(", ")");
                }
        }
    }

    public final boolean b() {
        return (this.f27843c == 0 || this.f27844d == null) ? false : true;
    }

    public final boolean c() {
        return this.f27843c == 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27843c == aVar.f27843c && az.a(this.f27844d, aVar.f27844d) && az.a(this.f27845e, aVar.f27845e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f27843c), this.f27844d, this.f27845e});
    }

    public final String toString() {
        ay ayVar = new ay(this);
        ayVar.a("statusCode", a(this.f27843c));
        ayVar.a("resolution", this.f27844d);
        ayVar.a(CrashHianalyticsData.MESSAGE, this.f27845e);
        return ayVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f27842b);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f27843c);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 3, this.f27844d, i7);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 4, this.f27845e);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public a(int i7) {
        this(i7, null, null);
    }

    public a(int i7, @Nullable PendingIntent pendingIntent) {
        this(i7, pendingIntent, null);
    }

    public a(int i7, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        this(1, i7, pendingIntent, null);
    }
}
