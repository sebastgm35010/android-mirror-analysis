package com.google.android.libraries.navigation.internal.ko;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.la.d;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class a extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f27680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f27681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f27682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f27683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Uri f27684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f27685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f27686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List f27688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f27689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f27690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f27691l = new HashSet();

    public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Uri uri, @Nullable String str5, long j7, String str6, List list, @Nullable String str7, @Nullable String str8) {
        this.f27680a = str;
        this.f27681b = str2;
        this.f27682c = str3;
        this.f27683d = str4;
        this.f27684e = uri;
        this.f27685f = str5;
        this.f27686g = j7;
        this.f27687h = str6;
        this.f27688i = list;
        this.f27689j = str7;
        this.f27690k = str8;
    }

    @NonNull
    public final Set a() {
        HashSet hashSet = new HashSet(this.f27688i);
        hashSet.addAll(this.f27691l);
        return hashSet;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar.f27687h.equals(this.f27687h) && aVar.a().equals(a());
    }

    public final int hashCode() {
        return ((this.f27687h.hashCode() + 527) * 31) + a().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String str = this.f27680a;
        int iA = d.a(parcel);
        d.r(parcel, 2, str);
        d.r(parcel, 3, this.f27681b);
        d.r(parcel, 4, this.f27682c);
        d.r(parcel, 5, this.f27683d);
        d.q(parcel, 6, this.f27684e, i7);
        d.r(parcel, 7, this.f27685f);
        d.i(parcel, 8, this.f27686g);
        d.r(parcel, 9, this.f27687h);
        d.v(parcel, 10, this.f27688i);
        d.r(parcel, 11, this.f27689j);
        d.r(parcel, 12, this.f27690k);
        d.c(parcel, iA);
    }
}
