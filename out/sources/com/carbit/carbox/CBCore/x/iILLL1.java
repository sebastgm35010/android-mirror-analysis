package com.carbit.carbox.CBCore.x;

import android.os.Parcel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class iILLL1 {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m713O8oO888(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static void m718O8(File file) {
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m719Ooo(File file) throws IOException {
        if (file == null) {
            throw new NullPointerException("File must not be null");
        }
        if (file.getParent() != null) {
            file = new File(file.getParentFile().getCanonicalFile(), file.getName());
        }
        return !file.getCanonicalFile().equals(file.getAbsoluteFile());
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static byte[] m722o0o0(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return m721Ooo(fileInputStream);
        } finally {
            m713O8oO888((Closeable) fileInputStream);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m714O8oO888(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    FileChannel channel2 = fileOutputStream2.getChannel();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1024);
                    while (true) {
                        byteBufferAllocate.clear();
                        if (channel.read(byteBufferAllocate) == -1) {
                            m713O8oO888((Closeable) fileInputStream);
                            m713O8oO888(fileOutputStream2);
                            return;
                        } else {
                            byteBufferAllocate.limit(byteBufferAllocate.position());
                            byteBufferAllocate.position(0);
                            channel2.write(byteBufferAllocate);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    m713O8oO888((Closeable) fileInputStream);
                    m713O8oO888(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m720Ooo(File file, File file2) {
        return file.renameTo(file2);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m715O8oO888(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i7 = inputStream.read(bArr);
                    if (i7 == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i7);
                    }
                }
                fileOutputStream.flush();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            fileOutputStream = null;
        }
        m713O8oO888((Closeable) inputStream);
        m713O8oO888(fileOutputStream);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static byte[] m721Ooo(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[100];
        while (true) {
            int i7 = inputStream.read(bArr, 0, 100);
            if (i7 <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i7);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m711O8oO888(File file) {
        int i7 = 0;
        if (file.isDirectory()) {
            try {
                if (!m719Ooo(file)) {
                    String[] list = file.list();
                    int length = list.length;
                    int iM711O8oO888 = 0;
                    while (i7 < length) {
                        iM711O8oO888 += m711O8oO888(new File(file, list[i7]));
                        i7++;
                    }
                    i7 = iM711O8oO888;
                }
            } catch (Exception unused) {
            }
        }
        return file.delete() ? i7 + 1 : i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static byte[] m717O8oO888(InputStream inputStream) throws IOException {
        int i7;
        int i8 = Integer.MAX_VALUE;
        byte[] bArr = null;
        ArrayList<byte[]> arrayList = null;
        int i9 = 0;
        do {
            int iMin = Math.min(i8, 8192);
            byte[] bArrCopyOfRange = new byte[iMin];
            int i10 = 0;
            while (true) {
                i7 = inputStream.read(bArrCopyOfRange, i10, Math.min(iMin - i10, i8));
                if (i7 <= 0) {
                    break;
                }
                i10 += i7;
                i8 -= i7;
            }
            if (i10 > 0) {
                if (2147483639 - i9 < i10) {
                    throw new OutOfMemoryError("Required array size too large");
                }
                if (i10 < iMin) {
                    bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, 0, i10);
                }
                i9 += i10;
                if (bArr == null) {
                    bArr = bArrCopyOfRange;
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        arrayList.add(bArr);
                    }
                    arrayList.add(bArrCopyOfRange);
                }
            }
            if (i7 < 0) {
                break;
            }
        } while (i8 > 0);
        if (arrayList == null) {
            if (bArr == null) {
                return new byte[0];
            }
            return bArr.length == i9 ? bArr : Arrays.copyOf(bArr, i9);
        }
        byte[] bArr2 = new byte[i9];
        int i11 = 0;
        for (byte[] bArr3 : arrayList) {
            int iMin2 = Math.min(bArr3.length, i9);
            System.arraycopy(bArr3, 0, bArr2, i11, iMin2);
            i11 += iMin2;
            i9 -= iMin2;
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m712O8oO888(Parcel parcel, FileOutputStream fileOutputStream) throws IOException {
        fileOutputStream.write(parcel.marshall());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m716O8oO888(byte[] bArr, File file) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(new ByteArrayInputStream(bArr));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                FileChannel channel = fileOutputStream.getChannel();
                try {
                    channel.transferFrom(readableByteChannelNewChannel, 0L, bArr.length);
                    channel.close();
                    fileOutputStream.close();
                    if (readableByteChannelNewChannel != null) {
                        readableByteChannelNewChannel.close();
                    }
                } catch (Throwable th) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (readableByteChannelNewChannel != null) {
                try {
                    readableByteChannelNewChannel.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }
}
