package com.google.android.libraries.navigation.internal.tf;

import net.easyconn.carman.common.view.BaseCoverLayout;

/* JADX INFO: loaded from: classes4.dex */
public enum a {
    ON_CREATE(BaseCoverLayout.ADD_COVER_FROM_ON_CREATE),
    ON_START("onStart"),
    ON_RESUME("onResume"),
    ON_PAUSE("onPause"),
    ON_STOP("onStop"),
    ON_DESTROY("onDestroy");


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f36493h;

    a(String str) {
        this.f36493h = str;
    }

    final String a() {
        return "NavView.".concat(String.valueOf(this.f36493h));
    }
}
