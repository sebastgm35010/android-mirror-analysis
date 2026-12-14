package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class by {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bx f32595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f32596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.o f32598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32600f;

    public by(bx bxVar, s sVar, int i7, int i8, int i9) {
        this.f32595a = bxVar;
        this.f32596b = sVar;
        this.f32597c = i7;
        this.f32599e = i8;
        this.f32600f = i9;
        this.f32598d = new com.google.android.libraries.geo.mapcore.api.model.av(new com.google.android.libraries.geo.mapcore.api.model.bd(bxVar.f32589e, bxVar.f32590f, bxVar.f32591g, i8, i9));
    }

    public final int a() {
        int i7 = this.f32600f;
        if (i7 == 0) {
            throw null;
        }
        switch (i7 - 1) {
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            case 15:
                return 16;
            case 16:
                return 17;
            case 17:
                return 18;
            case 18:
                return 19;
            case 19:
                return 20;
            case 20:
                return 21;
            case 21:
                return 22;
            default:
                return 4;
        }
    }

    public final String toString() {
        return "TileGlobalData{ coords " + String.valueOf(this.f32595a) + " @ " + this.f32597c + "}";
    }
}
