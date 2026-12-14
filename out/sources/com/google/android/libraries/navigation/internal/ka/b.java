package com.google.android.libraries.navigation.internal.ka;

import com.google.android.libraries.navigation.internal.yc.fu;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final fu f27300a = fu.s("en-GB", "fr-CA", "pt-BR", "pt-PT", "ro-MD", "sr-ME", "zh-CN", "zh-TW");

    public static String a(Locale locale) {
        String language = locale.getLanguage();
        String str = language + "-" + locale.getCountry().toUpperCase(Locale.US);
        return f27300a.contains(str) ? str : language;
    }
}
