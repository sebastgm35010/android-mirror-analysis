package com.google.android.libraries.navigation.internal.rp;

/* JADX INFO: loaded from: classes4.dex */
public enum l {
    UNMUTED(0, 2),
    MINIMAL(1, 1),
    MUTED(2, 0);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34702e;

    l(int i7, int i8) {
        this.f34701d = i7;
        this.f34702e = i8;
    }

    public static l a(int i7) {
        for (l lVar : values()) {
            if (lVar.f34701d == i7) {
                return lVar;
            }
        }
        return null;
    }
}
