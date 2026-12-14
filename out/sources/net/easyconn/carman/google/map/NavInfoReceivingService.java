package net.easyconn.carman.google.map;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.google.android.libraries.mapsplatform.turnbyturn.TurnByTurnManager;
import com.google.android.libraries.mapsplatform.turnbyturn.model.NavInfo;
import f3.b;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class NavInfoReceivingService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Messenger f55320b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TurnByTurnManager f55321f0;

    public final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            L.d("NavInfoReceivingService", "handleMessage: " + message);
            if (7200 == message.what) {
                NavInfo navInfoFromBundle = NavInfoReceivingService.this.f55321f0.readNavInfoFromBundle(message.getData());
                if (navInfoFromBundle != null) {
                    str = "NavInfo: " + GsonUtils.toJson(navInfoFromBundle);
                } else {
                    str = "NavInfo is null";
                }
                L.d("NavInfoReceivingService", str);
                b.j().t(navInfoFromBundle);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f55320b.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        L.d("NavInfoReceivingService", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
        this.f55321f0 = TurnByTurnManager.createInstance();
        HandlerThread handlerThread = new HandlerThread("NavInfoReceivingService");
        handlerThread.start();
        this.f55320b = new Messenger(new a(handlerThread.getLooper()));
    }
}
