package net.easyconn.carman.common.ftp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final DecimalFormat f55015a = new DecimalFormat("0.0");

    public static String f(long j7) {
        if (j7 > TwinSpaceCacheUtils.STORAGE_UNIT_G) {
            return f55015a.format(((j7 / 1024.0f) / 1024.0f) / 1024.0f) + "G";
        }
        if (j7 <= 10485.76d) {
            return "0.1M";
        }
        return f55015a.format((j7 / 1024.0f) / 1024.0f) + "M";
    }

    private static String g(File file) {
        if (!file.exists()) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                byte[] bArr = new byte[8388608];
                while (true) {
                    int i7 = randomAccessFile.read(bArr);
                    if (i7 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i7);
                    L.e("OtaUtil", e);
                    return "";
                }
                StringBuilder sb = new StringBuilder(new BigInteger(1, messageDigest.digest()).toString(16));
                while (sb.length() < 32) {
                    sb.insert(0, "0");
                }
                String string = sb.toString();
                randomAccessFile.close();
                return string;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e7) {
            L.e("OtaUtil", e7);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(a0 a0Var, String str, String str2) {
        a0Var.a(str.equalsIgnoreCase(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(File file, final a0 a0Var, final String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final String strG = g(file);
        if (strG.length() <= 0) {
            L.w("OtaUtil", "checkFileMd5() fileMD5 null");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.ftp.w
                @Override // java.lang.Runnable
                public final void run() {
                    a0Var.a(false);
                }
            });
            return;
        }
        L.d("OtaUtil", "verifyFileMd5() cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.ftp.x
            @Override // java.lang.Runnable
            public final void run() {
                y.k(a0Var, strG, str);
            }
        });
    }

    public static String m(File file) {
        if (file != null && file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    return line;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e7) {
                L.e("OtaUtil", e7);
            }
        }
        return "";
    }

    public static void n(final File file, final String str, final a0 a0Var) {
        if (str == null || str.length() <= 0) {
            L.w("OtaUtil", "checkFileMd5() md5 null");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.ftp.t
                @Override // java.lang.Runnable
                public final void run() {
                    a0Var.a(false);
                }
            });
        } else if (file != null && file.exists()) {
            net.easyconn.carman.j.r(new Runnable() { // from class: net.easyconn.carman.common.ftp.v
                @Override // java.lang.Runnable
                public final void run() {
                    y.l(file, a0Var, str);
                }
            });
        } else {
            L.w("OtaUtil", "checkFileMd5() file not exists");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.ftp.u
                @Override // java.lang.Runnable
                public final void run() {
                    a0Var.a(false);
                }
            });
        }
    }

    static boolean o(File file, String str) {
        if (str == null || str.length() <= 0) {
            L.w("OtaUtil", "checkFileMd5() md5 null");
            return false;
        }
        if (file == null || !file.exists()) {
            L.w("OtaUtil", "checkFileMd5() file not exists");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String fileMD5 = MD5Utils.getFileMD5(file);
        if (fileMD5.length() <= 0) {
            L.w("OtaUtil", "checkFileMd5() fileMD5 null");
            return false;
        }
        L.d("OtaUtil", "verifyFileMd5() cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return fileMD5.equalsIgnoreCase(str);
    }

    public static void p(File file, String str) {
        if (file == null) {
            L.d("OtaUtil", "writeMD5 return because file null");
            return;
        }
        if (str == null || str.length() <= 0) {
            L.d("OtaUtil", "writeMD5 return because md5 null");
            return;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));
            try {
                bufferedWriter.append((CharSequence) str);
                L.d("OtaUtil", "writeMd5() md5 " + str + " to file " + file.getAbsolutePath());
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e7) {
            L.e("OtaUtil", e7);
        }
    }
}
