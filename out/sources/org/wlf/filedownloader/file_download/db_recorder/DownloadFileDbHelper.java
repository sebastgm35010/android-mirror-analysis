package org.wlf.filedownloader.file_download.db_recorder;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;
import org.wlf.filedownloader.db.BaseContentDbHelper;
import org.wlf.filedownloader.db.ContentDbDao;

/* JADX INFO: loaded from: classes8.dex */
public class DownloadFileDbHelper extends BaseContentDbHelper {
    private static final String DB_NAME = "download_file.db";
    private static final int DB_VERSION = 3;

    public DownloadFileDbHelper(Context context) {
        super(context, DB_NAME, null, 3);
    }

    @Override // org.wlf.filedownloader.db.BaseContentDbHelper
    protected void onConfigContentDbDaos(@NonNull List<ContentDbDao> list) {
        list.add(new DownloadFileDao(this));
    }
}
