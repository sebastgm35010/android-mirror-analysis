package com.google.android.libraries.navigation.internal.ak;

/* JADX INFO: loaded from: classes4.dex */
public class f implements com.google.android.libraries.navigation.internal.am.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f20287a;

    public f(CharSequence charSequence) {
        this.f20287a = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.am.c
    public CharSequence a() {
        return this.f20287a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return this.f20287a.toString().contentEquals(((f) obj).f20287a);
        }
        return false;
    }

    public int hashCode() {
        return this.f20287a.toString().hashCode();
    }
}
