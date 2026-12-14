package org.wlf.filedownloader.util;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import net.easyconn.carman.utils.FileUtils;
import org.wlf.filedownloader.base.WLFLog;

/* JADX INFO: loaded from: classes8.dex */
public class WLF_FileUtil {
    static String TAG = "WLF_FileUtil";

    public static final boolean canWrite(@NonNull String str) {
        return !isSDCardPath(str) || "mounted".equals(Environment.getExternalStorageState());
    }

    public static boolean copyFile(@Nullable File file, @Nullable File file2, boolean z6) {
        if (file != null && file.exists() && file2 != null) {
            if (file2.exists() && !z6) {
                return false;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bArr = new byte[1024];
                int i7 = 0;
                while (true) {
                    int i8 = fileInputStream.read(bArr);
                    if (i8 == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i8);
                    i7 += i8;
                }
                fileInputStream.close();
                fileOutputStream.close();
                return i7 > 0;
            } catch (Exception e7) {
                WLFLog.e(TAG, e7);
            }
        }
        return false;
    }

    public static boolean createFileParentDir(@NonNull String str) {
        File file = new File(str);
        if (file.exists()) {
            return true;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return false;
        }
        if (parentFile.exists()) {
            return true;
        }
        return parentFile.mkdirs();
    }

    public static long getAvailableSpace(@NonNull String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            StatFs statFs = new StatFs(str);
            return ((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks());
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            return -1L;
        }
    }

    public static String getFileSuffix(@NonNull String str) {
        int iLastIndexOf;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(FileUtils.FILE_EXTENSION_SEPARATOR)) == -1) {
            return null;
        }
        return str.substring(iLastIndexOf + 1);
    }

    public static boolean isFileExist(@NonNull String str) {
        if (!isFilePath(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    public static boolean isFilePath(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(File.separator);
    }

    public static final boolean isSDCardPath(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath());
    }
}
