package net.easyconn.server;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import com.mapbox.api.directions.v5.models.StepManeuver;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f58677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static AtomicBoolean f58678b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static OtaDownloadProgressDialog f58679c;

    class a implements OtaDownloadProgressDialog.c {
        a() {
        }

        @Override // net.easyconn.server.OtaDownloadProgressDialog.c
        public void a() {
            p.e();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.i()) {
                p.f58679c.onDownloadFinish();
            }
        }
    }

    static void e() {
        OtaDownloadProgressDialog otaDownloadProgressDialog = f58679c;
        if (otaDownloadProgressDialog != null) {
            otaDownloadProgressDialog.dismiss();
            f58679c = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x01f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0213  */
    /* JADX WARN: Code duplicated, block: B:87:0x0215  */
    public static boolean f(Context context, String str, String str2) throws Throwable {
        Throwable th;
        InputStream inputStream;
        boolean z6;
        long j7;
        int i7;
        long contentLength;
        boolean z7;
        long j8;
        Context context2 = context;
        Notification.Builder builder = new Notification.Builder(context2);
        NotificationManager notificationManager = (NotificationManager) context2.getSystemService(StepManeuver.NOTIFICATION);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                L.v("VersionController", "[update] downFile thread start,url = " + str);
                notificationManager.cancel(1);
                builder.setSmallIcon(net.easyconn.carman.theme.dark.R.drawable.icon);
                builder.setContentTitle(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_downloadtitle));
                PackageService.f58578f1 = 1;
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
                if (inputStream != null) {
                    try {
                        fileOutputStream = new FileOutputStream(new File(FileStorageManager.getOtaDir(), str2));
                        try {
                            try {
                                byte[] bArr = new byte[1028];
                                contentLength = httpURLConnection.getContentLength();
                                try {
                                    builder.setOngoing(true);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    j7 = 0;
                                    while (true) {
                                        try {
                                            int i8 = inputStream.read(bArr);
                                            if (i8 == -1) {
                                                try {
                                                    break;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    context2 = context;
                                                    z6 = false;
                                                    i7 = 1;
                                                    notificationManager.cancel(i7);
                                                    PackageService.f58578f1 = 3;
                                                    L.e("VersionController", e);
                                                    builder.setContentTitle(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtitle));
                                                    builder.setContentText(GeneralUtil.getFormatString(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtext)));
                                                    z7 = true;
                                                    notificationManager.notify(1, builder.build());
                                                    if (fileOutputStream != null) {
                                                        try {
                                                            fileOutputStream.flush();
                                                            fileOutputStream.close();
                                                        } catch (IOException e8) {
                                                            L.e("VersionController", e8);
                                                        }
                                                    }
                                                    if (inputStream != null) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (IOException e9) {
                                                            L.e("VersionController", e9);
                                                        }
                                                    }
                                                    j8 = j7;
                                                    return j8 == contentLength ? z7 : z6;
                                                }
                                            }
                                            j7 += (long) i8;
                                            try {
                                                fileOutputStream.write(bArr, 0, i8);
                                                if (System.currentTimeMillis() - jCurrentTimeMillis > 100) {
                                                    double d7 = contentLength;
                                                    builder.setProgress((int) (d7 + (0.05d * d7)), (int) j7, false);
                                                    builder.setContentText((j7 / 1024) + "KB/" + (contentLength / 1024) + "KB");
                                                    builder.build().flags = 32;
                                                    notificationManager.notify(1, builder.build());
                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                }
                                                context2 = context;
                                            } catch (Exception e10) {
                                                e = e10;
                                                context2 = context;
                                            }
                                            e = e10;
                                            context2 = context;
                                            z6 = false;
                                        } catch (Exception e11) {
                                            e = e11;
                                        }
                                        i7 = 1;
                                        notificationManager.cancel(i7);
                                        PackageService.f58578f1 = 3;
                                        L.e("VersionController", e);
                                        builder.setContentTitle(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtitle));
                                        builder.setContentText(GeneralUtil.getFormatString(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtext)));
                                        z7 = true;
                                        notificationManager.notify(1, builder.build());
                                        if (fileOutputStream != null) {
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        j8 = j7;
                                        if (j8 == contentLength) {
                                        }
                                    }
                                    if (l.g(str2, PackageService.f58576d1)) {
                                        builder.setProgress((int) contentLength, (int) j7, false);
                                        builder.setContentText((j7 / 1024) + "KB/" + (contentLength / 1024) + "KB");
                                        builder.build().flags = 32;
                                        notificationManager.notify(1, builder.build());
                                        if (j7 == contentLength) {
                                            notificationManager.cancel(1);
                                            PackageService.f58578f1 = 2;
                                            context2 = context;
                                            try {
                                                builder.setContentTitle(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_oktitle));
                                                builder.setOngoing(false);
                                                builder.setContentText(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_oktext));
                                                notificationManager.notify(1, builder.build());
                                            } catch (Exception e12) {
                                                e = e12;
                                                z6 = false;
                                                i7 = 1;
                                                notificationManager.cancel(i7);
                                                PackageService.f58578f1 = 3;
                                                L.e("VersionController", e);
                                                builder.setContentTitle(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtitle));
                                                builder.setContentText(GeneralUtil.getFormatString(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtext)));
                                                z7 = true;
                                                notificationManager.notify(1, builder.build());
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.flush();
                                                    fileOutputStream.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                j8 = j7;
                                            }
                                        }
                                        z6 = false;
                                    } else {
                                        context2 = context;
                                        notificationManager.cancel(1);
                                        PackageService.f58578f1 = 3;
                                        builder.setContentTitle(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_md5title));
                                        z6 = false;
                                        try {
                                            builder.setOngoing(false);
                                            builder.setContentText(GeneralUtil.getFormatString(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtext)));
                                            notificationManager.notify(1, builder.build());
                                        } catch (Exception e13) {
                                            e = e13;
                                            i7 = 1;
                                            notificationManager.cancel(i7);
                                            PackageService.f58578f1 = 3;
                                            L.e("VersionController", e);
                                            builder.setContentTitle(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtitle));
                                            builder.setContentText(GeneralUtil.getFormatString(context2.getString(net.easyconn.carman.common.R.string.easyconn_ecupdate_ngtext)));
                                            z7 = true;
                                            notificationManager.notify(1, builder.build());
                                            if (fileOutputStream != null) {
                                                fileOutputStream.flush();
                                                fileOutputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            j8 = j7;
                                        }
                                    }
                                    j8 = j7;
                                    fileOutputStream = fileOutputStream;
                                } catch (Exception e14) {
                                    e = e14;
                                    z6 = false;
                                    j7 = 0;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.flush();
                                        fileOutputStream.close();
                                    } catch (IOException e15) {
                                        L.e("VersionController", e15);
                                    }
                                }
                                if (inputStream == null) {
                                    throw th;
                                }
                                try {
                                    inputStream.close();
                                    throw th;
                                } catch (IOException e16) {
                                    L.e("VersionController", e16);
                                    throw th;
                                }
                            }
                        } catch (Exception e17) {
                            e = e17;
                            z6 = false;
                            fileOutputStream = fileOutputStream;
                            j7 = 0;
                            i7 = 1;
                            contentLength = 0;
                        }
                    } catch (Exception e18) {
                        e = e18;
                        z6 = false;
                    }
                } else {
                    z6 = false;
                    contentLength = 0;
                    j8 = 0;
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (IOException e19) {
                        L.e("VersionController", e19);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e20) {
                        L.e("VersionController", e20);
                    }
                }
                z7 = true;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e21) {
            e = e21;
            z6 = false;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
        if (j8 == contentLength) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static boolean g(Context context, String str, File file, String str2, boolean z6) throws Throwable {
        InputStream inputStream;
        long j7;
        long j8;
        new Notification.Builder(context);
        FileOutputStream fileOutputStream = null;
        long j9 = 0;
        try {
            try {
                L.v("VersionController", "[update] downFile thread start,url = " + str);
                if (str2.contains("CarbitLink")) {
                    PackageService.f58578f1 = 1;
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
                if (inputStream != null) {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, str2));
                        try {
                            try {
                                byte[] bArr = new byte[1028];
                                long contentLength = httpURLConnection.getContentLength();
                                try {
                                    L.d("VersionController", "=====================> downloadFile：" + str2);
                                    while (true) {
                                        int i7 = inputStream.read(bArr);
                                        if (i7 == -1) {
                                            break;
                                        }
                                        j9 += (long) i7;
                                        fileOutputStream2.write(bArr, 0, i7);
                                    }
                                    L.d("VersionController", "=====================> downloadFile over");
                                    if (j9 == contentLength && str2.contains("CarbitLink")) {
                                        PackageService.f58578f1 = 2;
                                    }
                                    fileOutputStream = fileOutputStream2;
                                    j8 = j9;
                                    j9 = contentLength;
                                } catch (Exception e7) {
                                    e = e7;
                                    fileOutputStream = fileOutputStream2;
                                    j7 = j9;
                                    j9 = contentLength;
                                    L.e("VersionController", e);
                                    f58677a++;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                        } catch (IOException e8) {
                                            L.e("VersionController", e8);
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException e9) {
                                            L.e("VersionController", e9);
                                        }
                                    }
                                    j8 = j7;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                fileOutputStream = fileOutputStream2;
                                j7 = 0;
                                L.e("VersionController", e);
                                f58677a++;
                                if (fileOutputStream != null) {
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                j8 = j7;
                                if (j8 == j9) {
                                    return true;
                                }
                                return false;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                } catch (IOException e11) {
                                    L.e("VersionController", e11);
                                }
                            }
                            if (inputStream == null) {
                                throw th;
                            }
                            try {
                                inputStream.close();
                                throw th;
                            } catch (IOException e12) {
                                L.e("VersionController", e12);
                                throw th;
                            }
                        }
                    } catch (Exception e13) {
                        e = e13;
                    }
                } else {
                    j8 = 0;
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (IOException e14) {
                        L.e("VersionController", e14);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e15) {
                        L.e("VersionController", e15);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e16) {
            e = e16;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
        if (j8 == j9) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x022a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0214 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0216 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v15, types: [long] */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v3, types: [long] */
    /* JADX WARN: Type inference failed for: r18v4, types: [long] */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r20v1, types: [long] */
    static boolean h(final Context context, String str, String str2, boolean z6) throws Throwable {
        Throwable th;
        InputStream inputStream;
        ?? r13;
        long j7;
        ?? r14;
        long j8;
        ?? fileOutputStream;
        Throwable th2;
        IOException iOException;
        ?? r15;
        Context applicationContext = context.getApplicationContext();
        if (z6) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.server.m
                @Override // java.lang.Runnable
                public final void run() {
                    p.j(context);
                }
            });
        }
        try {
            L.v("VersionController", "[update] downFile thread start,url = " + str);
            PackageService.f58578f1 = 1;
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            InputStream inputStream2 = httpURLConnection.getInputStream();
            if (inputStream2 != null) {
                try {
                    fileOutputStream = new FileOutputStream(new File(FileStorageManager.getOtaDir(), str2));
                    try {
                        try {
                            byte[] bArr = new byte[1028];
                            long contentLength = httpURLConnection.getContentLength();
                            try {
                                fileOutputStream = System.currentTimeMillis();
                                j8 = 0;
                                while (true) {
                                    try {
                                        int i7 = inputStream2.read(bArr);
                                        if (i7 == -1) {
                                            break;
                                        }
                                        inputStream2 = inputStream2;
                                        j8 += (long) i7;
                                        try {
                                            f58678b.set(true);
                                            fileOutputStream.write(bArr, 0, i7);
                                            if (System.currentTimeMillis() - fileOutputStream >= 1000) {
                                                byte[] bArr2 = bArr;
                                                final int i8 = (int) ((100 * j8) / contentLength);
                                                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.server.n
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        p.k(i8);
                                                    }
                                                });
                                                fileOutputStream = System.currentTimeMillis();
                                                bArr = bArr2;
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            inputStream = inputStream2;
                                            j7 = contentLength;
                                            fileOutputStream = fileOutputStream;
                                            try {
                                                net.easyconn.carman.j.p(new b());
                                                PackageService.f58578f1 = 3;
                                                L.e("VersionController", e);
                                                if (fileOutputStream != 0) {
                                                    try {
                                                        fileOutputStream.flush();
                                                        fileOutputStream.close();
                                                    } catch (IOException e8) {
                                                        L.e("VersionController", e8);
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (IOException e9) {
                                                        iOException = e9;
                                                        L.e("VersionController", iOException);
                                                    }
                                                }
                                                f58678b.set(false);
                                                if (j8 == j7) {
                                                    return true;
                                                }
                                                return false;
                                            } catch (Throwable th3) {
                                                th2 = th3;
                                                th = th2;
                                                r13 = fileOutputStream;
                                                if (r13 != 0) {
                                                    try {
                                                        r13.flush();
                                                        r13.close();
                                                    } catch (IOException e10) {
                                                        L.e("VersionController", e10);
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (IOException e11) {
                                                        L.e("VersionController", e11);
                                                    }
                                                }
                                                f58678b.set(false);
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                            inputStream = inputStream2;
                                            th = th2;
                                            r13 = fileOutputStream;
                                            if (r13 != 0) {
                                                r13.flush();
                                                r13.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            f58678b.set(false);
                                            throw th;
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        inputStream2 = inputStream2;
                                    }
                                }
                                inputStream2 = inputStream2;
                                try {
                                    try {
                                        if (l.g(str2, PackageService.f58576d1)) {
                                            if (j8 == contentLength) {
                                                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.server.o
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        p.l();
                                                    }
                                                });
                                                File file = new File(applicationContext.getDir("my-bins", 0).getAbsolutePath() + "/net_easyconn_update_5.0.json");
                                                JSONObject jSONObject = new JSONObject();
                                                JSONObject jSONObject2 = new JSONObject(t5.c.g(file.getAbsolutePath()));
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(applicationContext.getDir("my-bins", 0).getAbsolutePath());
                                                sb.append("/net_easyconn_ecupdate.json");
                                                JSONObject jSONObject3 = new JSONObject(t5.c.g(sb.toString()));
                                                jSONObject.put("new_version_name", jSONObject3.getString("new_version_name"));
                                                jSONObject.put("version_name", jSONObject2.getString("version_name"));
                                                jSONObject.put("version_code", jSONObject2.getInt("version_code"));
                                                jSONObject.put("package_name", jSONObject2.getString("package_name"));
                                                jSONObject.put("channel", jSONObject2.getInt("channel"));
                                                t5.c.h(file, jSONObject.toString(), false);
                                                PackageService.f58578f1 = 2;
                                                applicationContext.sendBroadcast(new Intent("easyconn_version_has_update").putExtra("version_name", jSONObject3.getString("new_version_name")));
                                            } else {
                                                fileOutputStream = fileOutputStream;
                                            }
                                            j7 = contentLength;
                                            r15 = fileOutputStream;
                                        } else {
                                            PackageService.f58578f1 = 3;
                                        }
                                        j7 = contentLength;
                                        r15 = fileOutputStream;
                                    } catch (Exception e13) {
                                        e = e13;
                                        inputStream = inputStream2;
                                        j7 = contentLength;
                                        fileOutputStream = fileOutputStream;
                                        net.easyconn.carman.j.p(new b());
                                        PackageService.f58578f1 = 3;
                                        L.e("VersionController", e);
                                        if (fileOutputStream != 0) {
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                    } catch (Throwable th5) {
                                        inputStream = inputStream2;
                                        th = th5;
                                        r13 = fileOutputStream;
                                        if (r13 != 0) {
                                            r13.flush();
                                            r13.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        f58678b.set(false);
                                        throw th;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    inputStream = inputStream2;
                                    j7 = contentLength;
                                    fileOutputStream = fileOutputStream;
                                    net.easyconn.carman.j.p(new b());
                                    PackageService.f58578f1 = 3;
                                    L.e("VersionController", e);
                                    if (fileOutputStream != 0) {
                                        fileOutputStream.flush();
                                        fileOutputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    f58678b.set(false);
                                    if (j8 == j7) {
                                        return true;
                                    }
                                    return false;
                                } catch (Throwable th6) {
                                    th2 = th6;
                                    inputStream = inputStream2;
                                    th = th2;
                                    r13 = fileOutputStream;
                                    if (r13 != 0) {
                                        r13.flush();
                                        r13.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    f58678b.set(false);
                                    throw th;
                                }
                            } catch (Exception e15) {
                                e = e15;
                                inputStream = inputStream2;
                                j7 = contentLength;
                                r14 = fileOutputStream;
                                j8 = 0;
                                fileOutputStream = r14;
                                net.easyconn.carman.j.p(new b());
                                PackageService.f58578f1 = 3;
                                L.e("VersionController", e);
                                if (fileOutputStream != 0) {
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                f58678b.set(false);
                                if (j8 == j7) {
                                    return true;
                                }
                                return false;
                            }
                        } catch (Throwable th7) {
                            th2 = th7;
                            inputStream2 = inputStream2;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        inputStream = inputStream2;
                        j7 = 0;
                        r14 = fileOutputStream;
                    }
                } catch (Exception e17) {
                    e = e17;
                    inputStream = inputStream2;
                    j7 = 0;
                    r14 = 0;
                    j8 = 0;
                    fileOutputStream = r14;
                    net.easyconn.carman.j.p(new b());
                    PackageService.f58578f1 = 3;
                    L.e("VersionController", e);
                    if (fileOutputStream != 0) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    f58678b.set(false);
                    if (j8 == j7) {
                        return true;
                    }
                    return false;
                } catch (Throwable th8) {
                    inputStream = inputStream2;
                    th = th8;
                    r13 = 0;
                    if (r13 != 0) {
                        r13.flush();
                        r13.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    f58678b.set(false);
                    throw th;
                }
            } else {
                inputStream2 = inputStream2;
                j7 = 0;
                r15 = 0;
                j8 = 0;
            }
            if (r15 != 0) {
                try {
                    r15.flush();
                    r15.close();
                } catch (IOException e18) {
                    L.e("VersionController", e18);
                }
            }
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (IOException e19) {
                    iOException = e19;
                    L.e("VersionController", iOException);
                }
            }
        } catch (Exception e20) {
            e = e20;
            inputStream = null;
        } catch (Throwable th9) {
            th = th9;
            inputStream = null;
        }
        f58678b.set(false);
        if (j8 == j7) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean i() {
        OtaDownloadProgressDialog otaDownloadProgressDialog = f58679c;
        return otaDownloadProgressDialog != null && otaDownloadProgressDialog.isShowing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(Context context) {
        if (i()) {
            return;
        }
        OtaDownloadProgressDialog otaDownloadProgressDialog = (OtaDownloadProgressDialog) net.easyconn.carman.common.base.mirror.d.c(context, OtaDownloadProgressDialog.class);
        f58679c = otaDownloadProgressDialog;
        if (otaDownloadProgressDialog != null) {
            otaDownloadProgressDialog.setActionListener(new a());
            f58679c.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(int i7) {
        if (i()) {
            f58679c.setProgress(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l() {
        if (i()) {
            f58679c.onDownloadSuccess();
        }
    }
}
