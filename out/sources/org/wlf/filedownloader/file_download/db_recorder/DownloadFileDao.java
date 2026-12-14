package org.wlf.filedownloader.file_download.db_recorder;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.db.BaseContentDbDao;

/* JADX INFO: loaded from: classes8.dex */
public class DownloadFileDao extends BaseContentDbDao {
    private static final String TAG = "DownloadFileDao";

    public DownloadFileDao(SQLiteOpenHelper sQLiteOpenHelper) {
        super(sQLiteOpenHelper, DownloadFileInfo.Table.TABLE_NAME_OF_DOWNLOAD_FILE, "_id");
    }

    private void updateVersion1To2(@NonNull SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(DownloadFileInfo.Table.getUpdateTableVersion1To2Sql());
    }

    private void updateVersion1To3(@NonNull SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(DownloadFileInfo.Table.getUpdateTableVersion1To2Sql());
        sQLiteDatabase.execSQL(DownloadFileInfo.Table.getUpdateTableVersion2To3Sql());
    }

    private void updateVersion2To3(@NonNull SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(DownloadFileInfo.Table.getUpdateTableVersion2To3Sql());
    }

    @Override // org.wlf.filedownloader.db.DatabaseCallback
    public void onCreate(@NonNull SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(DownloadFileInfo.Table.getCreateTableSql());
    }

    @Override // org.wlf.filedownloader.db.DatabaseCallback
    public void onUpgrade(@NonNull SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        String str = TAG;
        WLFLog.i(str, str + ".onUpgrade，oldVersion：" + i7 + "，oldVersion：" + i8);
        if (i8 == 2) {
            if (i7 != 1) {
                return;
            }
            updateVersion1To2(sQLiteDatabase);
        } else if (i8 == 3) {
            if (i7 == 1) {
                updateVersion1To3(sQLiteDatabase);
            } else {
                if (i7 != 2) {
                    return;
                }
                updateVersion2To3(sQLiteDatabase);
            }
        }
    }
}
