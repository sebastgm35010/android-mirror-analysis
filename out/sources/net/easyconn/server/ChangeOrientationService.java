package net.easyconn.server;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.view.View;
import android.view.WindowManager;
import com.google.android.exoplayer2.PlaybackException;

/* JADX INFO: loaded from: classes8.dex */
public class ChangeOrientationService extends Service {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static View f58558f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static WindowManager f58559g0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f58560b = new a();

    public class CustomLayout extends WindowManager.LayoutParams {
        public CustomLayout(int i7) {
            super(0, 0, PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND, 2009, -3);
            ((WindowManager.LayoutParams) this).gravity = 48;
            ((WindowManager.LayoutParams) this).screenOrientation = i7;
        }
    }

    public class a extends Binder {
        public a() {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f58560b;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        f58559g0 = (WindowManager) getSystemService("window");
        int intExtra = intent.getIntExtra("command", 0);
        View view = f58558f0;
        if (view != null) {
            f58559g0.removeViewImmediate(view);
            f58558f0 = null;
        }
        if (intExtra != 200) {
            CustomLayout customLayout = intExtra == 100 ? new CustomLayout(6) : new CustomLayout(0);
            View view2 = new View(this);
            f58558f0 = view2;
            f58559g0.addView(view2, customLayout);
        }
        stopSelf();
        return 2;
    }
}
