package com.carbit.skin.utils;

import android.content.Context;
import android.os.Environment;
import com.blankj.utilcode.util.Utils;
import com.carbit.skin.SkinConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class SkinFileUtils {
    public static String copySkinAssetsToDir(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str);
        String string = sb.toString();
        try {
            InputStream inputStreamOpen = Utils.getApp().getAssets().open(SkinConfig.SKIN_DIR_NAME + str3 + str);
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            byte[] bArr = new byte[1024];
            while (true) {
                int i7 = inputStreamOpen.read(bArr);
                if (i7 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i7);
            }
            fileOutputStream.close();
            inputStreamOpen.close();
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return string;
    }

    public static String getCacheDir(Context context) {
        File externalCacheDir;
        return (Environment.getExternalStorageState().equals("mounted") && (externalCacheDir = context.getExternalCacheDir()) != null && (externalCacheDir.exists() || externalCacheDir.mkdirs())) ? externalCacheDir.getAbsolutePath() : context.getCacheDir().getAbsolutePath();
    }

    public static String getSkinDir() {
        File file = new File(getCacheDir(Utils.getApp()), SkinConfig.SKIN_DIR_NAME);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
