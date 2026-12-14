package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class l extends z5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingIntent f58939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f58940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f58941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f58942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f58943e;

    l(PendingIntent pendingIntent, ScanSettings scanSettings) {
        this.f58939a = pendingIntent;
        this.f58943e = scanSettings.i();
    }

    @Override // z5.l
    public void a(List list) {
        Context context = this.f58940b;
        if (context == null) {
            context = this.f58941c;
        }
        if (context == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f58942d > (jElapsedRealtime - this.f58943e) + 5) {
            return;
        }
        this.f58942d = jElapsedRealtime;
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.CALLBACK_TYPE", 1);
            intent.putParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT", new ArrayList<>(list));
            intent.setExtrasClassLoader(ScanResult.class.getClassLoader());
            this.f58939a.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    @Override // z5.l
    public void b(int i7) {
        Context context = this.f58940b;
        if (context == null) {
            context = this.f58941c;
        }
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.ERROR_CODE", i7);
            this.f58939a.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    @Override // z5.l
    public void c(int i7, ScanResult scanResult) {
        Context context = this.f58940b;
        if (context == null) {
            context = this.f58941c;
        }
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.CALLBACK_TYPE", i7);
            intent.putParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT", new ArrayList<>(Collections.singletonList(scanResult)));
            this.f58939a.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    void d(Context context) {
        this.f58940b = context;
    }

    l(PendingIntent pendingIntent, ScanSettings scanSettings, Service service) {
        this.f58939a = pendingIntent;
        this.f58943e = scanSettings.i();
        this.f58941c = service;
    }
}
