package com.google.android.libraries.navigation.internal.gk;

import com.google.android.libraries.navigation.internal.aef.db;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final db f25030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f25031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f25032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f25033d;

    public p(db dbVar, boolean z6, boolean z7, int i7) {
        this.f25030a = dbVar;
        this.f25031b = z6;
        this.f25032c = z7;
        this.f25033d = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f25030a == pVar.f25030a && this.f25031b == pVar.f25031b && this.f25032c == pVar.f25032c && this.f25033d == pVar.f25033d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f25030a, Boolean.valueOf(this.f25031b), Boolean.valueOf(this.f25032c), Integer.valueOf(this.f25033d)});
    }
}
