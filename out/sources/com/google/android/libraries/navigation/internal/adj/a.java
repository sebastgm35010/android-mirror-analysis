package com.google.android.libraries.navigation.internal.adj;

import com.google.android.libraries.navigation.internal.adh.al;
import com.google.android.libraries.navigation.internal.adh.am;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.yy.g;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f15362a;

    static {
        am amVar = am.f15061a;
        al alVar = (al) amVar.q();
        if (!alVar.f15117b.G()) {
            alVar.x();
        }
        bi biVar = alVar.f15117b;
        ((am) biVar).f15063b = -315576000000L;
        if (!biVar.G()) {
            alVar.x();
        }
        ((am) alVar.f15117b).f15064c = -999999999;
        al alVar2 = (al) amVar.q();
        if (!alVar2.f15117b.G()) {
            alVar2.x();
        }
        bi biVar2 = alVar2.f15117b;
        ((am) biVar2).f15063b = 315576000000L;
        if (!biVar2.G()) {
            alVar2.x();
        }
        ((am) alVar2.f15117b).f15064c = 999999999;
        al alVar3 = (al) amVar.q();
        if (!alVar3.f15117b.G()) {
            alVar3.x();
        }
        bi biVar3 = alVar3.f15117b;
        ((am) biVar3).f15063b = 0L;
        if (!biVar3.G()) {
            alVar3.x();
        }
        ((am) alVar3.f15117b).f15064c = 0;
        f15362a = (am) alVar3.v();
    }

    public static am a(long j7) {
        return b(j7 / 1000, (int) ((j7 % 1000) * 1000000));
    }

    static am b(long j7, int i7) {
        if (i7 <= -1000000000 || i7 >= 1000000000) {
            j7 = g.b(j7, i7 / 1000000000);
            i7 %= 1000000000;
        }
        if (j7 > 0 && i7 < 0) {
            i7 += 1000000000;
            j7--;
        }
        if (j7 < 0 && i7 > 0) {
            i7 -= 1000000000;
            j7++;
        }
        al alVar = (al) am.f15061a.q();
        if (!alVar.f15117b.G()) {
            alVar.x();
        }
        bi biVar = alVar.f15117b;
        ((am) biVar).f15063b = j7;
        if (!biVar.G()) {
            alVar.x();
        }
        ((am) alVar.f15117b).f15064c = i7;
        am amVar = (am) alVar.v();
        long j8 = amVar.f15063b;
        int i8 = amVar.f15064c;
        if (j8 < -315576000000L || j8 > 315576000000L || i8 < -999999999 || i8 >= 1000000000 || ((j8 < 0 || i8 < 0) && (j8 > 0 || i8 > 0))) {
            throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(j8), Integer.valueOf(i8)));
        }
        return amVar;
    }
}
