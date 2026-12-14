package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ScannerService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f58903b = new Object();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private HashMap f58904f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Handler f58905g0;

    private void a(List list, ScanSettings scanSettings, PendingIntent pendingIntent, int i7) {
        l lVar = new l(pendingIntent, scanSettings, this);
        synchronized (this.f58903b) {
            this.f58904f0.put(Integer.valueOf(i7), lVar);
        }
        try {
            b.a().c(list, scanSettings, lVar, this.f58905g0);
        } catch (Exception e7) {
            Log.w("ScannerService", "Starting scanning failed", e7);
        }
    }

    private void b(int i7) {
        z5.l lVar;
        boolean zIsEmpty;
        synchronized (this.f58903b) {
            lVar = (z5.l) this.f58904f0.remove(Integer.valueOf(i7));
            zIsEmpty = this.f58904f0.isEmpty();
        }
        if (lVar == null) {
            return;
        }
        try {
            b.a().d(lVar);
        } catch (Exception e7) {
            Log.w("ScannerService", "Stopping scanning failed", e7);
        }
        if (zIsEmpty) {
            stopSelf();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f58904f0 = new HashMap();
        this.f58905g0 = new Handler();
    }

    @Override // android.app.Service
    public void onDestroy() {
        b bVarA = b.a();
        Iterator it = this.f58904f0.values().iterator();
        while (it.hasNext()) {
            try {
                bVarA.d((z5.l) it.next());
            } catch (Exception unused) {
            }
        }
        this.f58904f0.clear();
        this.f58904f0 = null;
        this.f58905g0 = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        boolean zContainsKey;
        boolean zIsEmpty;
        if (intent != null) {
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_PENDING_INTENT");
            int intExtra = intent.getIntExtra("no.nordicsemi.android.support.v18.REQUEST_CODE", 0);
            boolean booleanExtra = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_START", false);
            boolean z6 = !booleanExtra;
            if (pendingIntent == null) {
                synchronized (this.f58903b) {
                    zIsEmpty = this.f58904f0.isEmpty();
                }
                if (zIsEmpty) {
                    stopSelf();
                }
                return 2;
            }
            synchronized (this.f58903b) {
                zContainsKey = this.f58904f0.containsKey(Integer.valueOf(intExtra));
            }
            if (booleanExtra && !zContainsKey) {
                List parcelableArrayListExtra = intent.getParcelableArrayListExtra("no.nordicsemi.android.support.v18.EXTRA_FILTERS");
                ScanSettings scanSettingsA = (ScanSettings) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_SETTINGS");
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = Collections.emptyList();
                }
                if (scanSettingsA == null) {
                    scanSettingsA = new ScanSettings.b().a();
                }
                a(parcelableArrayListExtra, scanSettingsA, pendingIntent, intExtra);
            } else if (z6 && zContainsKey) {
                b(intExtra);
            }
        }
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
    }
}
