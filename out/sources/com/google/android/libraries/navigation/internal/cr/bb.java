package com.google.android.libraries.navigation.internal.cr;

import kotlin.jvm.JvmOverloads;

/* JADX INFO: loaded from: classes4.dex */
public final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21700c;

    @JvmOverloads
    public bb(int i7, int i8, boolean z6) {
        this.f21698a = i7;
        this.f21699b = i8;
        this.f21700c = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb)) {
            return false;
        }
        bb bbVar = (bb) obj;
        return this.f21698a == bbVar.f21698a && this.f21699b == bbVar.f21699b && this.f21700c == bbVar.f21700c;
    }

    public final int hashCode() {
        return (((this.f21698a * 31) + this.f21699b) * 31) + (true != this.f21700c ? 1237 : 1231);
    }

    public final String toString() {
        return "RenderableVertexBreak(index=" + this.f21698a + ", lineColorArgb=" + this.f21699b + ", isActive=" + this.f21700c + ")";
    }
}
