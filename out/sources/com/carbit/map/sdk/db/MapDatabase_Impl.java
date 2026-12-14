package com.carbit.map.sdk.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.carbit.map.sdk.db.dao.GroupHistoryDao;
import com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl;
import com.carbit.map.sdk.db.dao.SearchFavoriteDao;
import com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl;
import com.carbit.map.sdk.db.dao.SearchHistoryDao;
import com.carbit.map.sdk.db.dao.SearchHistoryDao_Impl;
import com.carbit.map.sdk.db.dao.TrackDao;
import com.carbit.map.sdk.db.dao.TrackDao_Impl;
import com.carbit.map.sdk.db.dao.WayPointDao;
import com.carbit.map.sdk.db.dao.WayPointDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.easyconn.carman.common.httpapi.HttpConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class MapDatabase_Impl extends MapDatabase {
    private volatile GroupHistoryDao _groupHistoryDao;
    private volatile SearchFavoriteDao _searchFavoriteDao;
    private volatile SearchHistoryDao _searchHistoryDao;
    private volatile TrackDao _trackDao;
    private volatile WayPointDao _wayPointDao;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `group_history`");
            writableDatabase.execSQL("DELETE FROM `search_history`");
            writableDatabase.execSQL("DELETE FROM `search_favorite`");
            writableDatabase.execSQL("DELETE FROM `track`");
            writableDatabase.execSQL("DELETE FROM `way_point`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // com.carbit.map.sdk.db.MapDatabase
    public GroupHistoryDao createGroupHistoryDao() {
        GroupHistoryDao groupHistoryDao;
        if (this._groupHistoryDao != null) {
            return this._groupHistoryDao;
        }
        synchronized (this) {
            try {
                if (this._groupHistoryDao == null) {
                    this._groupHistoryDao = new GroupHistoryDao_Impl(this);
                }
                groupHistoryDao = this._groupHistoryDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return groupHistoryDao;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "group_history", "search_history", "search_favorite", "track", "way_point");
    }

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(6) { // from class: com.carbit.map.sdk.db.MapDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `group_history` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `joinType` TEXT NOT NULL, `password` TEXT NOT NULL, `time` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `search_history` (`id` TEXT NOT NULL, `time` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `search_favorite` (`id` TEXT NOT NULL, `time` INTEGER NOT NULL, `data` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `track` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `owner` TEXT NOT NULL, `nickname` TEXT, `avatar` TEXT, `time` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `distance` REAL NOT NULL, `geojson` TEXT NOT NULL, `visible` INTEGER NOT NULL, `isLog` INTEGER NOT NULL, `isPlan` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `way_point` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `owner` TEXT NOT NULL, `nickname` TEXT, `avatar` TEXT, `time` INTEGER NOT NULL, `geojson` TEXT NOT NULL, `visible` INTEGER NOT NULL, `isLog` INTEGER NOT NULL, `isPlan` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL(RoomMasterTable.CREATE_QUERY);
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '771b216b44e691a8baa45ca742f90d88')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `group_history`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `search_history`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `search_favorite`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `track`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `way_point`");
                if (((RoomDatabase) MapDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) MapDatabase_Impl.this).mCallbacks.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) MapDatabase_Impl.this).mCallbacks.get(i7)).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            protected void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (((RoomDatabase) MapDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) MapDatabase_Impl.this).mCallbacks.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) MapDatabase_Impl.this).mCallbacks.get(i7)).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                ((RoomDatabase) MapDatabase_Impl.this).mDatabase = supportSQLiteDatabase;
                MapDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                if (((RoomDatabase) MapDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) MapDatabase_Impl.this).mCallbacks.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) MapDatabase_Impl.this).mCallbacks.get(i7)).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            protected RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(5);
                map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map.put("joinType", new TableInfo.Column("joinType", "TEXT", true, 0, null, 1));
                map.put("password", new TableInfo.Column("password", "TEXT", true, 0, null, 1));
                map.put("time", new TableInfo.Column("time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("group_history", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "group_history");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "group_history(com.carbit.map.sdk.db.entity.GroupHistoryEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(3);
                map2.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map2.put("time", new TableInfo.Column("time", "INTEGER", true, 0, null, 1));
                map2.put("data", new TableInfo.Column("data", "TEXT", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("search_history", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "search_history");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "search_history(com.carbit.map.sdk.db.entity.SearchHistoryEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(3);
                map3.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map3.put("time", new TableInfo.Column("time", "INTEGER", true, 0, null, 1));
                map3.put("data", new TableInfo.Column("data", "TEXT", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("search_favorite", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "search_favorite");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "search_favorite(com.carbit.map.sdk.db.entity.SearchFavoriteEntity).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(13);
                map4.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map4.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map4.put("owner", new TableInfo.Column("owner", "TEXT", true, 0, null, 1));
                map4.put("nickname", new TableInfo.Column("nickname", "TEXT", false, 0, null, 1));
                map4.put(HttpConstants.AVATAR, new TableInfo.Column(HttpConstants.AVATAR, "TEXT", false, 0, null, 1));
                map4.put("time", new TableInfo.Column("time", "INTEGER", true, 0, null, 1));
                map4.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
                map4.put("distance", new TableInfo.Column("distance", "REAL", true, 0, null, 1));
                map4.put("geojson", new TableInfo.Column("geojson", "TEXT", true, 0, null, 1));
                map4.put("visible", new TableInfo.Column("visible", "INTEGER", true, 0, null, 1));
                map4.put("isLog", new TableInfo.Column("isLog", "INTEGER", true, 0, null, 1));
                map4.put("isPlan", new TableInfo.Column("isPlan", "INTEGER", true, 0, null, 1));
                map4.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("track", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "track");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "track(com.carbit.map.sdk.db.entity.TrackEntity).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(11);
                map5.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map5.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map5.put("owner", new TableInfo.Column("owner", "TEXT", true, 0, null, 1));
                map5.put("nickname", new TableInfo.Column("nickname", "TEXT", false, 0, null, 1));
                map5.put(HttpConstants.AVATAR, new TableInfo.Column(HttpConstants.AVATAR, "TEXT", false, 0, null, 1));
                map5.put("time", new TableInfo.Column("time", "INTEGER", true, 0, null, 1));
                map5.put("geojson", new TableInfo.Column("geojson", "TEXT", true, 0, null, 1));
                map5.put("visible", new TableInfo.Column("visible", "INTEGER", true, 0, null, 1));
                map5.put("isLog", new TableInfo.Column("isLog", "INTEGER", true, 0, null, 1));
                map5.put("isPlan", new TableInfo.Column("isPlan", "INTEGER", true, 0, null, 1));
                map5.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("way_point", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "way_point");
                if (tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "way_point(com.carbit.map.sdk.db.entity.WayPointEntity).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
            }
        }, "771b216b44e691a8baa45ca742f90d88", "e10b9c370b78ded5077f756c3f2e3699")).build());
    }

    @Override // com.carbit.map.sdk.db.MapDatabase
    public SearchFavoriteDao createSearchFavoriteDao() {
        SearchFavoriteDao searchFavoriteDao;
        if (this._searchFavoriteDao != null) {
            return this._searchFavoriteDao;
        }
        synchronized (this) {
            try {
                if (this._searchFavoriteDao == null) {
                    this._searchFavoriteDao = new SearchFavoriteDao_Impl(this);
                }
                searchFavoriteDao = this._searchFavoriteDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return searchFavoriteDao;
    }

    @Override // com.carbit.map.sdk.db.MapDatabase
    public SearchHistoryDao createSearchHistoryDao() {
        SearchHistoryDao searchHistoryDao;
        if (this._searchHistoryDao != null) {
            return this._searchHistoryDao;
        }
        synchronized (this) {
            try {
                if (this._searchHistoryDao == null) {
                    this._searchHistoryDao = new SearchHistoryDao_Impl(this);
                }
                searchHistoryDao = this._searchHistoryDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return searchHistoryDao;
    }

    @Override // com.carbit.map.sdk.db.MapDatabase
    public TrackDao createTrackDao() {
        TrackDao trackDao;
        if (this._trackDao != null) {
            return this._trackDao;
        }
        synchronized (this) {
            try {
                if (this._trackDao == null) {
                    this._trackDao = new TrackDao_Impl(this);
                }
                trackDao = this._trackDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return trackDao;
    }

    @Override // com.carbit.map.sdk.db.MapDatabase
    public WayPointDao createWayPointDao() {
        WayPointDao wayPointDao;
        if (this._wayPointDao != null) {
            return this._wayPointDao;
        }
        synchronized (this) {
            try {
                if (this._wayPointDao == null) {
                    this._wayPointDao = new WayPointDao_Impl(this);
                }
                wayPointDao = this._wayPointDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wayPointDao;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(GroupHistoryDao.class, GroupHistoryDao_Impl.getRequiredConverters());
        map.put(SearchHistoryDao.class, SearchHistoryDao_Impl.getRequiredConverters());
        map.put(SearchFavoriteDao.class, SearchFavoriteDao_Impl.getRequiredConverters());
        map.put(TrackDao.class, TrackDao_Impl.getRequiredConverters());
        map.put(WayPointDao.class, WayPointDao_Impl.getRequiredConverters());
        return map;
    }
}
