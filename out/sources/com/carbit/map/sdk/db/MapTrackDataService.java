package com.carbit.map.sdk.db;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.carbit.map.server.MapTrackHttpServer;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/carbit/map/sdk/db/MapTrackDataService;", "Landroid/app/Service;", "()V", "server", "Lcom/carbit/map/server/MapTrackHttpServer;", "thread", "Ljava/lang/Thread;", "onBind", "Landroid/os/IBinder;", "p0", "Landroid/content/Intent;", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE, "", "onDestroy", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapTrackDataService extends Service {
    private MapTrackHttpServer server;

    @Nullable
    private Thread thread;

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent p6) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() throws IOException {
        super.onCreate();
        L.w("MapDataService", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
        MapTrackHttpServer mapTrackHttpServer = new MapTrackHttpServer(this, 3656);
        this.server = mapTrackHttpServer;
        mapTrackHttpServer.start();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.w("MapTrackHttpServer", "onDestroy");
        MapTrackHttpServer mapTrackHttpServer = this.server;
        if (mapTrackHttpServer == null) {
            Intrinsics.B("server");
            mapTrackHttpServer = null;
        }
        mapTrackHttpServer.stop();
        super.onDestroy();
    }
}
