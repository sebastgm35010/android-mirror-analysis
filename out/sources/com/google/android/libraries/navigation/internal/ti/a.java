package com.google.android.libraries.navigation.internal.ti;

import com.google.android.libraries.navigation.internal.aef.db;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private db f36600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f36601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f36602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f36603d;

    @Override // com.google.android.libraries.navigation.internal.ti.h
    public final i a() {
        db dbVar;
        if (this.f36603d == 3 && (dbVar = this.f36600a) != null) {
            return new b(dbVar, this.f36601b, this.f36602c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f36600a == null) {
            sb.append(" cameraType");
        }
        if ((this.f36603d & 1) == 0) {
            sb.append(" isSatellite");
        }
        if ((this.f36603d & 2) == 0) {
            sb.append(" isWalking");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.ti.h
    public final void b(db dbVar) {
        if (dbVar == null) {
            throw new NullPointerException("Null cameraType");
        }
        this.f36600a = dbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.h
    public final void c(boolean z6) {
        this.f36601b = z6;
        this.f36603d = (byte) (this.f36603d | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.ti.h
    public final void d(boolean z6) {
        this.f36602c = z6;
        this.f36603d = (byte) (this.f36603d | 2);
    }
}
