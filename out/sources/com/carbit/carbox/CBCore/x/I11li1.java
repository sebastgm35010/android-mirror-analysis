package com.carbit.carbox.CBCore.x;

import android.os.Build;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class I11li1 {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m659O8oO888(File file, File file2) throws Exception {
        System.currentTimeMillis();
        if (!file2.exists()) {
            file2.mkdirs();
        }
        try {
            ZipFile zipFile = new ZipFile(file.getAbsolutePath());
            try {
                if (m661O8oO888(zipFile, Build.CPU_ABI, file2)) {
                    zipFile.close();
                    System.currentTimeMillis();
                    return;
                } else {
                    m661O8oO888(zipFile, "armeabi", file2);
                    zipFile.close();
                    System.currentTimeMillis();
                    return;
                }
            } catch (Throwable th) {
                try {
                    zipFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            System.currentTimeMillis();
            throw th3;
        }
        System.currentTimeMillis();
        throw th3;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m660O8oO888(byte[] bArr, InputStream inputStream, OutputStream outputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        while (true) {
            int i7 = bufferedInputStream.read(bArr);
            if (i7 <= 0) {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                outputStream.close();
                bufferedInputStream.close();
                inputStream.close();
                return;
            }
            bufferedOutputStream.write(bArr, 0, i7);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m661O8oO888(ZipFile zipFile, String str, File file) throws Exception {
        String str2 = "lib/" + str + "/";
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        boolean z6 = false;
        byte[] bArr = null;
        boolean z7 = false;
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name = zipEntryNextElement.getName();
            if (z6 || name.startsWith("lib/")) {
                if (name.endsWith(".so") && name.startsWith(str2)) {
                    if (bArr == null) {
                        bArr = new byte[8192];
                        z7 = true;
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(file, name.substring(name.lastIndexOf(47) + 1)));
                    zipEntryNextElement.getName();
                    m660O8oO888(bArr, zipFile.getInputStream(zipEntryNextElement), fileOutputStream);
                }
                z6 = true;
            }
        }
        if (z6) {
            return z7;
        }
        return true;
    }
}
