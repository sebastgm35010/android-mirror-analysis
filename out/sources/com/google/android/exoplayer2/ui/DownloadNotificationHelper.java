package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.core.R;
import com.google.android.exoplayer2.offline.Download;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DownloadNotificationHelper {

    @StringRes
    private static final int NULL_STRING_ID = 0;
    private final NotificationCompat.Builder notificationBuilder;

    public DownloadNotificationHelper(Context context, String str) {
        this.notificationBuilder = new NotificationCompat.Builder(context.getApplicationContext(), str);
    }

    private Notification buildEndStateNotification(Context context, @DrawableRes int i7, @Nullable PendingIntent pendingIntent, @Nullable String str, @StringRes int i8) {
        return buildNotification(context, i7, pendingIntent, str, i8, 0, 0, false, false, true);
    }

    private Notification buildNotification(Context context, @DrawableRes int i7, @Nullable PendingIntent pendingIntent, @Nullable String str, @StringRes int i8, int i9, int i10, boolean z6, boolean z7, boolean z8) {
        this.notificationBuilder.setSmallIcon(i7);
        this.notificationBuilder.setContentTitle(i8 == 0 ? null : context.getResources().getString(i8));
        this.notificationBuilder.setContentIntent(pendingIntent);
        this.notificationBuilder.setStyle(str != null ? new NotificationCompat.BigTextStyle().bigText(str) : null);
        this.notificationBuilder.setProgress(i9, i10, z6);
        this.notificationBuilder.setOngoing(z7);
        this.notificationBuilder.setShowWhen(z8);
        return this.notificationBuilder.build();
    }

    public Notification buildDownloadCompletedNotification(Context context, @DrawableRes int i7, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        return buildEndStateNotification(context, i7, pendingIntent, str, R.string.exo_download_completed);
    }

    public Notification buildDownloadFailedNotification(Context context, @DrawableRes int i7, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        return buildEndStateNotification(context, i7, pendingIntent, str, R.string.exo_download_failed);
    }

    @Deprecated
    public Notification buildProgressNotification(Context context, @DrawableRes int i7, @Nullable PendingIntent pendingIntent, @Nullable String str, List<Download> list) {
        return buildProgressNotification(context, i7, pendingIntent, str, list, 0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    public Notification buildProgressNotification(Context context, @DrawableRes int i7, @Nullable PendingIntent pendingIntent, @Nullable String str, List<Download> list, int i8) {
        int i9;
        int i10;
        boolean z6;
        int i11;
        int i12;
        boolean z7;
        float percentDownloaded;
        boolean z8;
        float f7 = 0.0f;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        int i13 = 0;
        boolean z14 = true;
        for (int i14 = 0; i14 < list.size(); i14++) {
            Download download = list.get(i14);
            int i15 = download.state;
            if (i15 == 0) {
                z11 = true;
            } else if (i15 == 2) {
                percentDownloaded = download.getPercentDownloaded();
                if (percentDownloaded != -1.0f) {
                    f7 += percentDownloaded;
                    z14 = false;
                }
                if (download.getBytesDownloaded() > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z12 |= z8;
                i13++;
                z10 = true;
            } else if (i15 == 5) {
                z13 = true;
            } else if (i15 == 7) {
                percentDownloaded = download.getPercentDownloaded();
                if (percentDownloaded != -1.0f) {
                    f7 += percentDownloaded;
                    z14 = false;
                }
                if (download.getBytesDownloaded() > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z12 |= z8;
                i13++;
                z10 = true;
            }
        }
        if (!z10) {
            if (!z11 || i8 == 0) {
                if (z13) {
                    i10 = R.string.exo_download_removing;
                } else {
                    i9 = 0;
                }
                z6 = true;
            } else {
                i9 = (i8 & 2) != 0 ? R.string.exo_download_paused_for_wifi : (i8 & 1) != 0 ? R.string.exo_download_paused_for_network : R.string.exo_download_paused;
                z6 = false;
            }
            if (z6) {
                if (z10) {
                    int i16 = (int) (f7 / i13);
                    if (z14 && z12) {
                        z9 = true;
                    }
                    i12 = i16;
                    z7 = z9;
                } else {
                    i12 = 0;
                    z7 = true;
                }
                i11 = 100;
            } else {
                i11 = 0;
                i12 = 0;
                z7 = false;
            }
            return buildNotification(context, i7, pendingIntent, str, i9, i11, i12, z7, true, false);
        }
        i10 = R.string.exo_download_downloading;
        i9 = i10;
        z6 = true;
        if (z6) {
            if (z10) {
                int i17 = (int) (f7 / i13);
                if (z14) {
                    z9 = true;
                }
                i12 = i17;
                z7 = z9;
            } else {
                i12 = 0;
                z7 = true;
            }
            i11 = 100;
        } else {
            i11 = 0;
            i12 = 0;
            z7 = false;
        }
        return buildNotification(context, i7, pendingIntent, str, i9, i11, i12, z7, true, false);
    }
}
