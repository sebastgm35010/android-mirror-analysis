package org.wlf.filedownloader.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.wlf.filedownloader.util.CollectionUtil;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseContentDbHelper extends SQLiteOpenHelper {

    @NonNull
    private Map<String, ContentDbDao> mContentDbDaoMap;

    public BaseContentDbHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i7) {
        super(context, str, cursorFactory, i7);
        this.mContentDbDaoMap = new HashMap();
        initContentDbDaoMap();
    }

    private void initContentDbDaoMap() {
        ArrayList arrayList = new ArrayList();
        onConfigContentDbDaos(arrayList);
        if (CollectionUtil.isEmpty(arrayList)) {
            return;
        }
        for (ContentDbDao contentDbDao : arrayList) {
            if (contentDbDao != null) {
                String tableName = contentDbDao.getTableName();
                if (!TextUtils.isEmpty(tableName) && !this.mContentDbDaoMap.containsKey(tableName)) {
                    this.mContentDbDaoMap.put(tableName, contentDbDao);
                }
            }
        }
    }

    public ContentDbDao getContentDbDao(String str) {
        if (this.mContentDbDaoMap.containsKey(str)) {
            return this.mContentDbDaoMap.get(str);
        }
        throw new RuntimeException("unregistered database table:" + str + " in " + getClass().getSimpleName());
    }

    protected abstract void onConfigContentDbDaos(List<ContentDbDao> list);

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Collection<ContentDbDao> collectionValues = this.mContentDbDaoMap.values();
        if (CollectionUtil.isEmpty(collectionValues)) {
            return;
        }
        for (ContentDbDao contentDbDao : collectionValues) {
            if (contentDbDao != null) {
                contentDbDao.onCreate(sQLiteDatabase);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        Collection<ContentDbDao> collectionValues = this.mContentDbDaoMap.values();
        if (CollectionUtil.isEmpty(collectionValues)) {
            return;
        }
        for (ContentDbDao contentDbDao : collectionValues) {
            if (contentDbDao != null) {
                contentDbDao.onUpgrade(sQLiteDatabase, i7, i8);
            }
        }
    }
}
