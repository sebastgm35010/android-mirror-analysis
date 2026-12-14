package com.google.android.libraries.navigation.internal.wf;

import android.app.Activity;
import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.TermsAndConditionsCheckOption;
import com.google.android.libraries.navigation.TermsAndConditionsUIParams;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class gg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.we.a f38580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gf.a f38581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ NavigationApi.OnTermsResponseListener f38582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ TermsAndConditionsCheckOption f38583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f38584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f38585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ TermsAndConditionsUIParams f38586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ Activity f38587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ gi f38588i;

    public gg(gi giVar, com.google.android.libraries.navigation.internal.we.a aVar, com.google.android.libraries.navigation.internal.gf.a aVar2, NavigationApi.OnTermsResponseListener onTermsResponseListener, TermsAndConditionsCheckOption termsAndConditionsCheckOption, String str, String str2, TermsAndConditionsUIParams termsAndConditionsUIParams, Activity activity) {
        this.f38580a = aVar;
        this.f38581b = aVar2;
        this.f38582c = onTermsResponseListener;
        this.f38583d = termsAndConditionsCheckOption;
        this.f38584e = str;
        this.f38585f = str2;
        this.f38586g = termsAndConditionsUIParams;
        this.f38587h = activity;
        this.f38588i = giVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bb bbVar = (bb) this.f38588i.f38593a.get();
        if (bbVar != null && bbVar.isAdded()) {
            try {
                bbVar.dismiss();
            } catch (IllegalStateException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1939)).p("suppressing IllegalStateException in dialog.dismiss()");
                return;
            }
        }
        bb bbVarA = ba.a(this.f38580a, new gh(this.f38588i, this.f38581b, this.f38582c), this.f38583d);
        this.f38588i.f38593a = new WeakReference(bbVarA);
        bbVarA.f38293a = this.f38584e;
        bbVarA.f38294b = this.f38585f;
        bbVarA.f38295c = this.f38586g;
        try {
            bbVarA.show(this.f38587h.getFragmentManager(), "navigation-terms");
        } catch (IllegalStateException unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1938)).p("suppressing IllegalStateException in dialog.show()");
        }
    }
}
