package com.google.android.libraries.navigation.internal.nu;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29523b;

    public v(int i7, int i8) {
        this.f29522a = i7;
        this.f29523b = i8;
    }

    public final boolean equals(Object obj) {
        v vVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v) && (vVar = (v) obj) != null) {
            if (vVar.f29522a == this.f29522a && vVar.f29523b == this.f29523b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f29522a), Integer.valueOf(this.f29523b), 0});
    }

    public final String toString() {
        return String.format("GeometryOrder[plane=%s grade=%s withinGrade=%s]", Integer.valueOf(this.f29522a), Integer.valueOf(this.f29523b), 0);
    }
}
