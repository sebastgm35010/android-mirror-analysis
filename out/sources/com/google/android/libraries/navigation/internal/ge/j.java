package com.google.android.libraries.navigation.internal.ge;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24826d;

    public j(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f24823a = aVar;
        this.f24824b = aVar2;
        this.f24825c = aVar3;
        this.f24826d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        final i iVar = new i((Context) this.f24823a.a(), ((y) this.f24824b).a());
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f24825c).a();
        final com.google.android.libraries.navigation.internal.aff.a aVar = this.f24826d;
        blVarA.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ge.f
            @Override // java.lang.Runnable
            public final void run() {
                boolean z6 = ((com.google.android.libraries.navigation.internal.ig.n) aVar).a().f10375o;
                i iVar2 = iVar;
                if (!z6) {
                    iVar2.f24818b.d();
                    return;
                }
                TelephonyManager telephonyManager = iVar2.f24819c;
                String simCountryIso = telephonyManager.getSimCountryIso();
                if (aq.c(simCountryIso) && telephonyManager.getPhoneType() != 2) {
                    simCountryIso = telephonyManager.getNetworkCountryIso();
                }
                if (aq.c(simCountryIso)) {
                    simCountryIso = Locale.getDefault().getCountry();
                }
                iVar2.f24822f = simCountryIso.toUpperCase(Locale.ROOT);
                if (i.e(iVar2.f24817a)) {
                    iVar2.f24818b.f(iVar2.f24822f);
                }
            }
        });
        return iVar;
    }
}
