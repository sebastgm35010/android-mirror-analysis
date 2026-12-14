package com.google.android.libraries.geo.mapcore.api.model;

import com.google.android.libraries.navigation.internal.ace.jf;
import com.google.maps.android.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f3695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f3696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f3697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3699e;

    public bd(int i7, int i8, int i9, int i10, int i11) {
        this.f3695a = i7;
        this.f3696b = i8;
        this.f3697c = i9;
        this.f3698d = i10;
        this.f3699e = i11;
    }

    final int a() throws IOException {
        int i7 = this.f3699e;
        if (i7 == 0) {
            throw null;
        }
        switch (i7 - 1) {
            case 1:
                return 0;
            case 2:
                return 2;
            case 3:
                return 1;
            case 4:
                return -1;
            case 5:
                return -2;
            case 6:
                return -3;
            case 7:
                return -4;
            case 8:
                return -5;
            case 9:
                return -6;
            case 10:
                return -7;
            case 11:
                return -8;
            case 12:
                return -9;
            case 13:
                return -10;
            case 14:
                return -11;
            case 15:
                return -12;
            case 16:
                return -13;
            case 17:
                return -14;
            case 18:
                return -15;
            case 19:
                return -16;
            case 20:
                return -17;
            case 21:
                return -18;
            default:
                throw new IOException("Unknown vertex resolution: ".concat(String.valueOf(i7 != 0 ? jf.toString$ar$edu$c91d9840_0(i7) : BuildConfig.TRAVIS)));
        }
    }
}
