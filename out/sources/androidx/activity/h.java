package androidx.activity;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f1406a;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.f1406a.run();
    }
}
