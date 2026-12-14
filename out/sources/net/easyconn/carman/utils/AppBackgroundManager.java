package net.easyconn.carman.utils;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public class AppBackgroundManager {
    static final AppBackgroundManager mInstance = new AppBackgroundManager();
    private int mActivityStated;
    private String mLastStartActivityName;
    private ArrayList<IAppStateChangeListener> mListeners;
    private boolean isAppForeground = false;
    private final int STATE_OPEN = 0;
    private final int STATE_RESUMED = 1;
    private final int STATE_STOPPED = 2;
    private AtomicBoolean mLastResume = new AtomicBoolean(false);
    private AtomicInteger mMultiStart = new AtomicInteger(0);
    private boolean isLockScreen = false;

    public interface IAppStateChangeListener {
        void onAppStateChanged(boolean z6);
    }

    private AppBackgroundManager() {
    }

    private void callBackState(boolean z6) {
        Iterator<IAppStateChangeListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onAppStateChanged(z6);
        }
    }

    public static AppBackgroundManager getInstance() {
        return mInstance;
    }

    private void onAppForegroundStateChange(boolean z6) {
        ArrayList<IAppStateChangeListener> arrayList = this.mListeners;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        if (this.isLockScreen) {
            this.isLockScreen = false;
        } else {
            callBackState(z6);
        }
    }

    public boolean isAppOnForeground() {
        return this.isAppForeground;
    }

    public void onActivityStarted(String str) {
        if ((TextUtils.isEmpty(str) || !str.equals(this.mLastStartActivityName)) && this.mLastResume.get()) {
            this.mMultiStart.incrementAndGet();
        }
        this.mLastStartActivityName = str;
        this.mLastResume.set(true);
        if (this.isAppForeground) {
            this.mActivityStated = 1;
        } else {
            this.mActivityStated = 0;
            onAppForegroundStateChange(true);
        }
        this.isAppForeground = true;
    }

    public void onActivityStopped() {
        if (this.mMultiStart.get() > 1) {
            this.mMultiStart.decrementAndGet();
            return;
        }
        this.mLastResume.set(false);
        if (this.mActivityStated == 1) {
            this.mActivityStated = 2;
        } else if (this.isAppForeground) {
            this.mMultiStart.set(0);
            this.isAppForeground = false;
            onAppForegroundStateChange(false);
        }
    }

    public void regAppStateListener(IAppStateChangeListener iAppStateChangeListener) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        if (iAppStateChangeListener != null) {
            this.mListeners.add(iAppStateChangeListener);
        }
    }

    public void setLockScreen(boolean z6) {
        this.isLockScreen = z6;
    }
}
