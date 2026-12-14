package com.google.android.libraries.navigation.internal.mw;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.TimeZone;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            DateTimeZone dateTimeZoneForTimeZone = DateTimeZone.forTimeZone(TimeZone.getDefault());
            DateTimeZone.setDefault(dateTimeZoneForTimeZone);
            dateTimeZoneForTimeZone.getID();
        } catch (IllegalArgumentException unused) {
        }
    }
}
