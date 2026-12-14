package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class u extends ea {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ej f31852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dv f31853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f31854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31855d;

    public u(ej ejVar, dv dvVar, int i7, com.google.android.libraries.navigation.internal.ya.an anVar) {
        this.f31852a = ejVar;
        this.f31853b = dvVar;
        this.f31855d = i7;
        this.f31854c = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ea
    public final dv a() {
        return this.f31853b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ea
    public final ej b() {
        return this.f31852a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ea
    public final com.google.android.libraries.navigation.internal.ya.an c() {
        return this.f31854c;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ea
    public final int d() {
        return this.f31855d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ea) {
            ea eaVar = (ea) obj;
            if (this.f31852a.equals(eaVar.b()) && this.f31853b.equals(eaVar.a()) && this.f31855d == eaVar.d() && this.f31854c.equals(eaVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f31852a.hashCode() ^ 1000003) * 1000003) ^ this.f31853b.hashCode()) * 1000003) ^ this.f31855d) * 1000003) ^ this.f31854c.hashCode();
    }

    public final String toString() {
        String str;
        int i7 = this.f31855d;
        dv dvVar = this.f31853b;
        String strValueOf = String.valueOf(this.f31852a);
        String strValueOf2 = String.valueOf(dvVar);
        switch (i7) {
            case 1:
                str = "PLACEMENT_FULLY_DETERMINED";
                break;
            case 2:
                str = "FAILED_BUCKET_RESTRICTIONS_CHECK";
                break;
            case 3:
                str = "UNSUPPORTED_LABEL_TYPE";
                break;
            case 4:
                str = "NOTHING_TO_RENDER";
                break;
            case 5:
                str = "FAILED_TILT_RENDER_THRESHOLD_CHECK";
                break;
            case 6:
                str = "RENDER_ID_COLLISION";
                break;
            case 7:
                str = "DISALLOWED_DUPLICATE_LABEL";
                break;
            case 8:
                str = "GL_LABEL_INIT_FAILURE";
                break;
            case 9:
                str = "LABEL_GEOMETRY_UPDATE_FAILED";
                break;
            case 10:
                str = "OUTSIDE_IMPRESSED_AREA";
                break;
            case 11:
                str = "FAILED_ZOOM_CHECK";
                break;
            case 12:
                str = "RENDERING_NOT_STARTED";
                break;
            default:
                str = "ANCHOR_POINT_OBSCURED";
                break;
        }
        return "PlacementResult{opInfo=" + strValueOf + ", visibility=" + strValueOf2 + ", reason=" + str + ", glLabel=" + String.valueOf(this.f31854c) + "}";
    }
}
