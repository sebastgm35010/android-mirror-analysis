package l2;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static File a() {
        File file = new File(FileStorageManager.getTempDir(), "presentation_temp_file.jpg");
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public static void b(Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(new File(FileStorageManager.getTempDir(), "presentation_temp_file.jpg"));
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                        fileOutputStream2.close();
                    } catch (Exception e7) {
                        e = e7;
                        fileOutputStream = fileOutputStream2;
                        L.e("BitmapCompressUtils", e);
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
                                L.e("BitmapCompressUtils", e8);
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
            L.e("BitmapCompressUtils", e10);
        }
    }
}
