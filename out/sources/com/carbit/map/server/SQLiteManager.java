package com.carbit.map.server;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.view.BaseCoverLayout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "暂时不用")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R-\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR-\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\nj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010`\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/server/SQLiteManager;", "", "()V", "TAG", "", "mTimer", "Ljava/util/Timer;", "mTimerTask", "Ljava/util/TimerTask;", "openTimes", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getOpenTimes", "()Ljava/util/HashMap;", "sqLiteDatabases", "Landroid/database/sqlite/SQLiteDatabase;", "getSqLiteDatabases", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE, "", "onDestroy", "module_map_data_server_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SQLiteManager {

    @NotNull
    public static final String TAG = "SQLiteManager";

    @Nullable
    private static Timer mTimer;

    @Nullable
    private static TimerTask mTimerTask;

    @NotNull
    public static final SQLiteManager INSTANCE = new SQLiteManager();

    @NotNull
    private static final HashMap<String, SQLiteDatabase> sqLiteDatabases = new HashMap<>();

    @NotNull
    private static final HashMap<String, Long> openTimes = new HashMap<>();

    private SQLiteManager() {
    }

    @NotNull
    public final HashMap<String, Long> getOpenTimes() {
        return openTimes;
    }

    @NotNull
    public final HashMap<String, SQLiteDatabase> getSqLiteDatabases() {
        return sqLiteDatabases;
    }

    public final void onCreate() {
        if (mTimer == null) {
            mTimer = new Timer();
        }
        if (mTimerTask == null) {
            mTimerTask = new TimerTask() { // from class: com.carbit.map.server.SQLiteManager$onCreate$$inlined$timerTask$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    ArrayList<String> arrayList = new ArrayList();
                    for (Map.Entry<String, SQLiteDatabase> entry : SQLiteManager.INSTANCE.getSqLiteDatabases().entrySet()) {
                        String key = entry.getKey();
                        long time = new Date().getTime();
                        Long l6 = SQLiteManager.INSTANCE.getOpenTimes().get(key);
                        if (l6 == null) {
                            l6 = 0L;
                        }
                        if (time - l6.longValue() > 5000) {
                            Log.d(SQLiteManager.TAG, arrayList + "'s db is close");
                            entry.getValue().close();
                            arrayList.add(key);
                        }
                    }
                    for (String str : arrayList) {
                        SQLiteManager sQLiteManager = SQLiteManager.INSTANCE;
                        sQLiteManager.getSqLiteDatabases().remove(str);
                        sQLiteManager.getOpenTimes().remove(str);
                    }
                }
            };
        }
        Timer timer = mTimer;
        Intrinsics.g(timer);
        timer.schedule(mTimerTask, 1000L);
    }

    public final void onDestroy() {
        Timer timer = mTimer;
        if (timer != null) {
            Intrinsics.g(timer);
            timer.cancel();
            mTimer = null;
        }
        TimerTask timerTask = mTimerTask;
        if (timerTask != null) {
            Intrinsics.g(timerTask);
            timerTask.cancel();
            mTimerTask = null;
        }
    }
}
