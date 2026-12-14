package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public class BksUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44902a = "BksUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44903b = "com.huawei.hwid";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44904c = "com.huawei.hwid";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f44905d = "com.huawei.hms";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f44906e = "com.huawei.hwid.tv";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f44908g = "files/hmsrootcas.bks";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f44909h = "4.0.2.300";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f44910i = "aegis";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f44911j = "hmsrootcas.bks";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f44912k = 604800000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f44913l = "last_update_time";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f44915n = "3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f44918q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f44919r = "bks_hash";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f44907f = Uri.parse("content://com.huawei.hwid");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f44914m = "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f44916o = "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String[] f44917p = {f44914m, f44916o};

    private BksUtil() {
    }

    private static boolean a(int i7) {
        return i7 >= 40002300;
    }

    private static String b(Context context) {
        return a(context) + File.separator + "hmsrootcas.bks";
    }

    private static boolean c(Context context) {
        return new File(a(context) + File.separator + "hmsrootcas.bks").exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    public static synchronized InputStream getBksFromTss(Context context) {
        InputStream inputStreamOpenInputStream;
        ByteArrayInputStream byteArrayInputStream;
        try {
            g.c(f44902a, "get bks from tss begin");
            if (context != null) {
                c.a(context);
            }
            Context contextA = c.a();
            ByteArrayInputStream byteArrayInputStream2 = null;
            if (contextA == null) {
                g.b(f44902a, "context is null");
                return null;
            }
            if (!b(h.a("com.huawei.hwid")) && !b(h.a(f44905d))) {
                g.b(f44902a, "hms version code is too low : " + h.a("com.huawei.hwid"));
                return null;
            }
            boolean zC = c(contextA, "com.huawei.hwid");
            ?? byteArrayOutputStream = zC;
            if (!zC) {
                boolean zB = b(contextA, f44905d);
                byteArrayOutputStream = zB;
                if (!zB) {
                    g.b(f44902a, "hms sign error");
                    return null;
                }
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    inputStreamOpenInputStream = contextA.getContentResolver().openInputStream(Uri.withAppendedPath(f44907f, f44908g));
                    try {
                        byte[] bArr = new byte[1024];
                        try {
                            while (true) {
                                int i7 = inputStreamOpenInputStream.read(bArr);
                                if (i7 <= -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i7);
                                g.b(f44902a, "Get bks from HMS_VERSION_CODE exception : No content provider");
                                f.a(inputStreamOpenInputStream);
                                f.a((OutputStream) byteArrayOutputStream);
                                f.a((InputStream) byteArrayInputStream2);
                                return getFilesBksIS(contextA);
                            }
                            String strA = i.a(f44919r, "", contextA);
                            String strB = b(byteArrayOutputStream.toByteArray());
                            if (c(contextA) && strA.equals(strB)) {
                                g.c(f44902a, "bks not update");
                            } else {
                                g.c(f44902a, "update bks and sp");
                                a(byteArrayInputStream, contextA);
                                i.b(f44919r, strB, contextA);
                            }
                            f.a(inputStreamOpenInputStream);
                            f.a((OutputStream) byteArrayOutputStream);
                            f.a((InputStream) byteArrayInputStream);
                        } catch (Exception unused) {
                            byteArrayInputStream2 = byteArrayInputStream;
                            g.b(f44902a, "Get bks from HMS_VERSION_CODE exception : No content provider");
                            f.a(inputStreamOpenInputStream);
                            f.a((OutputStream) byteArrayOutputStream);
                            f.a((InputStream) byteArrayInputStream2);
                        } catch (Throwable th) {
                            th = th;
                            byteArrayInputStream2 = byteArrayInputStream;
                            f.a(inputStreamOpenInputStream);
                            f.a((OutputStream) byteArrayOutputStream);
                            f.a((InputStream) byteArrayInputStream2);
                            throw th;
                        }
                        byteArrayOutputStream.flush();
                        byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    inputStreamOpenInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamOpenInputStream = null;
                }
                return getFilesBksIS(contextA);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public static InputStream getFilesBksIS(Context context) {
        if (!c(context)) {
            return null;
        }
        g.c(f44902a, "getFilesBksIS ");
        try {
            return new FileInputStream(b(context));
        } catch (FileNotFoundException unused) {
            g.b(f44902a, "FileNotFoundExceptio: ");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    private static void a(InputStream inputStream, Context context) throws Throwable {
        if (inputStream == null || context == null) {
            return;
        }
        String strA = a(context);
        if (!new File(strA).exists()) {
            a(strA);
        }
        File file = new File(strA, "hmsrootcas.bks");
        if (file.exists()) {
            file.delete();
        }
        ?? r7 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                g.c(f44902a, "write output stream ");
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                r7 = 2048;
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i7 = inputStream.read(bArr, 0, 2048);
                        if (i7 == -1) {
                            break;
                        } else {
                            fileOutputStream2.write(bArr, 0, i7);
                        }
                    }
                    f.a((OutputStream) fileOutputStream2);
                } catch (IOException unused) {
                    fileOutputStream = fileOutputStream2;
                    g.b(f44902a, " IOException");
                    f.a((OutputStream) fileOutputStream);
                    r7 = fileOutputStream;
                } catch (Throwable th) {
                    th = th;
                    r7 = fileOutputStream2;
                    f.a((OutputStream) r7);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused2) {
        }
    }

    private static boolean b(String str) {
        int i7;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        g.c(f44902a, "hms version code is : " + str);
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = f44909h.split("\\.");
        int length = strArrSplit.length;
        int length2 = strArrSplit2.length;
        int iMax = Math.max(length, length2);
        int i8 = 0;
        while (i8 < iMax) {
            if (i8 < length) {
                try {
                    i7 = Integer.parseInt(strArrSplit[i8]);
                } catch (Exception e7) {
                    g.b(f44902a, " exception : " + e7.getMessage());
                    return i8 >= length2;
                }
            } else {
                i7 = 0;
            }
            int i9 = i8 < length2 ? Integer.parseInt(strArrSplit2[i8]) : 0;
            if (i7 < i9) {
                return false;
            }
            if (i7 > i9) {
                return true;
            }
            i8++;
        }
        return true;
    }

    private static boolean c(Context context, String str) {
        byte[] bArrA = a(context, str);
        for (String str2 : f44917p) {
            if (str2.equalsIgnoreCase(c(bArrA))) {
                return true;
            }
        }
        return false;
    }

    private static String c(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return a(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException e7) {
            Log.e(f44902a, "NoSuchAlgorithmException" + e7.getMessage());
            return "";
        }
    }

    private static boolean b(Context context, String str) {
        return f44916o.equalsIgnoreCase(c(a(context, str)));
    }

    private static String b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            g.b(f44902a, "inputstraem exception");
            return "";
        }
    }

    private static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        File file = new File(str);
        if (file.exists()) {
            g.e(f44902a, "The directory  has already exists");
            return 1;
        }
        if (file.mkdirs()) {
            g.a(f44902a, "create directory  success");
            return 0;
        }
        g.b(f44902a, "create directory  failed");
        return -1;
    }

    private static String a(Context context) {
        return context.createDeviceProtectedStorageContext().getFilesDir() + File.separator + f44910i;
    }

    private static byte[] a(Context context, String str) {
        PackageInfo packageInfo;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                    return packageInfo.signatures[0].toByteArray();
                }
            } catch (PackageManager.NameNotFoundException e7) {
                Log.e(f44902a, "PackageManager.NameNotFoundException : " + e7.getMessage());
            } catch (Exception e8) {
                Log.e(f44902a, "get pm exception : " + e8.getMessage());
            }
            return new byte[0];
        }
        Log.e(f44902a, "packageName is null or context is null");
        return new byte[0];
    }

    private static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b7 : bArr) {
            String hexString = Integer.toHexString(b7 & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}
