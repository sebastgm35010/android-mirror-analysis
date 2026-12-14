package com.huawei.hianalytics.mn.no.b;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes5.dex */
public final class pq {
    public static String mn(File file) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    mn mnVar = new mn(1024);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i7 = fileInputStream2.read(bArr);
                        if (i7 == -1) {
                            break;
                        }
                        mnVar.mn(bArr, i7);
                    }
                    if (mnVar.mn() == 0) {
                        mn((Closeable) fileInputStream2);
                        return "";
                    }
                    String str = new String(mnVar.no(), "UTF-8");
                    mn((Closeable) fileInputStream2);
                    return str;
                } catch (FileNotFoundException unused) {
                    fileInputStream = fileInputStream2;
                    com.huawei.hianalytics.mn.no.qr.mn.op("StreamUtil", "getInfoFromFile(): No files need to be read");
                    mn((Closeable) fileInputStream);
                    return "";
                } catch (IOException unused2) {
                    fileInputStream = fileInputStream2;
                    com.huawei.hianalytics.mn.no.qr.mn.op("StreamUtil", "getInfoFromFile(): stream.read or new string exception");
                    mn((Closeable) fileInputStream);
                    return "";
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    mn((Closeable) fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused3) {
        } catch (IOException unused4) {
        }
    }

    public static String mn(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i7 = inputStream.read(bArr);
                if (i7 == -1) {
                    return byteArrayOutputStream.toString("UTF-8");
                }
                byteArrayOutputStream.write(bArr, 0, i7);
            }
        } finally {
            mn((Closeable) byteArrayOutputStream);
        }
    }

    public static void mn(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                com.huawei.hianalytics.mn.no.qr.mn.op("StreamUtil", "closeQuietly(): Exception when closing the closeable!");
            }
        }
    }

    public static void mn(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(str.getBytes("UTF-8"));
                    fileOutputStream2.flush();
                    mn((Closeable) fileOutputStream2);
                } catch (FileNotFoundException unused) {
                    fileOutputStream = fileOutputStream2;
                    com.huawei.hianalytics.mn.no.qr.mn.op("StreamUtil", "saveInfoToFile(): No files need to be read");
                    mn((Closeable) fileOutputStream);
                } catch (IOException unused2) {
                    fileOutputStream = fileOutputStream2;
                    com.huawei.hianalytics.mn.no.qr.mn.op("StreamUtil", "saveInfoToFile(): io exc from write info to file!");
                    mn((Closeable) fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    mn((Closeable) fileOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused3) {
        } catch (IOException unused4) {
        }
    }

    private static void mn(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
                com.huawei.hianalytics.mn.no.qr.mn.op("StreamUtil", "closeStream(): Exception: close OutputStream error!");
            }
        }
    }

    public static void mn(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (Exception unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("StreamUtil", "closeQuietly(): Exception when connHttp.getInputStream()!,There may be no network, or no INTERNET permission");
        }
        httpURLConnection.disconnect();
        com.huawei.hianalytics.mn.no.qr.mn.mn("StreamUtil", " connHttp disconnect");
    }

    public static byte[] mn(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[1024];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        deflater.end();
        mn((OutputStream) byteArrayOutputStream);
        return byteArray;
    }
}
