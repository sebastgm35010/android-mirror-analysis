package com.google.android.libraries.navigation.internal.kv;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ay;
import com.google.android.libraries.navigation.internal.kz.az;
import com.huawei.hms.mlsdk.common.internal.client.event.MonitorResult;
import com.mapbox.navigation.core.routerefresh.RouteRefreshExtra;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends com.google.android.libraries.navigation.internal.la.a implements Parcelable, y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f27912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final PendingIntent f27913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final com.google.android.libraries.navigation.internal.ku.a f27914h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ac f27907a = new ac(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ac f27908b = new ac(8);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ac f27909c = new ac(15);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ac f27910d = new ac(16);
    public static final Parcelable.Creator<ac> CREATOR = new ad();

    public ac(int i7, @Nullable String str, @Nullable PendingIntent pendingIntent, @Nullable com.google.android.libraries.navigation.internal.ku.a aVar) {
        this.f27911e = i7;
        this.f27912f = str;
        this.f27913g = pendingIntent;
        this.f27914h = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kv.y
    public final ac a() {
        return this;
    }

    public final boolean b() {
        return this.f27911e <= 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return this.f27911e == acVar.f27911e && az.a(this.f27912f, acVar.f27912f) && az.a(this.f27913g, acVar.f27913g) && az.a(this.f27914h, acVar.f27914h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f27911e), this.f27912f, this.f27913g, this.f27914h});
    }

    public final String toString() {
        ay ayVar = new ay(this);
        String strB = this.f27912f;
        if (strB == null) {
            int i7 = this.f27911e;
            switch (i7) {
                case -1:
                    strB = "SUCCESS_CACHE";
                    break;
                case 0:
                    strB = MonitorResult.SUCCESS;
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strB = com.google.android.libraries.navigation.internal.b.b.b(i7, "unknown status code: ");
                    break;
                case 2:
                    strB = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strB = "SERVICE_DISABLED";
                    break;
                case 4:
                    strB = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strB = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strB = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strB = "NETWORK_ERROR";
                    break;
                case 8:
                    strB = "INTERNAL_ERROR";
                    break;
                case 10:
                    strB = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strB = "ERROR";
                    break;
                case 14:
                    strB = "INTERRUPTED";
                    break;
                case 15:
                    strB = "TIMEOUT";
                    break;
                case 16:
                    strB = RouteRefreshExtra.REFRESH_STATE_CANCELED;
                    break;
                case 17:
                    strB = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strB = "DEAD_CLIENT";
                    break;
                case 19:
                    strB = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strB = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strB = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strB = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        ayVar.a("statusCode", strB);
        ayVar.a("resolution", this.f27913g);
        return ayVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f27911e;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, i8);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f27912f);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 3, this.f27913g, i7);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 4, this.f27914h, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public ac(int i7) {
        this(i7, null);
    }

    public ac(int i7, @Nullable String str) {
        this(i7, str, null);
    }

    public ac(int i7, @Nullable String str, byte[] bArr) {
        this(i7, str, null, null);
    }
}
