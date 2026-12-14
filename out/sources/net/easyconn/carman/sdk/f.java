package net.easyconn.carman.sdk;

import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.SharedMemory;
import android.system.OsConstants;
import android.text.TextUtils;
import android.view.Surface;
import java.io.FileDescriptor;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class f implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static f f56838k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.easyconn.carman.sdk.a f56839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f56840b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f56841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MemoryFile f56842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ParcelFileDescriptor f56843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SharedMemory f56844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f56846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageReader f56847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Surface f56848j;

    public interface a {
    }

    private f() {
    }

    private boolean b() {
        return !BuildConfigBridge.getImpl().isSdk();
    }

    private Handler g() {
        if (this.f56846h == null) {
            HandlerThread handlerThread = new HandlerThread("screenshot", 10);
            handlerThread.start();
            this.f56846h = new Handler(handlerThread.getLooper());
        }
        return this.f56846h;
    }

    public static f j() {
        if (f56838k == null) {
            synchronized (f.class) {
                try {
                    if (f56838k == null) {
                        f56838k = new f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f56838k;
    }

    private boolean o() {
        if (TextUtils.isEmpty(this.f56841c)) {
            return false;
        }
        try {
            IDataCallback iDataCallback = (IDataCallback) this.f56840b.get(this.f56841c);
            return iDataCallback != null && iDataCallback.isPresentationShow();
        } catch (RemoteException e7) {
            e7.printStackTrace();
            if (e7 instanceof DeadObjectException) {
                L.i("ECSDKService", "client:" + this.f56841c + " is died");
                this.f56840b.remove(this.f56841c);
            }
        }
    }

    private void r() {
        if (b()) {
            if (this.f56839a == null) {
                L.e("ECSDKService", "mCarInfo is null");
                return;
            }
            try {
                for (IDataCallback iDataCallback : this.f56840b.values()) {
                    if (iDataCallback != null) {
                        iDataCallback.sendCaptureConfig(this.f56839a.c(), this.f56839a.b(), this.f56848j);
                    }
                }
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
        }
    }

    private void s(IDataCallback iDataCallback, byte[] bArr) {
        try {
            if (this.f56842d == null) {
                L.i("ECSDKService", "mMemoryFile is null, create new object");
                this.f56842d = new MemoryFile("EC_SDK_AUDIO_DATA", bArr.length);
                FileDescriptor fileDescriptor = (FileDescriptor) MemoryFile.class.getDeclaredMethod("getFileDescriptor", new Class[0]).invoke(this.f56842d, new Object[0]);
                L.i("ECSDKService", "fd:" + fileDescriptor);
                this.f56843e = ParcelFileDescriptor.dup(fileDescriptor);
            } else {
                L.i("ECSDKService", "mMemoryFile is not null");
            }
            this.f56842d.writeBytes(bArr, 0, 0, bArr.length);
            ParcelFileDescriptor parcelFileDescriptor = this.f56843e;
            if (parcelFileDescriptor == null) {
                L.w("ECSDKService", "dup is null");
            } else {
                iDataCallback.sendMemoryFile(parcelFileDescriptor, bArr.length);
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private void t(IDataCallback iDataCallback, byte[] bArr) {
        try {
            if (this.f56844f == null) {
                SharedMemory sharedMemoryCreate = SharedMemory.create("EC_SDK_AUDIO_DATA", bArr.length);
                this.f56844f = sharedMemoryCreate;
                sharedMemoryCreate.setProtect(OsConstants.PROT_READ | OsConstants.PROT_WRITE);
            }
            this.f56844f.mapReadWrite().put(bArr);
            iDataCallback.sendSharedMemory(this.f56844f);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public Map f() {
        return this.f56840b;
    }

    public net.easyconn.carman.sdk.a h() {
        return this.f56839a;
    }

    public String i() {
        return this.f56841c;
    }

    public a k() {
        return null;
    }

    public Surface l() {
        return this.f56848j;
    }

    public synchronized void m() {
        if (b()) {
            if (this.f56839a == null) {
                L.e("ECSDKService", "mCarInfo is null");
                return;
            }
            if (this.f56847i != null) {
                L.i("ECSDKService", "third app ImageReader is created:" + this.f56847i);
                return;
            }
            L.d("ECSDKService", "create third app ImageReader:" + this.f56839a);
            ImageReader imageReaderNewInstance = ImageReader.newInstance(this.f56839a.c(), this.f56839a.b(), 1, 2);
            this.f56847i = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(this, g());
            this.f56848j = this.f56847i.getSurface();
            r();
        }
    }

    public boolean n() {
        return this.f56845g;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public synchronized void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = null;
        try {
            try {
                imageAcquireNextImage = imageReader.acquireNextImage();
                if (!z()) {
                    L.d("ECSDKService", "skip current image");
                    if (imageAcquireNextImage != null) {
                        imageAcquireNextImage.close();
                    }
                    return;
                }
                L.v("ECSDKService", "width:" + imageAcquireNextImage.getWidth() + ",height:" + imageAcquireNextImage.getHeight());
                Image.Plane[] planes = imageAcquireNextImage.getPlanes();
                planes[0].getBuffer();
                planes[0].getPixelStride();
                planes[0].getRowStride();
                L.w("ECSDKService", "listener is null");
                imageAcquireNextImage.close();
            } catch (Exception e7) {
                e7.printStackTrace();
                if (0 != 0) {
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                imageAcquireNextImage.close();
            }
            throw th;
        }
    }

    public synchronized void p() {
        if (b()) {
            try {
                ImageReader imageReader = this.f56847i;
                if (imageReader != null) {
                    imageReader.close();
                    this.f56847i = null;
                }
            } catch (Exception e7) {
                L.e("ECSDKService", e7);
            }
            this.f56848j = null;
            this.f56839a = null;
        }
    }

    public void q(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            for (IDataCallback iDataCallback : this.f56840b.values()) {
                if (iDataCallback != null && iDataCallback.isReceiveAudioData()) {
                    if (Build.VERSION.SDK_INT >= 27) {
                        t(iDataCallback, bArr);
                    } else {
                        s(iDataCallback, bArr);
                    }
                }
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    public void release() {
        MemoryFile memoryFile = this.f56842d;
        if (memoryFile != null) {
            memoryFile.close();
            this.f56842d = null;
        }
        SharedMemory sharedMemory = this.f56844f;
        if (sharedMemory != null) {
            sharedMemory.close();
            this.f56844f = null;
        }
        this.f56840b.clear();
    }

    public void u(String str, IDataCallback iDataCallback) {
        this.f56840b.put(str, iDataCallback);
    }

    public void v(String str, boolean z6) {
        L.i("ECSDKService", "setAppStatus:" + str + ", foreground is:" + z6);
    }

    public void w(net.easyconn.carman.sdk.a aVar) {
        this.f56839a = aVar;
    }

    public void x(String str) {
        this.f56841c = str;
    }

    public void y(String str, boolean z6) {
        L.i("ECSDKService", "setPresentationStatus:" + str + ", show is:" + z6);
    }

    public boolean z() {
        if (b()) {
            return o();
        }
        return false;
    }
}
