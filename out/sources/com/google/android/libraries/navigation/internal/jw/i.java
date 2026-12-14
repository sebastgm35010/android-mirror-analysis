package com.google.android.libraries.navigation.internal.jw;

import com.google.android.libraries.navigation.internal.aef.ml;
import com.google.android.libraries.navigation.internal.aef.mm;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ys.cb;
import j$.time.Duration;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ju.ab f27137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ju.r f27140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f27141e;

    public i(com.google.android.libraries.navigation.internal.ju.ab abVar, long j7, long j8, int i7, com.google.android.libraries.navigation.internal.ju.r rVar) {
        this.f27137a = abVar;
        this.f27138b = j7;
        this.f27141e = j8;
        this.f27139c = i7;
        this.f27140d = rVar;
        ar.k(i7 != 0);
    }

    public final ml a() {
        cb cbVar = (cb) com.google.android.libraries.navigation.internal.ju.ae.a(this.f27137a, Duration.ofMillis(this.f27138b - this.f27141e), this.f27139c).v();
        ml mlVar = (ml) mm.f17613a.q();
        if (!mlVar.f15117b.G()) {
            mlVar.x();
        }
        mm mmVar = (mm) mlVar.f15117b;
        cbVar.getClass();
        mmVar.f17616c = cbVar;
        mmVar.f17615b |= 1;
        return mlVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        com.google.android.libraries.navigation.internal.ju.ab abVar = this.f27137a;
        if (am.a(abVar.f26944d, iVar.f27137a.f26944d)) {
            com.google.android.libraries.navigation.internal.ju.ab abVar2 = this.f27137a;
            if (am.a(abVar2.f26945e, iVar.f27137a.f26945e)) {
                com.google.android.libraries.navigation.internal.ju.ab abVar3 = this.f27137a;
                if (am.a(abVar3.f26947g, iVar.f27137a.f26947g)) {
                    com.google.android.libraries.navigation.internal.ju.ab abVar4 = this.f27137a;
                    if (am.a(abVar4.f26946f, iVar.f27137a.f26946f)) {
                        com.google.android.libraries.navigation.internal.ju.ab abVar5 = this.f27137a;
                        if (am.a(abVar5.f26950j, iVar.f27137a.f26950j)) {
                            com.google.android.libraries.navigation.internal.ju.r rVar = iVar.f27140d;
                            if (am.a(this.f27140d.a(), rVar.a()) && am.a(this.f27140d.b(), rVar.b())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        com.google.android.libraries.navigation.internal.ju.ab abVar = this.f27137a;
        return Arrays.hashCode(new Object[]{abVar.f26944d, abVar.f26945e, abVar.f26946f, abVar.f26947g, abVar.f26950j, Integer.valueOf(Arrays.hashCode(new Object[]{this.f27140d.a(), this.f27140d.b()}))});
    }
}
