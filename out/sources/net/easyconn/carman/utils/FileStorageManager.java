package net.easyconn.carman.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class FileStorageManager {
    private static final String TAG = "StorageManager";
    private static final String TYPE_ADS = "ads";
    private static final String TYPE_ALL_LICENSE = "all_license";
    private static final String TYPE_AMAP_DOWNLOAD = "amap_download";
    private static final String TYPE_ASR = "asr";
    private static final String TYPE_BAIDU_MAP_RESOURCE = "baidu_resource";
    private static final String TYPE_DOWNLOAD = "download";
    private static final String TYPE_FOOT_MARK = "foot_mark";
    private static final String TYPE_GLIDE = "glide";
    private static final String TYPE_H264 = "h264";
    private static final String TYPE_LOG = "log";
    private static final String TYPE_MAP_LICENSE = "map_license";
    private static final String TYPE_MVW = "mvw";
    private static final String TYPE_OTA = "ota";
    private static final String TYPE_RECORD = "record";
    private static final String TYPE_ROUTE_PATH = "route_path";
    private static final String TYPE_RV = "rv";
    private static final String TYPE_TEMP = "temp";
    private static final String TYPE_TTS = "tts";
    private static final String TYPE_TXZ_PROJECT = "project";
    private static final String TYPE_VOICE35 = "voice35";
    private static final String TYPE_ZIP = "zip";
    private static Context mAppContext;
    private static final Map<String, File> mDirCache = new HashMap();

    public interface ZipRunnable<T> {
        void run(T t6);
    }

    @NonNull
    public static File getAMapDownloadDir() {
        return getDir(TYPE_AMAP_DOWNLOAD);
    }

    @NonNull
    public static File getAdsDir() {
        return getDir(TYPE_ADS);
    }

    @NonNull
    public static File getAsrDir() {
        return getChildDir(getLogDir(), TYPE_ASR);
    }

    public static File getBaiduResourceDir() {
        return getDir(TYPE_BAIDU_MAP_RESOURCE);
    }

    @NonNull
    private static File getChildDir(@NonNull File file, @NonNull String str) {
        Map<String, File> map = mDirCache;
        File file2 = map.get(str);
        if (file2 != null && file2.exists()) {
            return file2;
        }
        File file3 = new File(file, str);
        if (!file3.exists() && file3.mkdir()) {
            Log.v(TAG, "getChildDir() mkdir " + file3.getAbsolutePath());
        }
        map.put(str, file3);
        Log.d(TAG, String.format("getChildDir() dir:%s cached", file3.getAbsolutePath()));
        return file3;
    }

    @NonNull
    private static Context getContext() {
        if (mAppContext == null) {
            mAppContext = net.easyconn.carman.common.base.x.a();
        }
        return mAppContext;
    }

    @NonNull
    private static File getDir(@NonNull String str) {
        Map<String, File> map = mDirCache;
        File file = map.get(str);
        if (file != null && file.exists()) {
            return file;
        }
        Context context = getContext();
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir == null) {
            Log.e(TAG, String.format("getExternalFilesDir(%s) null externalStorageState:%s, context:%s", str, Environment.getExternalStorageState(), context));
            externalFilesDir = new File(context.getFilesDir(), str);
        }
        if (!externalFilesDir.exists() && externalFilesDir.mkdir()) {
            Log.v(TAG, "getDir() mkdir " + externalFilesDir.getAbsolutePath());
        }
        map.put(str, externalFilesDir);
        Log.v(TAG, String.format("getDir() dir:%s cached", externalFilesDir.getAbsolutePath()));
        return externalFilesDir;
    }

    @NonNull
    public static File getDownloadDir() {
        return getDir(TYPE_DOWNLOAD);
    }

    @NonNull
    public static File getFootMarkDir() {
        return getDir(TYPE_FOOT_MARK);
    }

    @NonNull
    public static File getGlideDir() {
        return getDir(TYPE_GLIDE);
    }

    @NonNull
    public static File getH264Dir() {
        return getChildDir(getLogDir(), TYPE_H264);
    }

    public static File getLicenseDir() {
        return getDir(TYPE_ALL_LICENSE);
    }

    @NonNull
    public static File getLogDir() {
        return getDir(TYPE_LOG);
    }

    public static File getMapLicenseDir() {
        return getDir(TYPE_MAP_LICENSE);
    }

    @NonNull
    public static File getMvwDir() {
        return getChildDir(getLogDir(), TYPE_MVW);
    }

    @NonNull
    public static File getOtaDir() {
        return getDir(TYPE_OTA);
    }

    @NonNull
    public static File getRecordDir() {
        return getChildDir(getLogDir(), TYPE_RECORD);
    }

    @NonNull
    public static File getRoutePathDir() {
        return getDir(TYPE_ROUTE_PATH);
    }

    @NonNull
    public static File getRvDir() {
        return getDir(TYPE_RV);
    }

    public static File getSdcardDir() {
        return Environment.getExternalStorageDirectory();
    }

    @NonNull
    public static File getTempDir() {
        return getDir(TYPE_TEMP);
    }

    @NonNull
    public static File getTtsDir() {
        return getChildDir(getLogDir(), TYPE_TTS);
    }

    public static File getTxzProject() {
        return getDir(TYPE_TXZ_PROJECT);
    }

    @NonNull
    public static File getVoice35Dir() {
        return getDir(TYPE_VOICE35);
    }

    @NonNull
    public static File getZipDir() {
        return getChildDir(getLogDir(), "zip");
    }

    public static void write2File(File file) {
    }

    public static void writeBitmap2File(File file, Bitmap bitmap) {
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(file));
        } catch (FileNotFoundException e7) {
            e7.printStackTrace();
        }
    }

    public static void zipDir(File file, String str, ZipRunnable<File> zipRunnable) {
        File file2 = new File(getZipDir(), str);
        try {
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file2));
                zipFile(zipOutputStream, file);
                zipOutputStream.finish();
                zipOutputStream.close();
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        } finally {
            zipRunnable.run(file2);
        }
    }

    private static void zipFile(ZipOutputStream zipOutputStream, File file) {
        try {
            if (!file.isFile()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    zipFile(zipOutputStream, file2);
                }
                return;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
            byte[] bArr = new byte[4096];
            while (true) {
                int i7 = fileInputStream.read(bArr);
                if (i7 == -1) {
                    zipOutputStream.closeEntry();
                    return;
                }
                zipOutputStream.write(bArr, 0, i7);
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public static void write2File(File file, String str) {
    }

    public static void write2File(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(bArr);
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    } catch (Exception e7) {
                        e = e7;
                        fileOutputStream = fileOutputStream2;
                        Log.e(TAG, e.toString());
                        if (fileOutputStream == null) {
                        } else {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e9) {
                    e = e9;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }
}
