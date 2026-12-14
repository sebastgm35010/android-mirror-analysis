package com.google.android.libraries.navigation.internal.e;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.offline.DownloadService;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements NotificationCompat.Extender {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f23470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f23471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f23472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23473d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f23474e = true;

    @Override // androidx.core.app.NotificationCompat.Extender
    public final NotificationCompat.Builder extend(NotificationCompat.Builder builder) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.support.CarNavExtender.EXTENDED", true);
        bundle.putSerializable(DownloadService.KEY_CONTENT_ID, null);
        bundle.putInt("type", 1);
        bundle.putCharSequence(NotificationCompat.EXTRA_TITLE, this.f23470a);
        bundle.putCharSequence("android.title.night", null);
        bundle.putCharSequence(NotificationCompat.EXTRA_TEXT, this.f23471b);
        bundle.putCharSequence("android.text.night", null);
        bundle.putCharSequence("sub_text", null);
        bundle.putCharSequence("sub_text.night", null);
        bundle.putParcelable(NotificationCompat.EXTRA_LARGE_ICON, this.f23472c);
        bundle.putInt("action_icon", 0);
        bundle.putInt("action_icon.night", 0);
        bundle.putParcelable("content_intent", null);
        bundle.putParcelable("content_pending_intent", null);
        bundle.putInt("app_color", 0);
        bundle.putInt("app_night_color", 0);
        bundle.putBoolean("stream_visibility", true);
        bundle.putBoolean("heads_up_visibility", false);
        bundle.putBoolean("ignore_in_stream", false);
        builder.getExtras().putBundle("android.car.EXTENSIONS", bundle);
        return builder;
    }
}
