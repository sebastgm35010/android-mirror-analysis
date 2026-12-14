package com.google.android.libraries.navigation.internal.kx;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.la.d;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.la.a implements Closeable {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f28081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f28082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Bundle f28083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CursorWindow[] f28084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Bundle f28086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int[] f28087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f28088h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f28089i = true;

    static {
        new a();
    }

    public b(int i7, String[] strArr, CursorWindow[] cursorWindowArr, int i8, @Nullable Bundle bundle) {
        this.f28081a = i7;
        this.f28082b = strArr;
        this.f28084d = cursorWindowArr;
        this.f28085e = i8;
        this.f28086f = bundle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                if (!this.f28088h) {
                    this.f28088h = true;
                    int i7 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.f28084d;
                        if (i7 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i7].close();
                        i7++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void finalize() throws Throwable {
        boolean z6;
        try {
            if (this.f28089i && this.f28084d.length > 0) {
                synchronized (this) {
                    z6 = this.f28088h;
                }
                if (!z6) {
                    close();
                }
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String[] strArr = this.f28082b;
        int iA = d.a(parcel);
        d.s(parcel, 1, strArr);
        d.u(parcel, 2, this.f28084d, i7);
        d.h(parcel, 3, this.f28085e);
        d.j(parcel, 4, this.f28086f);
        d.h(parcel, 1000, this.f28081a);
        d.c(parcel, iA);
        if ((i7 & 1) != 0) {
            close();
        }
    }
}
