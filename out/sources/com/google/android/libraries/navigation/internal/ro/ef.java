package com.google.android.libraries.navigation.internal.ro;

import android.speech.tts.TextToSpeech;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class ef implements TextToSpeech.OnInitListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.rp.m f34527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ eg f34528b;

    public ef(eg egVar, com.google.android.libraries.navigation.internal.rp.m mVar) {
        this.f34527a = mVar;
        this.f34528b = egVar;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i7) {
        this.f34528b.f34529a = i7;
        this.f34528b.b(i7, Locale.getDefault(), this.f34527a);
    }
}
