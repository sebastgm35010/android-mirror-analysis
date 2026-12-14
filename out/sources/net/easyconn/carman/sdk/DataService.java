package net.easyconn.carman.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class DataService extends Service {

    private class b extends IRemoteService.Stub {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f56819b;

        private b() {
            this.f56819b = f.j();
        }

        @Override // net.easyconn.carman.sdk.IRemoteService.Stub, net.easyconn.carman.sdk.IRemoteService
        public void processAudio(byte[] bArr, int i7) {
            DataService.this.enforceCallingPermission("easyconn.sdk.permission.DATA_SERVICE", "processAudio");
            this.f56819b.k();
            Log.w("ServiceStubImpl", "listener is null");
        }

        @Override // net.easyconn.carman.sdk.IRemoteService.Stub, net.easyconn.carman.sdk.IRemoteService
        public void setAppStatus(String str, boolean z6) {
            DataService.this.enforceCallingPermission("easyconn.sdk.permission.DATA_SERVICE", "setAppStatus");
            Log.i("ServiceStubImpl", "setAppStatus:" + str + "," + z6);
            this.f56819b.v(str, z6);
            if (z6) {
                this.f56819b.x(str);
            }
        }

        @Override // net.easyconn.carman.sdk.IRemoteService.Stub, net.easyconn.carman.sdk.IRemoteService
        public void setCallback(String str, boolean z6, IDataCallback iDataCallback) {
            DataService.this.enforceCallingPermission("easyconn.sdk.permission.DATA_SERVICE", "setCallback");
            setAppStatus(str, z6);
            this.f56819b.u(str, iDataCallback);
            net.easyconn.carman.sdk.a aVarH = this.f56819b.h();
            if (aVarH == null || iDataCallback == null) {
                return;
            }
            L.d("ServiceStubImpl", "send carInfo to:" + str + "," + aVarH);
            iDataCallback.sendCaptureConfig(aVarH.c(), aVarH.b(), this.f56819b.l());
            iDataCallback.onConnectStatusChange(this.f56819b.n());
        }

        @Override // net.easyconn.carman.sdk.IRemoteService.Stub, net.easyconn.carman.sdk.IRemoteService
        public void setPresentationStatus(String str, boolean z6) {
            DataService.this.enforceCallingPermission("easyconn.sdk.permission.DATA_SERVICE", "setPresentationStatus");
            Log.i("ServiceStubImpl", "setPresentationStatus:" + str + "," + z6);
            this.f56819b.y(str, z6);
            this.f56819b.k();
        }

        @Override // net.easyconn.carman.sdk.IRemoteService.Stub, net.easyconn.carman.sdk.IRemoteService
        public void startAudio(int i7, int i8, int i9) {
            DataService.this.enforceCallingPermission("easyconn.sdk.permission.DATA_SERVICE", "startAudio");
            this.f56819b.k();
            Log.w("ServiceStubImpl", "listener is null");
        }

        @Override // net.easyconn.carman.sdk.IRemoteService.Stub, net.easyconn.carman.sdk.IRemoteService
        public void startCarMICRecord(boolean z6) {
            DataService.this.enforceCallingPermission("easyconn.sdk.permission.DATA_SERVICE", "startCarMICRecord");
            this.f56819b.k();
            Log.w("ServiceStubImpl", "listener is null");
        }

        @Override // net.easyconn.carman.sdk.IRemoteService.Stub, net.easyconn.carman.sdk.IRemoteService
        public void stopAudio() {
            DataService.this.enforceCallingPermission("easyconn.sdk.permission.DATA_SERVICE", "stopAudio");
            this.f56819b.k();
            Log.w("ServiceStubImpl", "listener is null");
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        enforceCallingPermission("easyconn.sdk.permission.DATA_SERVICE", "onBind");
        L.d("DataService", "onBind current thread: " + Thread.currentThread().getName());
        f.j().k();
        return new b();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        L.d("DataService", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        L.d("DataService", "onDestroy");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        L.d("DataService", "onStartCommand");
        return super.onStartCommand(intent, i7, i8);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        L.d("DataService", "onUnbind");
        return super.onUnbind(intent);
    }
}
