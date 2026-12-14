package net.easyconn.server;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.provider.Settings;
import android.text.format.Time;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static OtaSendFileDialog f58668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f58669b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static byte[] f58670c = new byte[8];

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f58671b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Context f58672f0;

        /* JADX INFO: renamed from: net.easyconn.server.l$a$a, reason: collision with other inner class name */
        class C0309a implements OtaSendFileDialog.b {
            C0309a() {
            }

            @Override // net.easyconn.server.OtaSendFileDialog.b
            public void a() {
                l.j();
            }
        }

        a(boolean z6, Context context) {
            this.f58671b = z6;
            this.f58672f0 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                p.e();
            } catch (Exception e7) {
                L.e("Utils", e7);
            }
            if (!this.f58671b || l.o()) {
                return;
            }
            OtaSendFileDialog unused = l.f58668a = (OtaSendFileDialog) net.easyconn.carman.common.base.mirror.d.a(OtaSendFileDialog.class);
            if (l.f58668a != null) {
                try {
                    String strE = t5.c.e(this.f58672f0, "/net_easyconn_update_5.0.json");
                    if (strE != null && strE.length() > 0) {
                        l.f58668a.setVersionName(new JSONObject(strE).getString("new_version_name"));
                    }
                } catch (JSONException e8) {
                    L.e("Utils", e8);
                }
                l.f58668a.setActionListener(new C0309a());
                l.f58668a.show();
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f58674b;

        b(int i7) {
            this.f58674b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l.o()) {
                l.f58668a.setProgress(this.f58674b);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l.o()) {
                l.f58668a.onDownloadSuccess();
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l.o()) {
                l.f58668a.onDownloadFinish();
            }
        }
    }

    public static String a() {
        Time time = new Time();
        time.setToNow();
        return time.format("%Y-%m-%d %H:%M:%S");
    }

    public static final int f(byte[] bArr) {
        return (bArr[0] << 24) + ((bArr[1] & 255) << 16) + ((bArr[2] & 255) << 8) + (bArr[3] & 255);
    }

    public static boolean g(String str, JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("file_sum");
            L.e("Utils", " file sum in json:" + string);
            File file = new File(FileStorageManager.getOtaDir(), str);
            if (!file.exists()) {
                return false;
            }
            String strM = m(file);
            L.e("Utils", str + " md5:" + strM + " file sum in json:" + string);
            return string.equals(strM);
        } catch (Exception e7) {
            L.e("Utils", e7);
            return false;
        }
    }

    public static final byte[] h(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    private static String i(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i7 = 0; i7 < bArr.length; i7++) {
            int i8 = (bArr[i7] >>> 4) & 15;
            int i9 = 0;
            while (true) {
                if (i8 < 0 || i8 > 9) {
                    stringBuffer.append((char) (i8 + 87));
                } else {
                    stringBuffer.append((char) (i8 + 48));
                }
                i8 = bArr[i7] & 15;
                int i10 = i9 + 1;
                if (i9 >= 1) {
                    break;
                }
                i9 = i10;
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j() {
        OtaSendFileDialog otaSendFileDialog = f58668a;
        if (otaSendFileDialog != null) {
            otaSendFileDialog.dismiss();
            f58668a = null;
        }
    }

    public static String k(Context context) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            return null;
        }
        String address = defaultAdapter.getAddress();
        if (!address.equals("02:00:00:00:00:00")) {
            return address;
        }
        try {
            return Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
        } catch (Exception unused) {
            return address;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    public static int l(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter == null) {
            return -1;
        }
        if (!bluetoothAdapter.isEnabled()) {
            return 0;
        }
        int profileConnectionState = bluetoothAdapter.getProfileConnectionState(2);
        int profileConnectionState2 = bluetoothAdapter.getProfileConnectionState(1);
        int profileConnectionState3 = bluetoothAdapter.getProfileConnectionState(3);
        if (profileConnectionState != 2) {
            if (profileConnectionState2 == 2) {
                profileConnectionState = profileConnectionState2;
            } else if (profileConnectionState3 == 2) {
                profileConnectionState = profileConnectionState3;
            }
            if (profileConnectionState != -1) {
                return 1;
            }
        } else if (profileConnectionState != -1) {
            return 1;
        }
        return 2;
    }

    public static String m(File file) {
        if (!file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i7 = fileInputStream.read(bArr, 0, 1024);
                if (i7 == -1) {
                    fileInputStream.close();
                    return i(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i7);
            }
        } catch (Exception e7) {
            L.e("Utils", e7);
            return null;
        }
    }

    public static final byte[] n(int i7) {
        return new byte[]{(byte) (i7 >>> 24), (byte) (i7 >>> 16), (byte) (i7 >>> 8), (byte) i7};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean o() {
        OtaSendFileDialog otaSendFileDialog = f58668a;
        return otaSendFileDialog != null && otaSendFileDialog.isShowing();
    }

    public static String p(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b7 : bArrDigest) {
                int i7 = b7 & 255;
                if (i7 < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i7));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e7);
        } catch (NoSuchAlgorithmException e8) {
            throw new RuntimeException("Huh, MD5 should be supported?", e8);
        }
    }

    public static byte[] q(InputStream inputStream, int i7) throws IOException {
        byte[] bArr = new byte[i7];
        int i8 = 0;
        while (i8 < i7) {
            int i9 = i7 - i8;
            if (i9 > 4096) {
                i9 = 4096;
            }
            int i10 = inputStream.read(bArr, i8, i9);
            if (i10 <= 0) {
                throw new IOException("Unable to read socket!");
            }
            i8 += i10;
        }
        return bArr;
    }

    public static final File r(BufferedInputStream bufferedInputStream, String str) throws IOException {
        String strT = t(bufferedInputStream);
        int iF = f(q(bufferedInputStream, 4));
        File file = new File(str, strT);
        if ((file.exists() && !file.delete()) || !file.createNewFile()) {
            return null;
        }
        Runtime.getRuntime().exec("chown shell:shell " + file.getAbsolutePath());
        Runtime.getRuntime().exec("chmod 777 " + file.getAbsolutePath());
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        int i7 = 0;
        while (i7 < iF) {
            int i8 = i7 + 4096 < iF ? 4096 : iF - i7;
            i7 += i8;
            fileOutputStream.write(q(bufferedInputStream, i8), 0, i8);
            fileOutputStream.flush();
        }
        fileOutputStream.close();
        return file;
    }

    public static final int s(InputStream inputStream) {
        return f(q(inputStream, 4));
    }

    public static final String t(BufferedInputStream bufferedInputStream) throws IOException {
        L.d("ECupdate", "receiveString start!");
        byte[] bArrQ = q(bufferedInputStream, 4);
        L.d("ECupdate", "receiveString lengthByteArray[0]=" + ((int) bArrQ[0]));
        L.d("ECupdate", "receiveString lengthByteArray[1]=" + ((int) bArrQ[1]));
        L.d("ECupdate", "receiveString lengthByteArray[2]=" + ((int) bArrQ[2]));
        L.d("ECupdate", "receiveString lengthByteArray[3]=" + ((int) bArrQ[3]));
        int iF = f(bArrQ);
        if (iF > 10240) {
            return "lengthError";
        }
        L.d("ECupdate", "receiveString length=" + iF);
        return new String(q(bufferedInputStream, iF));
    }

    public static final void u(BufferedOutputStream bufferedOutputStream, Bitmap bitmap) throws IOException {
        if (bitmap == null) {
            x(bufferedOutputStream, 0);
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bufferedOutputStream.write(h(n(byteArray.length), byteArray));
        bufferedOutputStream.flush();
    }

    public static void v(Context context, BufferedOutputStream bufferedOutputStream, File file) {
        d dVar;
        boolean z6 = context != null;
        net.easyconn.carman.j.p(new a(z6, context));
        try {
            f58669b.set(false);
            L.d("Utils", "sendFile start");
            y(bufferedOutputStream, file.getName());
            int length = (int) file.length();
            bufferedOutputStream.write(n(length));
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4096];
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j7 = 0;
            while (true) {
                int i7 = fileInputStream.read(bArr);
                if (i7 == -1 || f58669b.get()) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, i7);
                bufferedOutputStream.flush();
                j7 += (long) i7;
                if (z6 && System.currentTimeMillis() - jCurrentTimeMillis >= 1000) {
                    int i8 = (int) ((100 * j7) / ((long) length));
                    net.easyconn.carman.j.p(new b(i8));
                    L.v("Utils", "sendOtaFile() progress:" + i8);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            AtomicBoolean atomicBoolean = f58669b;
            if (!atomicBoolean.get() && z6) {
                net.easyconn.carman.j.p(new c());
            }
            fileInputStream.close();
            atomicBoolean.set(true);
            if (z6) {
                dVar = new d();
                net.easyconn.carman.j.p(dVar);
            }
        } catch (Throwable th) {
            try {
                L.e("Utils", th.getMessage());
                f58669b.set(true);
                if (!z6) {
                } else {
                    dVar = new d();
                }
            } catch (Throwable th2) {
                f58669b.set(true);
                if (z6) {
                    net.easyconn.carman.j.p(new d());
                }
                throw th2;
            }
        }
    }

    public static final void w(BufferedOutputStream bufferedOutputStream, File file) throws IOException {
        L.d("ECupdate", "sendFile start");
        y(bufferedOutputStream, file.getName());
        bufferedOutputStream.write(n((int) file.length()));
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[4096];
        while (true) {
            int i7 = fileInputStream.read(bArr);
            if (i7 == -1) {
                fileInputStream.close();
                return;
            } else {
                bufferedOutputStream.write(bArr, 0, i7);
                bufferedOutputStream.flush();
            }
        }
    }

    public static final void x(BufferedOutputStream bufferedOutputStream, int i7) throws IOException {
        bufferedOutputStream.write(n(i7));
        bufferedOutputStream.flush();
    }

    public static final void y(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes();
        bufferedOutputStream.write(h(n(bytes.length), bytes));
        bufferedOutputStream.flush();
    }
}
