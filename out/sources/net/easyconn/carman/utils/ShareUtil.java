package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class ShareUtil {
    private static final String TAG = "ShareUtil";

    private static void shareFile(Context context, File file, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(context.getApplicationContext(), context.getPackageName() + ".fileprovider", file));
        intent.addFlags(1);
        intent.setType(str);
        context.startActivity(intent);
    }

    public static void shareFiles(Activity activity, File[] fileArr) {
        if (fileArr == null || fileArr.length <= 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.addCategory("android.intent.category.DEFAULT");
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (File file : fileArr) {
            arrayList.add(FileProvider.getUriForFile(activity.getApplicationContext(), activity.getPackageName() + ".fileprovider", file));
        }
        intent.setType("*/*");
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent.addFlags(1);
        activity.startActivity(intent);
    }

    public static void shareImageFile(Context context, File file) {
        shareFile(context, file, "image/*");
    }

    public static void shareTextFile(Context context, File file) {
        shareFile(context, file, fi.iki.elonen.a.MIME_PLAINTEXT);
    }
}
