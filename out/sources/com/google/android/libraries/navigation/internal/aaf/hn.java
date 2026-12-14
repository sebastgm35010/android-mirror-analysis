package com.google.android.libraries.navigation.internal.aaf;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class hn implements gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6915a = "hn";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.ya.br f6916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f6917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CopyOnWriteArrayList f6918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public String f6921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public String f6922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final Executor f6923i;

    public hn(@NonNull com.google.android.libraries.navigation.internal.ya.br brVar) {
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        com.google.android.libraries.navigation.internal.aad.s.k(brVar, "drd");
        this.f6916b = brVar;
        this.f6923i = executorA;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f6917c = zVar;
        this.f6918d = new CopyOnWriteArrayList();
        this.f6919e = false;
        this.f6920f = false;
        this.f6921g = "";
        this.f6922h = "";
    }

    public final void a() {
        this.f6917c.a();
        com.google.android.libraries.navigation.internal.aad.p.f(f6915a, 4);
        if (this.f6919e || this.f6920f) {
            for (hf hfVar : this.f6918d) {
                String str = this.f6921g;
                String str2 = this.f6922h;
                hfVar.f6880b.a();
                if (!hfVar.f6886h) {
                    hfVar.f6886h = true;
                    hfVar.f6887i = str;
                    com.google.android.libraries.navigation.internal.aad.p.c(str);
                    hfVar.f6884f.a(str2);
                    hfVar.E();
                    ((View) hfVar.f6879a).setVisibility(4);
                    hfVar.f6881c.f6896a.setVisibility(4);
                    hfVar.f6884f.f6333a.setVisibility(0);
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gh
    public final void e(final boolean z6, final boolean z7, @Nullable final String str, @Nullable final String str2) {
        com.google.android.libraries.navigation.internal.aad.p.f(f6915a, 4);
        this.f6923i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.hm
            /* JADX WARN: Code duplicated, block: B:8:0x002f  */
            @Override // java.lang.Runnable
            public final void run() {
                hn hnVar = this.f6910a;
                hnVar.f6917c.a();
                com.google.android.libraries.navigation.internal.aad.p.f(hn.f6915a, 4);
                boolean z8 = z6;
                hnVar.f6919e = z8;
                boolean z9 = z7;
                hnVar.f6920f = z9;
                if (z8) {
                    if (z9) {
                        hnVar.f6921g = "The Google Maps SDK for Android Street View service has been disabled for this application. This might be because of an incorrectly configured project, or an invalid API key. See the Google API console: https://console.developers.google.com, and information about Obtaining an API key: https://developers.google.com/maps/documentation/android-sdk/signup.";
                        hnVar.f6922h = "Map disabled because Quota status is BLOCKED";
                    } else {
                        hnVar.f6921g = "The number of requests has exceeded the usage limits for the Google Maps SDK for Android Street View service.";
                        hnVar.f6922h = "Map disabled because Quota is EXCEEDED";
                    }
                } else if (z9) {
                    hnVar.f6921g = "The Google Maps SDK for Android Street View service has been disabled for this application. This might be because of an incorrectly configured project, or an invalid API key. See the Google API console: https://console.developers.google.com, and information about Obtaining an API key: https://developers.google.com/maps/documentation/android-sdk/signup.";
                    hnVar.f6922h = "Map disabled because Quota status is BLOCKED";
                } else {
                    hnVar.f6921g = "";
                    hnVar.f6922h = "";
                }
                String str3 = str;
                if (str3 != null) {
                    hnVar.f6922h = str3;
                }
                String str4 = str2;
                if (str4 != null) {
                    hnVar.f6921g = str4;
                }
                String strA = com.google.android.libraries.navigation.internal.aad.y.f6126b.a("debug.mapview.quota", "");
                String str5 = String.format("ADB[%s]=%s => ", "debug.mapview.quota", strA);
                if ("blocked".equalsIgnoreCase(strA)) {
                    hnVar.f6919e = false;
                    hnVar.f6920f = true;
                    hnVar.f6921g = str5.concat("The Google Maps SDK for Android Street View service has been disabled for this application. This might be because of an incorrectly configured project, or an invalid API key. See the Google API console: https://console.developers.google.com, and information about Obtaining an API key: https://developers.google.com/maps/documentation/android-sdk/signup.");
                    hnVar.f6922h = str5.concat("Map disabled because Quota status is BLOCKED");
                } else if ("exceeded".equalsIgnoreCase(strA)) {
                    hnVar.f6919e = true;
                    hnVar.f6920f = false;
                    hnVar.f6921g = str5.concat("The number of requests has exceeded the usage limits for the Google Maps SDK for Android Street View service.");
                    hnVar.f6922h = str5.concat("Map disabled because Quota is EXCEEDED");
                } else if ("ok".equalsIgnoreCase(strA)) {
                    hnVar.f6919e = false;
                    hnVar.f6920f = false;
                    hnVar.f6921g = "";
                    hnVar.f6922h = "";
                }
                if (hnVar.f6920f) {
                    ((com.google.android.libraries.navigation.internal.aae.q) hnVar.f6916b.a()).v();
                }
                hnVar.a();
            }
        });
    }
}
