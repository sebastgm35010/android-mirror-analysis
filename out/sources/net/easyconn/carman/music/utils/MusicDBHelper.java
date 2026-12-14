package net.easyconn.carman.music.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\u000b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lnet/easyconn/carman/music/utils/MusicDBHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "name", "", "factory", "Landroid/database/sqlite/SQLiteDatabase$CursorFactory;", WiseOpenHianalyticsData.UNION_VERSION, "", "(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V", "TAG", "getTAG", "()Ljava/lang/String;", "createMusicList", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "insertMusicAudioInfo", "audioInfo", "Lnet/easyconn/carman/music/modle/AudioInfo;", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE, "onUpgrade", "oldVersion", "newVersion", "queryMusicAudioInfo", "", "Companion", "module_music_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MusicDBHelper extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VERSION = 1;

    @Nullable
    private static MusicDBHelper helper;

    @NotNull
    private final String TAG;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/easyconn/carman/music/utils/MusicDBHelper$Companion;", "", "()V", "VERSION", "", "helper", "Lnet/easyconn/carman/music/utils/MusicDBHelper;", "get", "context", "Landroid/content/Context;", "module_music_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final synchronized MusicDBHelper get(@NotNull Context context) {
            try {
                Intrinsics.j(context, "context");
                if (MusicDBHelper.helper == null) {
                    synchronized (MusicDBHelper.class) {
                        try {
                            if (MusicDBHelper.helper == null) {
                                MusicDBHelper.helper = new MusicDBHelper(context, "music.db", null, 1, null);
                            }
                            Unit unit = Unit.f48771a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return MusicDBHelper.helper;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MusicDBHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, cursorFactory, i7);
    }

    private final void createMusicList(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS music_list(_id integer primary key autoincrement,  title text, artist text, album text, albumId integer, songId integer, path text)");
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public final void insertMusicAudioInfo(@NotNull AudioInfo audioInfo) {
        Intrinsics.j(audioInfo, "audioInfo");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (writableDatabase.isOpen()) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(H5PersonalNormalWebCover.KEY_TITLE, audioInfo.getTitle());
                contentValues.put("artist", audioInfo.getArtist());
                contentValues.put("album", audioInfo.getAlbum());
                contentValues.put("albumId", Integer.valueOf(audioInfo.getAlbumId()));
                contentValues.put("songId", Integer.valueOf(audioInfo.getSongId()));
                contentValues.put(FileDownloadModel.PATH, audioInfo.getPath());
                writableDatabase.insert("music_list", null, contentValues);
            } catch (Exception unused) {
            } finally {
                if (writableDatabase.isOpen()) {
                    writableDatabase.close();
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(@NotNull SQLiteDatabase db) {
        Intrinsics.j(db, "db");
        createMusicList(db);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(@NotNull SQLiteDatabase db, int oldVersion, int newVersion) {
        Intrinsics.j(db, "db");
    }

    public final boolean queryMusicAudioInfo(@NotNull AudioInfo audioInfo) {
        Intrinsics.j(audioInfo, "audioInfo");
        SQLiteDatabase readableDatabase = getReadableDatabase();
        boolean z6 = false;
        if (readableDatabase.isOpen()) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = readableDatabase.query("music_list", new String[]{"*"}, " songId = ? ", new String[]{String.valueOf(audioInfo.getSongId())}, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToNext()) {
                        z6 = true;
                    }
                } catch (Exception e7) {
                    L.e(this.TAG, e7);
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (readableDatabase.isOpen()) {
                    readableDatabase.close();
                }
            }
        }
        return z6;
    }

    private MusicDBHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i7) {
        super(context, str, cursorFactory, i7);
        this.TAG = "MusicDBHelper";
    }
}
