package net.easyconn.carman.utils;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.mapbox.search.result.SearchAddress;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class TwinSpaceCacheUtils {
    private static final String LIB_FOLDER = "lib";
    public static final long MAX_REMIND_SIZE = 32212254720L;
    public static final long MIN_STORAGE_SIZE = 524288000;
    public static final String SP_REMIND_KEY = "twin_space_remind_size";
    public static final long STORAGE_UNIT_G = 1073741824;
    public static final int STORAGE_UNIT_M = 1048576;
    private static final String TAG = "TwinSpaceCacheUtils";

    public static void deleteFolder(File file, boolean z6) {
        File[] fileArrListFiles;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                if (z6 || !TextUtils.equals(LIB_FOLDER, file2.getName())) {
                    deleteFolder(file2, true);
                } else {
                    L.d(TAG, "skip delete: " + file2);
                }
            } else if (!file2.delete()) {
                L.e(TAG, "delete failed: " + file2);
            }
        }
        if (!z6) {
            L.d(TAG, file + ", not delete");
            return;
        }
        L.d(TAG, file + ", delete: " + file.delete());
    }

    public static long getAvailableStorageSize() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }

    public static long getFolderSize(File file) {
        return getFolderSize(file, false);
    }

    private static boolean isSymbolicLink(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.getParentFile() != null) {
                file = new File(file.getParentFile().getCanonicalFile(), file.getName());
            }
            File canonicalFile = file.getCanonicalFile();
            File absoluteFile = file.getAbsoluteFile();
            if (canonicalFile.equals(absoluteFile)) {
                return false;
            }
            L.d(TAG, "isSymbolicLink: " + absoluteFile + SearchAddress.SEPARATOR + canonicalFile);
            return true;
        } catch (IOException e7) {
            L.e(TAG, e7);
            return false;
        }
    }

    public static long getFolderSize(File file, boolean z6) {
        long length;
        long j7 = 0;
        if (file != null && file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return 0L;
            }
            for (File file2 : fileArrListFiles) {
                if (isSymbolicLink(file2)) {
                    L.d(TAG, "skip calculate soft link " + (file2.isDirectory() ? "folder" : file2.isFile() ? "file" : "other type"));
                } else if (file2.isDirectory()) {
                    if (z6 && TextUtils.equals(LIB_FOLDER, file2.getName())) {
                        L.d(TAG, "skip calculate: " + file2);
                    } else {
                        length = getFolderSize(file2, false);
                        j7 += length;
                    }
                } else if (file2.isFile()) {
                    length = file2.length();
                    j7 += length;
                }
            }
        }
        return j7;
    }
}
