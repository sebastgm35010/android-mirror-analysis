package com.carbit.map.sdk.utils;

import android.annotation.SuppressLint;
import com.carbit.map.sdk.listen.OnCarbitModeChangeListen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CarbitMapModeManager {
    public static boolean isFullView = false;
    public static boolean isOffLine = false;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile CarbitMapModeManager mInstance;
    private List<OnCarbitModeChangeListen> listenList = new ArrayList();

    private CarbitMapModeManager() {
    }

    public static CarbitMapModeManager getInstance() {
        if (mInstance == null) {
            synchronized (CarbitMapModeManager.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new CarbitMapModeManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public void addCarbitModeChangeListen(OnCarbitModeChangeListen onCarbitModeChangeListen) {
        if (this.listenList.contains(onCarbitModeChangeListen)) {
            return;
        }
        this.listenList.add(onCarbitModeChangeListen);
    }

    public void changeCarbitMode(boolean z6) {
        Iterator<OnCarbitModeChangeListen> it = this.listenList.iterator();
        while (it.hasNext()) {
            it.next().changeMode(z6);
        }
    }

    public void changeNavi(boolean z6) {
        Iterator<OnCarbitModeChangeListen> it = this.listenList.iterator();
        while (it.hasNext()) {
            it.next().changeNavi(z6);
        }
    }

    public void removeCarbitModeChangeListen(OnCarbitModeChangeListen onCarbitModeChangeListen) {
        this.listenList.remove(onCarbitModeChangeListen);
    }
}
