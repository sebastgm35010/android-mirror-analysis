package com.carbit.map.sdk.db;

import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.blankj.utilcode.util.Utils;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/db/DatabaseManager;", "", "()V", "DB_NAME", "", "MIGRATIONS", "", "Landroidx/room/migration/Migration;", "[Landroidx/room/migration/Migration;", "db", "Lcom/carbit/map/sdk/db/MapDatabase;", "getDb", "()Lcom/carbit/map/sdk/db/MapDatabase;", "db$delegate", "Lkotlin/Lazy;", "CreatedCallBack", "Migration4_5", "Migration5_6", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DatabaseManager {

    @NotNull
    private static final String DB_NAME = "carbitMap.db";

    @NotNull
    public static final DatabaseManager INSTANCE = new DatabaseManager();

    @NotNull
    private static final Migration[] MIGRATIONS = {Migration4_5.INSTANCE, Migration5_6.INSTANCE};

    /* JADX INFO: renamed from: db$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy db = LazyKt__LazyJVMKt.b(new Function0<MapDatabase>() { // from class: com.carbit.map.sdk.db.DatabaseManager$db$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MapDatabase invoke() {
            RoomDatabase.Builder builderAddCallback = Room.databaseBuilder(Utils.getApp(), MapDatabase.class, "carbitMap.db").addCallback(DatabaseManager.CreatedCallBack.INSTANCE);
            Migration[] migrationArr = DatabaseManager.MIGRATIONS;
            RoomDatabase roomDatabaseBuild = builderAddCallback.addMigrations((Migration[]) Arrays.copyOf(migrationArr, migrationArr.length)).build();
            Intrinsics.i(roomDatabaseBuild, "databaseBuilder(Utils.ge…ONS)\n            .build()");
            return (MapDatabase) roomDatabaseBuild;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/carbit/map/sdk/db/DatabaseManager$CreatedCallBack;", "Landroidx/room/RoomDatabase$Callback;", "()V", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE, "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class CreatedCallBack extends RoomDatabase.Callback {

        @NotNull
        public static final CreatedCallBack INSTANCE = new CreatedCallBack();

        private CreatedCallBack() {
        }

        @Override // androidx.room.RoomDatabase.Callback
        public void onCreate(@NotNull SupportSQLiteDatabase db) {
            Intrinsics.j(db, "db");
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/carbit/map/sdk/db/DatabaseManager$Migration4_5;", "Landroidx/room/migration/Migration;", "()V", "migrate", "", "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Migration4_5 extends Migration {

        @NotNull
        public static final Migration4_5 INSTANCE = new Migration4_5();

        private Migration4_5() {
            super(4, 5);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.j(database, "database");
            database.execSQL("alter TABLE track add nickname TEXT");
            database.execSQL("alter TABLE track add avatar TEXT");
            database.execSQL("alter TABLE way_point add nickname TEXT");
            database.execSQL("alter TABLE way_point add avatar TEXT");
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/carbit/map/sdk/db/DatabaseManager$Migration5_6;", "Landroidx/room/migration/Migration;", "()V", "migrate", "", "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Migration5_6 extends Migration {

        @NotNull
        public static final Migration5_6 INSTANCE = new Migration5_6();

        private Migration5_6() {
            super(5, 6);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.j(database, "database");
            L.d("DatabaseManager", "Migration5_6");
            database.execSQL("alter TABLE track add updateTime INTEGER NOT NULL DEFAULT 0");
            database.execSQL("alter TABLE way_point add updateTime INTEGER NOT NULL DEFAULT 0");
            database.execSQL("UPDATE track SET updateTime = time");
            database.execSQL("UPDATE way_point SET updateTime = time");
        }
    }

    private DatabaseManager() {
    }

    @NotNull
    public final MapDatabase getDb() {
        return (MapDatabase) db.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }
}
