package com.google.android.libraries.navigation.internal.kz;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<x> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.kv.aa[] f28234a = new com.google.android.libraries.navigation.internal.kv.aa[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.ku.d[] f28235b = new com.google.android.libraries.navigation.internal.ku.d[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f28236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f28237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f28238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f28239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    IBinder f28240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.kv.aa[] f28241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Bundle f28242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    Account f28243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ku.d[] f28244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ku.d[] f28245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f28246m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f28247n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f28248o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public String f28249p;

    public x(int i7, int i8, int i9, String str, @Nullable IBinder iBinder, com.google.android.libraries.navigation.internal.kv.aa[] aaVarArr, Bundle bundle, @Nullable Account account, com.google.android.libraries.navigation.internal.ku.d[] dVarArr, com.google.android.libraries.navigation.internal.ku.d[] dVarArr2, boolean z6, int i10, boolean z7, @Nullable String str2) {
        aaVarArr = aaVarArr == null ? f28234a : aaVarArr;
        bundle = bundle == null ? new Bundle() : bundle;
        dVarArr = dVarArr == null ? f28235b : dVarArr;
        dVarArr2 = dVarArr2 == null ? f28235b : dVarArr2;
        this.f28236c = i7;
        this.f28237d = i8;
        this.f28238e = i9;
        if ("com.google.android.gms".equals(str)) {
            this.f28239f = "com.google.android.gms";
        } else {
            this.f28239f = str;
        }
        if (i7 < 2) {
            Account accountE = null;
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                al akVar = iInterfaceQueryLocalInterface instanceof al ? (al) iInterfaceQueryLocalInterface : new ak(iBinder);
                if (akVar != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        accountE = akVar.e();
                    } catch (RemoteException unused) {
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
            }
            this.f28243j = accountE;
        } else {
            this.f28240g = iBinder;
            this.f28243j = account;
        }
        this.f28241h = aaVarArr;
        this.f28242i = bundle;
        this.f28244k = dVarArr;
        this.f28245l = dVarArr2;
        this.f28246m = z6;
        this.f28247n = i10;
        this.f28248o = z7;
        this.f28249p = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        y.a(this, parcel, i7);
    }
}
