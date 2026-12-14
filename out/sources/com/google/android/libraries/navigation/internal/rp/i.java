package com.google.android.libraries.navigation.internal.rp;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f34692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f34695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34696h;

    public i(int i7, boolean z6, boolean z7, boolean z8, l lVar, int i8, boolean z9, int i9) {
        this.f34695g = i7;
        this.f34689a = z6;
        this.f34690b = z7;
        this.f34691c = z8;
        this.f34692d = lVar;
        this.f34693e = i8;
        this.f34694f = z9;
        this.f34696h = i9;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.f
    public final int a() {
        return this.f34693e;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.f
    public final l c() {
        return this.f34692d;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.f
    public final boolean d() {
        return this.f34691c;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.f
    public final boolean e() {
        return this.f34690b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f34695g == fVar.i() && this.f34689a == fVar.f() && this.f34690b == fVar.e() && this.f34691c == fVar.d() && this.f34692d.equals(fVar.c()) && this.f34693e == fVar.a() && this.f34694f == fVar.g() && this.f34696h == fVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.f
    public final boolean f() {
        return this.f34689a;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.f
    public final boolean g() {
        return this.f34694f;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.f
    public final int h() {
        return this.f34696h;
    }

    public final int hashCode() {
        return (((((((((true != this.f34691c ? 1237 : 1231) ^ (((true != this.f34690b ? 1237 : 1231) ^ (((true != this.f34689a ? 1237 : 1231) ^ ((this.f34695g ^ 1000003) * 1000003)) * 1000003)) * 1000003)) * 1000003) ^ this.f34692d.hashCode()) * 1000003) ^ this.f34693e) * 1000003) ^ (true != this.f34694f ? 1237 : 1231)) * 1000003) ^ this.f34696h;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.f
    public final int i() {
        return this.f34695g;
    }

    public final String toString() {
        String str;
        String str2;
        switch (this.f34695g) {
            case 1:
                str = "IDLE";
                break;
            case 2:
                str = "LISTENING";
                break;
            case 3:
                str = "RECORDING";
                break;
            case 4:
                str = "PROCESSING";
                break;
            case 5:
                str = "PENDING_PROMPTED";
                break;
            case 6:
                str = "PENDING_UNPROMPTED";
                break;
            case 7:
                str = "PLAYING_PROMPTED";
                break;
            default:
                str = "PLAYING_UNPROMPTED";
                break;
        }
        boolean z6 = this.f34689a;
        boolean z7 = this.f34690b;
        boolean z8 = this.f34691c;
        l lVar = this.f34692d;
        int i7 = this.f34693e;
        boolean z9 = this.f34694f;
        int i8 = this.f34696h;
        String strValueOf = String.valueOf(lVar);
        if (i8 == 1) {
            str2 = "NAVIGATION";
        } else if (i8 != 2) {
            str2 = i8 != 3 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "NOTIFICATION";
        } else {
            str2 = "ASSISTANT";
        }
        return "State{audioStateWhenPlaying=" + str + ", alwaysUseTts=" + z6 + ", allowRepetition=" + z7 + ", allowDucking=" + z8 + ", minMuteLevel=" + strValueOf + ", synthesisTimeoutMs=" + i7 + ", keepPlayingOnStopNavigation=" + z9 + ", focusContext=" + str2 + "}";
    }
}
