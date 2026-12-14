package com.google.android.libraries.navigation.internal.wf;

import android.app.Activity;
import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.TermsAndConditionsCheckOption;
import com.google.android.libraries.navigation.TermsAndConditionsUIParams;

/* JADX INFO: loaded from: classes4.dex */
final class gf implements com.google.android.libraries.navigation.internal.wi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TermsAndConditionsCheckOption f38571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f38572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.we.a f38573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gf.a f38574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f38575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f38576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ TermsAndConditionsUIParams f38577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ NavigationApi.OnTermsResponseListener f38578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ gi f38579i;

    public gf(gi giVar, TermsAndConditionsCheckOption termsAndConditionsCheckOption, Activity activity, com.google.android.libraries.navigation.internal.we.a aVar, com.google.android.libraries.navigation.internal.gf.a aVar2, String str, String str2, TermsAndConditionsUIParams termsAndConditionsUIParams, NavigationApi.OnTermsResponseListener onTermsResponseListener) {
        this.f38571a = termsAndConditionsCheckOption;
        this.f38572b = activity;
        this.f38573c = aVar;
        this.f38574d = aVar2;
        this.f38575e = str;
        this.f38576f = str2;
        this.f38577g = termsAndConditionsUIParams;
        this.f38578h = onTermsResponseListener;
        this.f38579i = giVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void a(com.google.android.libraries.navigation.internal.wi.b bVar) {
        this.f38579i.b(this.f38572b, this.f38573c, this.f38574d, this.f38575e, this.f38576f, this.f38577g, this.f38578h, ((com.google.android.libraries.navigation.internal.wi.a) bVar).f38682b ? this.f38571a : TermsAndConditionsCheckOption.ENABLED);
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void b() {
        this.f38579i.b(this.f38572b, this.f38573c, this.f38574d, this.f38575e, this.f38576f, this.f38577g, this.f38578h, TermsAndConditionsCheckOption.ENABLED);
    }
}
