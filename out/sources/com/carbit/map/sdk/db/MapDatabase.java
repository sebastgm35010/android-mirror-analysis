package com.carbit.map.sdk.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.carbit.map.sdk.db.dao.GroupHistoryDao;
import com.carbit.map.sdk.db.dao.SearchFavoriteDao;
import com.carbit.map.sdk.db.dao.SearchHistoryDao;
import com.carbit.map.sdk.db.dao.TrackDao;
import com.carbit.map.sdk.db.dao.WayPointDao;
import com.carbit.map.sdk.db.entity.GroupHistoryEntity;
import com.carbit.map.sdk.db.entity.SearchFavoriteEntity;
import com.carbit.map.sdk.db.entity.SearchHistoryEntity;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Database(entities = {GroupHistoryEntity.class, SearchHistoryEntity.class, SearchFavoriteEntity.class, TrackEntity.class, WayPointEntity.class}, exportSchema = false, version = 6)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u0004H&J\b\u0010\u001e\u001a\u00020\nH&J\b\u0010\u001f\u001a\u00020\u000fH&J\b\u0010 \u001a\u00020\u0014H&J\b\u0010!\u001a\u00020\u0019H&R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001b¨\u0006\""}, d2 = {"Lcom/carbit/map/sdk/db/MapDatabase;", "Landroidx/room/RoomDatabase;", "()V", "groupHistoryDao", "Lcom/carbit/map/sdk/db/dao/GroupHistoryDao;", "getGroupHistoryDao", "()Lcom/carbit/map/sdk/db/dao/GroupHistoryDao;", "groupHistoryDao$delegate", "Lkotlin/Lazy;", "searchFavoriteDao", "Lcom/carbit/map/sdk/db/dao/SearchFavoriteDao;", "getSearchFavoriteDao", "()Lcom/carbit/map/sdk/db/dao/SearchFavoriteDao;", "searchFavoriteDao$delegate", "searchHistoryDao", "Lcom/carbit/map/sdk/db/dao/SearchHistoryDao;", "getSearchHistoryDao", "()Lcom/carbit/map/sdk/db/dao/SearchHistoryDao;", "searchHistoryDao$delegate", "trackDao", "Lcom/carbit/map/sdk/db/dao/TrackDao;", "getTrackDao", "()Lcom/carbit/map/sdk/db/dao/TrackDao;", "trackDao$delegate", "wayPointDao", "Lcom/carbit/map/sdk/db/dao/WayPointDao;", "getWayPointDao", "()Lcom/carbit/map/sdk/db/dao/WayPointDao;", "wayPointDao$delegate", "createGroupHistoryDao", "createSearchFavoriteDao", "createSearchHistoryDao", "createTrackDao", "createWayPointDao", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class MapDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: groupHistoryDao$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy groupHistoryDao = LazyKt__LazyJVMKt.b(new Function0<GroupHistoryDao>() { // from class: com.carbit.map.sdk.db.MapDatabase$groupHistoryDao$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final GroupHistoryDao invoke() {
            return this.this$0.createGroupHistoryDao();
        }
    });

    /* JADX INFO: renamed from: searchHistoryDao$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy searchHistoryDao = LazyKt__LazyJVMKt.b(new Function0<SearchHistoryDao>() { // from class: com.carbit.map.sdk.db.MapDatabase$searchHistoryDao$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SearchHistoryDao invoke() {
            return this.this$0.createSearchHistoryDao();
        }
    });

    /* JADX INFO: renamed from: searchFavoriteDao$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy searchFavoriteDao = LazyKt__LazyJVMKt.b(new Function0<SearchFavoriteDao>() { // from class: com.carbit.map.sdk.db.MapDatabase$searchFavoriteDao$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SearchFavoriteDao invoke() {
            return this.this$0.createSearchFavoriteDao();
        }
    });

    /* JADX INFO: renamed from: trackDao$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy trackDao = LazyKt__LazyJVMKt.b(new Function0<TrackDao>() { // from class: com.carbit.map.sdk.db.MapDatabase$trackDao$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TrackDao invoke() {
            return this.this$0.createTrackDao();
        }
    });

    /* JADX INFO: renamed from: wayPointDao$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy wayPointDao = LazyKt__LazyJVMKt.b(new Function0<WayPointDao>() { // from class: com.carbit.map.sdk.db.MapDatabase$wayPointDao$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final WayPointDao invoke() {
            return this.this$0.createWayPointDao();
        }
    });

    @NotNull
    public abstract GroupHistoryDao createGroupHistoryDao();

    @NotNull
    public abstract SearchFavoriteDao createSearchFavoriteDao();

    @NotNull
    public abstract SearchHistoryDao createSearchHistoryDao();

    @NotNull
    public abstract TrackDao createTrackDao();

    @NotNull
    public abstract WayPointDao createWayPointDao();

    @NotNull
    public GroupHistoryDao getGroupHistoryDao() {
        return (GroupHistoryDao) this.groupHistoryDao.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public SearchFavoriteDao getSearchFavoriteDao() {
        return (SearchFavoriteDao) this.searchFavoriteDao.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public SearchHistoryDao getSearchHistoryDao() {
        return (SearchHistoryDao) this.searchHistoryDao.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public TrackDao getTrackDao() {
        return (TrackDao) this.trackDao.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public WayPointDao getWayPointDao() {
        return (WayPointDao) this.wayPointDao.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }
}
