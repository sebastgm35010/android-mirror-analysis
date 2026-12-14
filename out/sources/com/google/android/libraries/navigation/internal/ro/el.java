package com.google.android.libraries.navigation.internal.ro;

import android.app.Application;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class el implements com.google.android.libraries.navigation.internal.rp.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f34546a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.el");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f34547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f34548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.p003if.h f34549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sl.c f34550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.by f34551f = new com.google.android.libraries.navigation.internal.ze.by();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextToSpeech f34552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f34553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Locale f34554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ec f34555j;

    public el(Application application, Executor executor, com.google.android.libraries.navigation.internal.p003if.h hVar, com.google.android.libraries.navigation.internal.sl.c cVar, ec ecVar) {
        this.f34547b = application;
        this.f34548c = executor;
        this.f34549d = hVar;
        this.f34550e = cVar;
        this.f34555j = ecVar;
    }

    static boolean d(Locale locale, Locale locale2) {
        boolean zEquals = locale.getCountry().equals(locale2.getCountry());
        try {
            return zEquals | locale.getISO3Country().equals(locale2.getCountry());
        } catch (MissingResourceException unused) {
            return zEquals;
        }
    }

    static boolean e(Locale locale, Locale locale2) {
        if (locale2 == null) {
            return false;
        }
        boolean zEquals = locale.getLanguage().equals(locale2.getLanguage());
        try {
            return zEquals | locale.getISO3Language().equals(locale2.getLanguage());
        } catch (MissingResourceException unused) {
            return zEquals;
        }
    }

    static boolean f(Locale locale, Locale locale2) {
        return locale != null && locale2 != null && e(locale, locale2) && d(locale, locale2);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.o
    public final int a(Locale locale) {
        int i7 = -2;
        if (locale == null) {
            return -2;
        }
        try {
            TextToSpeech textToSpeech = this.f34552g;
            int language = textToSpeech != null ? textToSpeech.setLanguage(locale) : -1;
            Locale localeC = c();
            boolean zF = f(locale, localeC);
            boolean zE = e(locale, localeC);
            if (language == -2 || language == -1) {
                i7 = language;
            } else if (zF) {
                i7 = 1;
            } else if (zE) {
                i7 = 0;
            }
            this.f34554i = localeC;
            return i7;
        } catch (Exception e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f34546a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1447)).p("Exception in TTS.setLanguage()");
            return -1;
        }
    }

    public final String b() {
        if (this.f34552g == null) {
            return null;
        }
        try {
            return (String) TextToSpeech.class.getMethod("getCurrentEngine", new Class[0]).invoke(this.f34552g, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rp.o
    public final Locale c() {
        try {
            TextToSpeech textToSpeech = this.f34552g;
            if (textToSpeech != null) {
                return textToSpeech.getLanguage();
            }
            return null;
        } catch (Exception e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f34546a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1466)).p("Exception calling getLanguage()");
            return new Locale(CrashHianalyticsData.EVENT_ID_CRASH);
        }
    }

    public final boolean g(Voice voice, String str) {
        TextToSpeech textToSpeech = this.f34552g;
        if (textToSpeech == null || textToSpeech.setVoice(voice) != 0) {
            this.f34553h = null;
            return false;
        }
        this.f34553h = str;
        return true;
    }
}
