package com.google.android.libraries.navigation.internal.gj;

import android.content.SharedPreferences;
import java.net.URL;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public URL f25014a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f25016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f25017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f25018e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f25015b = null;

    public f(URL url, c cVar, a aVar) {
        this.f25014a = url;
        this.f25017d = cVar;
        this.f25016c = aVar;
    }

    public final synchronized URL a() {
        return this.f25014a;
    }

    public final void b() {
        this.f25018e.getAndSet(true);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
    }
}
