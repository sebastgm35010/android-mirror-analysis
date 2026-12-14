package com.google.android.libraries.navigation.internal.ps;

import com.google.maps.android.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f32601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f32602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32603c;

    public c(com.google.android.libraries.geo.mapcore.api.model.z zVar, int i7, float f7) {
        this.f32601a = zVar;
        this.f32603c = i7;
        this.f32602b = f7;
    }

    public static c a(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        return new c(zVar, 2, 0.0f);
    }

    public static c b(com.google.android.libraries.navigation.internal.ace.d dVar, com.google.android.libraries.geo.mapcore.api.model.o oVar) throws IOException {
        float f7;
        int i7;
        com.google.android.libraries.navigation.internal.ace.f fVar = dVar.f11759c;
        if (fVar == null) {
            fVar = com.google.android.libraries.navigation.internal.ace.f.f11996a;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVarG = oVar.g(fVar.f11999c);
        if ((dVar.f11758b & 4) != 0) {
            f7 = dVar.f11761e / 10.0f;
            i7 = 1;
        } else {
            f7 = 0.0f;
            i7 = 2;
        }
        return new c(zVarG, i7, f7);
    }

    public final boolean c() {
        float f7 = this.f32602b;
        if (Float.isNaN(f7)) {
            return false;
        }
        return (f7 == 0.0f && this.f32603c == 2) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f32603c != cVar.f32603c) {
            return false;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f32601a;
        if (zVar == null) {
            if (cVar.f32601a != null) {
                return false;
            }
        } else if (!zVar.equals(cVar.f32601a)) {
            return false;
        }
        return Float.floatToIntBits(this.f32602b) == Float.floatToIntBits(cVar.f32602b);
    }

    public final int hashCode() {
        int i7 = this.f32603c;
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 + 31;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f32601a;
        return (((i8 * 31) + (zVar == null ? 0 : zVar.hashCode())) * 31) + Float.floatToIntBits(this.f32602b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AbsolutePosition{position=");
        sb.append(this.f32601a);
        if (c()) {
            sb.append(", rotationMode=");
            int i7 = this.f32603c;
            if (i7 != 1) {
                str = i7 != 2 ? BuildConfig.TRAVIS : "SCREEN_RELATIVE";
            } else {
                str = "WORLD_RELATIVE";
            }
            sb.append((Object) str);
            sb.append(", rotation=");
            sb.append(this.f32602b);
        }
        sb.append('}');
        return sb.toString();
    }
}
