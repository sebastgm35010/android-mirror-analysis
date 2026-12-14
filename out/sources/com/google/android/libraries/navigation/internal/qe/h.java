package com.google.android.libraries.navigation.internal.qe;

/* JADX INFO: loaded from: classes4.dex */
public enum h {
    OK(1, 1),
    OK_PENDING(1, 2),
    IO_ERROR(2, 1),
    NOT_EXIST(3, 1),
    NOT_EXIST_PENDING(3, 2),
    NOT_FOUND_LOCALLY(4, 1),
    NOT_FOUND_LOCALLY_PENDING(4, 2),
    NOT_OFFLINEABLE(5, 1),
    NETWORK_ERROR(6, 1);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f33612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f33613k;

    h(int i7, int i8) {
        this.f33612j = i7;
        this.f33613k = i8;
    }

    public static h a(h hVar, boolean z6) {
        int i7 = hVar.f33612j;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        if (i8 == 0) {
            return z6 ? OK_PENDING : OK;
        }
        if (i8 == 2) {
            return z6 ? NOT_EXIST_PENDING : NOT_EXIST;
        }
        if (i8 != 3) {
            return hVar;
        }
        return z6 ? NOT_FOUND_LOCALLY_PENDING : NOT_FOUND_LOCALLY;
    }
}
