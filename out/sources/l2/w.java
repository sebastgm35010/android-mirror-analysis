package l2;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public abstract class w {
    public static String a(Context context, String str) {
        File filesDir;
        File externalFilesDir;
        String path = null;
        if ("mounted".equals(Environment.getExternalStorageState()) && (externalFilesDir = context.getExternalFilesDir(null)) != null) {
            path = externalFilesDir.getPath();
        }
        if (path == null && (filesDir = context.getFilesDir()) != null && filesDir.exists()) {
            path = filesDir.getPath();
        }
        return path + File.separator + str;
    }
}
