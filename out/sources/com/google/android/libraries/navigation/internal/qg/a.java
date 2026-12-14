package com.google.android.libraries.navigation.internal.qg;

import com.google.android.libraries.navigation.internal.yc.er;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.qh.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final er f33619a = er.t(Pattern.compile(String.format("https?://(www.)?%s.*", "mapsresources-pa\\.googleapis\\.com")), Pattern.compile(String.format("https?://(www.)?%s.*", "google\\.com")), Pattern.compile(String.format("https?://(www.)?%s.*", "tactile\\.sandbox\\.google\\.com")), Pattern.compile(String.format("https?://(www.)?%s.*", "gstatic\\.com")));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gs.f f33620b;

    public a(com.google.android.libraries.navigation.internal.gs.f fVar) {
        this.f33620b = fVar;
    }
}
