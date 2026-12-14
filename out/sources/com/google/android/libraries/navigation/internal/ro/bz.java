package com.google.android.libraries.navigation.internal.ro;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f34381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bx f34383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34384d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f34385e = "CannedSpeechManager#loadBundleByFilename()";

    public bz(Locale locale, String str, bx bxVar) {
        this.f34381a = locale;
        this.f34382b = str;
        this.f34383c = bxVar;
    }

    final com.google.android.libraries.navigation.internal.aeg.af a() {
        com.google.android.libraries.navigation.internal.aeg.ae aeVar = (com.google.android.libraries.navigation.internal.aeg.ae) com.google.android.libraries.navigation.internal.aeg.af.f17697a.q();
        if (!aeVar.f15117b.G()) {
            aeVar.x();
        }
        String str = this.f34382b;
        com.google.android.libraries.navigation.internal.aeg.af afVar = (com.google.android.libraries.navigation.internal.aeg.af) aeVar.f15117b;
        afVar.f17699b |= 2;
        afVar.f17701d = "/file/".concat(String.valueOf(str));
        String str2 = this.f34385e;
        if (!aeVar.f15117b.G()) {
            aeVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = aeVar.f15117b;
        com.google.android.libraries.navigation.internal.aeg.af afVar2 = (com.google.android.libraries.navigation.internal.aeg.af) biVar;
        afVar2.f17699b |= 8;
        afVar2.f17702e = str2;
        bx bxVar = this.f34383c;
        if (bxVar != null) {
            if (!biVar.G()) {
                aeVar.x();
            }
            long j7 = bxVar.f34374b;
            com.google.android.libraries.navigation.internal.aeg.af afVar3 = (com.google.android.libraries.navigation.internal.aeg.af) aeVar.f15117b;
            afVar3.f17699b |= 1;
            afVar3.f17700c = j7;
        }
        return (com.google.android.libraries.navigation.internal.aeg.af) aeVar.v();
    }

    public final String toString() {
        return "Locale=" + String.valueOf(this.f34381a) + ", filename=" + this.f34382b;
    }
}
