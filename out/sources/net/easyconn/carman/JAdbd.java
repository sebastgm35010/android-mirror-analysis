package net.easyconn.carman;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class JAdbd {
    private static final String TAG = "jadbd";

    @NonNull
    private static final JAdbd sJAdbd = new JAdbd();

    @Nullable
    private a mListener;

    @Nullable
    private ParcelFileDescriptor mParcelFileDescriptor;

    public interface a {
        void a(String str);

        void onError(int i7, String str);
    }

    static {
        try {
            System.loadLibrary(TAG);
        } catch (Throwable th) {
            L.e(TAG, th);
        }
    }

    private JAdbd() {
    }

    public static native boolean checkself(int i7);

    static native int convertFormatNeon(int i7, int i8, int i9, byte[] bArr, int i10, byte[] bArr2, int i11);

    public static int convertRGBFormatToYUV(int i7, int i8, int i9, byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (i11 == 4 || i11 == 3) {
            return convertFormatNeon(i7, i8, i9, bArr, i10, bArr2, i11);
        }
        L.e(TAG, "dstFmt is: " + i11);
        return -1;
    }

    @NonNull
    public static JAdbd getInstance() {
        return sJAdbd;
    }

    private native int initAdbd(JAdbd jAdbd, int i7, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onError$0(int i7, String str) {
        a aVar = this.mListener;
        if (aVar == null || i7 == 0) {
            return;
        }
        aVar.onError(i7, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onUuidReceived$1(String str) {
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    private void onError(final int i7, final String str) {
        L.e(TAG, "onError() code=" + i7 + SearchAddress.SEPARATOR + str);
        j.i().h(new Runnable() { // from class: net.easyconn.carman.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54051b.lambda$onError$0(i7, str);
            }
        });
    }

    private void onUuidReceived(final String str) {
        L.d(TAG, "onUuidReceived() uuid=" + str);
        j.i().h(new Runnable() { // from class: net.easyconn.carman.b1
            @Override // java.lang.Runnable
            public final void run() {
                this.f53907b.lambda$onUuidReceived$1(str);
            }
        });
    }

    private native int releaseAdbd();

    public int initJAdbd(ParcelFileDescriptor parcelFileDescriptor, a aVar, String str) {
        L.d(TAG, "initJAdbd() logFile:" + str + " listener:" + aVar);
        try {
            this.mListener = aVar;
            this.mParcelFileDescriptor = parcelFileDescriptor;
            return initAdbd(this, parcelFileDescriptor.getFd(), str);
        } catch (Exception e7) {
            L.e(TAG, e7);
            this.mListener = null;
            return -1;
        }
    }

    public void releaseJAdbd() {
        L.d(TAG, "releaseJAdbd");
        try {
            ParcelFileDescriptor parcelFileDescriptor = this.mParcelFileDescriptor;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
                this.mParcelFileDescriptor = null;
            }
        } catch (IOException e7) {
            L.e(TAG, e7);
        }
        try {
            releaseAdbd();
        } catch (Exception e8) {
            L.e(TAG, e8);
        }
        this.mListener = null;
    }
}
