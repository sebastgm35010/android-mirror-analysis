package com.google.android.libraries.navigation.internal.ub;

import android.content.SharedPreferences;
import com.google.android.libraries.navigation.internal.hi.y;

/* JADX INFO: loaded from: classes4.dex */
final class s implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f37355a;

    public s(t tVar) {
        this.f37355a = tVar;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        p pVar;
        p pVar2;
        if (str.equals(y.aM.toString()) || str.equals(y.M.toString())) {
            t tVar = this.f37355a;
            boolean z6 = tVar.f37357b;
            tVar.a();
            t tVar2 = this.f37355a;
            boolean z7 = tVar2.f37357b;
            if (z7 == z6 || (pVar = tVar2.f37360e) == null) {
                return;
            }
            pVar.a(z7);
            return;
        }
        if (str.equals(y.aO.toString())) {
            t tVar3 = this.f37355a;
            boolean z8 = tVar3.f37358c;
            tVar3.b();
            t tVar4 = this.f37355a;
            boolean z9 = tVar4.f37358c;
            if (z9 == z8 || (pVar2 = tVar4.f37360e) == null) {
                return;
            }
            pVar2.b(z9);
        }
    }
}
