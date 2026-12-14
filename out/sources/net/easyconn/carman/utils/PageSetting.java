package net.easyconn.carman.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.easyconn.carman.common.inter.OnCardResetListener;

/* JADX INFO: loaded from: classes8.dex */
public class PageSetting {
    public static final int APP_ITEM_COUNT = 4;
    private static final i2.c[] HOME_PAGE;
    private static final String KEY_CAR_DESKTOP_LOAD = "key_car_desktop_load";
    private static final String KEY_VERSION = "key_version";
    private static final String TAG = "PageSetting";
    public static final int TOATAL_PAGE = 5;
    public static int T_BEGIN = 2;
    public static final List<i2.c> homeArray;
    private static PageSetting instance;
    private List<OnCardResetListener> listeners = new ArrayList();

    public interface Main2Setting {
        public static final int TOTAL_APP_ITEM_COUNT = 50;
    }

    static {
        List<i2.c> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        homeArray = listSynchronizedList;
        if (Config.isStandard() || Config.isSdk()) {
            HOME_PAGE = new i2.c[]{i2.c.GOOGLE_MAP, i2.c.MUSIC, i2.c.PHONE, i2.c.YOUTOBE, i2.c.MEMBER_CENTER, i2.c.MAPBOX, i2.c.MAPBOX_TRACK, i2.c.MAPBOX_GROUP, i2.c.SPOTIFY, i2.c.SETTING};
        } else {
            HOME_PAGE = new i2.c[]{i2.c.NAVI, i2.c.MUSIC, i2.c.PHONE};
        }
        checkVersion();
        String string = HolderSPUtils.getString(net.easyconn.carman.common.base.x.a(), TAG, "");
        if (TextUtils.isEmpty(string)) {
            listSynchronizedList.addAll(Arrays.asList(HOME_PAGE));
        } else {
            for (String str : string.split(File.separator)) {
                i2.c typeFormString = getTypeFormString(str);
                if (typeFormString != null) {
                    homeArray.add(typeFormString);
                }
            }
        }
        L.d(TAG, "homeArray = " + homeArray);
    }

    private PageSetting() {
    }

    private static void checkVersion() {
        if (getVersion() != HolderSPUtils.getInt(net.easyconn.carman.common.base.x.a(), KEY_VERSION, -1)) {
            HolderSPUtils.remove(net.easyconn.carman.common.base.x.a(), TAG);
            HolderSPUtils.put(net.easyconn.carman.common.base.x.a(), KEY_VERSION, Integer.valueOf(getVersion()));
        }
    }

    @NonNull
    public static ArrayList<i2.c> getHomeArray() {
        return new ArrayList<>(homeArray);
    }

    public static PageSetting getInstance() {
        if (instance == null) {
            synchronized (PageSetting.class) {
                try {
                    if (instance == null) {
                        instance = new PageSetting();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private static i2.c getTypeFormString(String str) {
        i2.c cVar = i2.c.NAVI;
        if (cVar.g().equals(str)) {
            return cVar;
        }
        i2.c cVar2 = i2.c.MUSIC;
        if (cVar2.g().equals(str)) {
            return cVar2;
        }
        i2.c cVar3 = i2.c.DRIVE_ASSIST;
        if (cVar3.g().equals(str)) {
            return cVar3;
        }
        i2.c cVar4 = i2.c.DRIVING_RECORD;
        if (cVar4.g().equals(str)) {
            return cVar4;
        }
        i2.c cVar5 = i2.c.IM;
        if (cVar5.g().equals(str)) {
            return cVar5;
        }
        i2.c cVar6 = i2.c.PHONE;
        if (cVar6.g().equals(str)) {
            return cVar6;
        }
        i2.c cVar7 = i2.c.RADIO_MUSIC;
        if (cVar7.g().equals(str)) {
            return cVar7;
        }
        i2.c cVar8 = i2.c.XMLY_MUSIC;
        if (cVar8.g().equals(str)) {
            return cVar8;
        }
        i2.c cVar9 = i2.c.QQ_MUSIC;
        if (cVar9.g().equals(str)) {
            return cVar9;
        }
        i2.c cVar10 = i2.c.TO_CUSTOM;
        if (cVar10.g().equals(str)) {
            return cVar10;
        }
        i2.c cVar11 = i2.c.WECHAT;
        if (cVar11.g().equals(str)) {
            return cVar11;
        }
        i2.c cVar12 = i2.c.CAR_DESKTOP;
        if (cVar12.g().equals(str)) {
            return cVar12;
        }
        return null;
    }

    private static int getVersion() {
        return 2;
    }

    public void addCardResetListener(@NonNull OnCardResetListener onCardResetListener) {
        if (this.listeners.contains(onCardResetListener)) {
            return;
        }
        this.listeners.add(onCardResetListener);
    }

    public boolean isCarDeskLoad() {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), KEY_CAR_DESKTOP_LOAD, false);
    }

    public void notifyReset(int i7) {
        for (OnCardResetListener onCardResetListener : this.listeners) {
            if (onCardResetListener != null) {
                onCardResetListener.d(i7);
            }
        }
    }

    public void onEasyConnect(boolean z6) {
    }

    public void removeCardResetListener(@NonNull OnCardResetListener onCardResetListener) {
        this.listeners.remove(onCardResetListener);
    }

    public void saveCarDeskLoad(int i7) {
        ArrayList<i2.c> homeArray2 = getHomeArray();
        i2.c cVar = i2.c.CAR_DESKTOP;
        if (homeArray2.contains(cVar) || isCarDeskLoad() || i7 < 0) {
            return;
        }
        if (i7 < homeArray2.size()) {
            homeArray2.add(i7, cVar);
        } else {
            homeArray2.add(cVar);
        }
        updatePosition(homeArray2);
        SpUtil.put(net.easyconn.carman.common.base.x.a(), KEY_CAR_DESKTOP_LOAD, Boolean.TRUE);
    }

    public void updatePosition(List<i2.c> list) {
        List<i2.c> list2 = homeArray;
        list2.clear();
        list2.addAll(list);
        L.d(TAG, "updatePosition = " + list2);
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        while (true) {
            List<i2.c> list3 = homeArray;
            if (i7 >= list3.size()) {
                HolderSPUtils.put(net.easyconn.carman.common.base.x.a(), TAG, sb.toString());
                return;
            }
            i2.c cVar = list3.get(i7);
            if (cVar != null && cVar != i2.c.TO_CUSTOM) {
                sb.append(list3.get(i7).g());
                sb.append(File.separator);
            }
            i7++;
        }
    }
}
