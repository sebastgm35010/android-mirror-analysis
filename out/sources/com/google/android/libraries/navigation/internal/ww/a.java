package com.google.android.libraries.navigation.internal.ww;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f39120a = 67108864;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ClipData f39121b = ClipData.newIntent("", new Intent());

    public static Intent a(Intent intent, int i7) {
        ar.b((i7 & 88) == 0, "Cannot set any dangerous parts of intent to be mutable.");
        ar.b((i7 & 1) == 0 || c(0, 3), "Cannot use Intent.FILL_IN_ACTION unless the action is marked as mutable.");
        ar.b((i7 & 2) == 0 || c(0, 5), "Cannot use Intent.FILL_IN_DATA unless the data is marked as mutable.");
        ar.b((i7 & 4) == 0 || c(0, 9), "Cannot use Intent.FILL_IN_CATEGORIES unless the category is marked as mutable.");
        ar.b((i7 & 128) == 0 || c(0, 17), "Cannot use Intent.FILL_IN_CLIP_DATA unless the clip data is marked as mutable.");
        ar.b(intent.getComponent() != null, "Must set component on Intent.");
        if (c(0, 1)) {
            ar.b(!c(i7, 67108864), "Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE is set.");
        } else {
            ar.b(c(i7, 67108864), "Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if no parts of intent are mutable.");
        }
        Intent intent2 = new Intent(intent);
        if (!c(i7, 67108864)) {
            if (intent2.getPackage() == null) {
                intent2.setPackage(intent2.getComponent().getPackageName());
            }
            if (!c(0, 3) && intent2.getAction() == null) {
                intent2.setAction("");
            }
            if (!c(0, 9) && intent2.getCategories() == null) {
                intent2.addCategory("");
            }
            if (!c(0, 5) && intent2.getData() == null) {
                intent2.setDataAndType(Uri.EMPTY, "*/*");
            }
            if (!c(0, 17) && intent2.getClipData() == null) {
                intent2.setClipData(f39121b);
            }
        }
        return intent2;
    }

    public static PendingIntent b(Context context, Intent intent, int i7) {
        return PendingIntent.getService(context, 0, a(intent, i7), i7);
    }

    private static boolean c(int i7, int i8) {
        return (i7 & i8) == i8;
    }
}
