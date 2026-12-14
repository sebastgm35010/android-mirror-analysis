package com.google.android.libraries.navigation.internal.fl;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.core.os.BuildCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24405a;

    public a(Context context) {
        this.f24405a = context;
    }

    public final boolean a(String str) {
        int i7 = Build.VERSION.SDK_INT;
        if (str.equals("gmm.READ_MEDIA_IMAGES_AND_VIDEO")) {
            return a("android.permission.READ_EXTERNAL_STORAGE");
        }
        if (str.equals("gmm.PARTIAL_READ_MEDIA_IMAGES_AND_VIDEO")) {
            return BuildCompat.isAtLeastU() && a("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !a("gmm.READ_MEDIA_IMAGES_AND_VIDEO");
        }
        return ((str.equals("android.permission.ACCESS_BACKGROUND_LOCATION") || str.equals("android.permission.ACTIVITY_RECOGNITION")) && i7 < 29) || ContextCompat.checkSelfPermission(this.f24405a, str) == 0;
    }
}
