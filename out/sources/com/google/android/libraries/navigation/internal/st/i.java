package com.google.android.libraries.navigation.internal.st;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteViews f36160a;

    public i(Context context) {
        this.f36160a = new RemoteViews(context.getApplicationContext().getPackageName(), com.google.android.libraries.navigation.internal.ef.e.f23796c);
    }

    public final void a(@ColorInt int i7) {
        j.a(this.f36160a, com.google.android.libraries.navigation.internal.ef.d.f23774g, i7);
    }

    public final void b(CharSequence charSequence) {
        RemoteViews remoteViews = this.f36160a;
        int i7 = com.google.android.libraries.navigation.internal.ef.d.f23776i;
        remoteViews.setTextViewText(i7, charSequence);
        this.f36160a.setViewVisibility(com.google.android.libraries.navigation.internal.ef.d.f23772e, 8);
        this.f36160a.setViewVisibility(com.google.android.libraries.navigation.internal.ef.d.f23773f, 8);
        this.f36160a.setViewVisibility(i7, 0);
    }

    public final void c(Bitmap bitmap) {
        j.b(this.f36160a, com.google.android.libraries.navigation.internal.ef.d.f23775h, bitmap);
    }
}
