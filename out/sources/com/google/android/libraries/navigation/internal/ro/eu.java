package com.google.android.libraries.navigation.internal.ro;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34596a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.eu");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f34597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f34599d;

    public eu(com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.hi.d dVar2) {
        this.f34597b = dVar;
        this.f34598c = dVar2;
    }

    public final String a() {
        if (!e()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f34596a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1492)).p("getVoiceName() called when VoicePreferenceManager not enabled.");
        }
        String str = this.f34599d;
        return str == null ? b() : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r0
  0x0027: PHI (r0v10 java.lang.String) = (r0v8 java.lang.String), (r0v1 java.lang.String) binds: [B:11:0x003d, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    public final String b() {
        String str = "";
        String strI = this.f34598c.i(com.google.android.libraries.navigation.internal.hi.y.aE, "");
        if (com.google.android.libraries.navigation.internal.ya.am.a(Locale.getDefault(), Locale.forLanguageTag(this.f34598c.i(com.google.android.libraries.navigation.internal.hi.y.aF, ""))) && !strI.isEmpty()) {
            str = strI;
        } else if ((this.f34597b.O().f17367b & 512) != 0) {
            strI = this.f34597b.O().f17379n;
            if (strI == null) {
                ((com.google.android.libraries.navigation.internal.ye.h) f34596a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1493)).p("getVoiceName is null even though hasVoiceName is true, see b/174922295.");
            } else {
                str = strI;
            }
        }
        this.f34599d = str;
        return str;
    }

    public final void c(String str, String str2) {
        if (!e()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f34596a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1494)).p("updateVoicePreferenceInformation() called when VoicePreferenceManager not enabled.");
        }
        this.f34599d = null;
        this.f34598c.s(com.google.android.libraries.navigation.internal.hi.y.aE, str);
        this.f34598c.s(com.google.android.libraries.navigation.internal.hi.y.aF, str2);
    }

    public final boolean d() {
        if (!e()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f34596a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1495)).p("isDefaultMapsVoice() called when VoicePreferenceManager not enabled.");
        }
        return a().equals(this.f34597b.O().f17379n);
    }

    public final boolean e() {
        return this.f34597b.O().f17380o;
    }
}
