package com.google.android.libraries.navigation.internal.nm;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.libraries.navigation.internal.kq.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements x {
    @Override // com.google.android.libraries.navigation.internal.kq.x
    public final long a(long j7) {
        if (j7 < 0) {
            return 0L;
        }
        if (j7 < 128) {
            return j7;
        }
        if (j7 >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        int i7 = (int) j7;
        return i7 & ((-1) << (25 - Integer.numberOfLeadingZeros(i7)));
    }
}
