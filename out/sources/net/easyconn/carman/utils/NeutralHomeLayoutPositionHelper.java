package net.easyconn.carman.utils;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.view.AddThirdAppCard;
import net.easyconn.carman.view.AppBaseCard;
import net.easyconn.carman.view.MusicLocalCard;
import net.easyconn.carman.view.NaviCard;
import net.easyconn.carman.view.PhoneCard;
import net.easyconn.carman.view.ThirdAppCard;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class NeutralHomeLayoutPositionHelper implements f5.b, f5.d {
    private static final int POSITION_INVALID = -1;
    private static final String TAG = "NeutralHomeLayoutPositionHelper";
    private u3.d cardChangeListener;
    private List<u3.c> mCarList;
    private Context mContext;
    private int startFixPosition;
    private boolean isQQMusicEnable = false;
    private boolean showEntry = g5.f.D().P();

    /* JADX INFO: renamed from: net.easyconn.carman.utils.NeutralHomeLayoutPositionHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$easyconn$carman$common$inter$IHomeType;

        static {
            int[] iArr = new int[i2.c.values().length];
            $SwitchMap$net$easyconn$carman$common$inter$IHomeType = iArr;
            try {
                iArr[i2.c.NAVI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$easyconn$carman$common$inter$IHomeType[i2.c.PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$easyconn$carman$common$inter$IHomeType[i2.c.MUSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public NeutralHomeLayoutPositionHelper(@NotNull Context context, @NotNull u3.d dVar, @NotNull List<u3.c> list, int i7) {
        this.mContext = context;
        this.mCarList = list;
        this.startFixPosition = i7;
        this.cardChangeListener = dVar;
        g5.f.D().t(this);
        InstallAppBroadcastReceiver.h(this);
    }

    private void addApps(List<AppInfo> list) {
        if (!this.showEntry || list == null) {
            return;
        }
        for (AppInfo appInfo : list) {
            if (appInfo != null) {
                AppBaseCard addThirdAppCard = "blank".equals(appInfo.getPackage_name()) ? new AddThirdAppCard(this.mContext) : new ThirdAppCard(this.mContext);
                addThirdAppCard.setData(appInfo);
                if (!this.mCarList.contains(addThirdAppCard)) {
                    this.mCarList.add(addThirdAppCard);
                    addCard(addThirdAppCard);
                }
            }
        }
        calculateFull();
        onEntryCheck();
        L.d(TAG, "list = " + this.mCarList);
    }

    private void addCard(u3.c cVar) {
        this.cardChangeListener.c(cVar);
    }

    private synchronized void calculateFull() {
        AppInfo appInfoB;
        int iB = g5.g.B() + 51;
        if (this.mCarList.size() > iB) {
            for (int size = this.mCarList.size() - 1; size > iB; size--) {
                u3.c cVar = this.mCarList.get(size);
                if (cVar instanceof ThirdAppCard) {
                    this.mCarList.remove(size);
                    removeCard(cVar);
                    String packageName = ((ThirdAppCard) cVar).getPackageName();
                    if (!"blank".equals(packageName) && (appInfoB = g5.f.D().B(packageName)) != null) {
                        g5.f.D().b0(appInfoB.getPosition(), appInfoB, null);
                    }
                }
            }
        }
    }

    private synchronized boolean containBlank() {
        for (int size = this.mCarList.size() - 1; size >= 0; size--) {
            if (this.mCarList.get(size) instanceof AddThirdAppCard) {
                L.d(TAG, "containBlank = true");
                return true;
            }
        }
        return false;
    }

    private synchronized void dealWithAddCard() {
        try {
            AppBaseCard appBaseCardFindCardView = findCardView("blank");
            if (appBaseCardFindCardView == null) {
                if (this.showEntry) {
                    AddThirdAppCard addThirdAppCard = new AddThirdAppCard(this.mContext);
                    addThirdAppCard.setData(g5.f.D().B("blank"));
                    this.mCarList.add(addThirdAppCard);
                    addCard(addThirdAppCard);
                }
            } else if (!this.showEntry) {
                this.mCarList.remove(appBaseCardFindCardView);
                removeCard(appBaseCardFindCardView);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public static u3.c getIHomeCardFromType(Context context, @NonNull i2.c cVar) {
        int i7 = AnonymousClass1.$SwitchMap$net$easyconn$carman$common$inter$IHomeType[cVar.ordinal()];
        if (i7 == 1) {
            return new NaviCard(context);
        }
        if (i7 == 2) {
            return new PhoneCard(context);
        }
        if (i7 != 3) {
            return null;
        }
        return new MusicLocalCard(context);
    }

    private synchronized int getPosition(String str) {
        if (str == null) {
            return -1;
        }
        for (int size = this.mCarList.size() - 1; size >= 0; size--) {
            u3.c cVar = this.mCarList.get(size);
            if ((cVar instanceof AppBaseCard) && str.equals(((AppBaseCard) cVar).getPackageName())) {
                return size;
            }
        }
        return -1;
    }

    private int getRealPositionOfWeChat() {
        int i7 = this.startFixPosition;
        ArrayList<i2.c> homeArray = PageSetting.getHomeArray();
        for (int i8 = 0; i8 < homeArray.size(); i8++) {
            i2.c cVar = homeArray.get(i8);
            if (cVar == i2.c.WECHAT) {
                return i7;
            }
            if (isFixShow(cVar)) {
                i7++;
            }
        }
        return i7;
    }

    private synchronized void initFixCard(HashMap<i2.c, u3.c> map, List<i2.c> list) {
        try {
            removeHide(list);
            for (int i7 = 0; i7 < list.size(); i7++) {
                i2.c cVar = list.get(i7);
                u3.c iHomeCardFromType = map.get(cVar);
                if (iHomeCardFromType == null) {
                    L.d(TAG, "add card type = " + cVar.g());
                    iHomeCardFromType = getIHomeCardFromType(this.mContext, cVar);
                }
                if (iHomeCardFromType != null) {
                    L.d(TAG, "reset card type = " + cVar.g());
                    int i8 = this.startFixPosition + i7;
                    if (i8 > 0 && i8 < this.mCarList.size()) {
                        this.mCarList.add(i8, iHomeCardFromType);
                        addCard(iHomeCardFromType, i8);
                    } else if (i8 >= this.mCarList.size()) {
                        this.mCarList.add(iHomeCardFromType);
                        addCard(iHomeCardFromType);
                    }
                } else {
                    L.d(TAG, "reset card error type = " + cVar.g() + ", i = " + i7 + ",mCardList = " + this.mCarList + ", typeList = " + list);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean isFixShow(i2.c cVar) {
        return (cVar == i2.c.RADIO_MUSIC || cVar == i2.c.WECHAT) ? false : true;
    }

    private void moveToBottom() {
        this.cardChangeListener.b();
    }

    private synchronized void onEntryCheck() {
        try {
            boolean zContainBlank = containBlank();
            boolean z6 = this.showEntry;
            if (z6 && !zContainBlank) {
                onInsertBlank(this.mContext);
            } else if (!z6 && zContainBlank) {
                onRemoveBlank();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void onInsertBlank(Context context) {
        int size = this.mCarList.size() - 1;
        for (int size2 = this.mCarList.size() - 1; size2 >= 0; size2--) {
            if (this.mCarList.get(size2) instanceof AddThirdAppCard) {
                L.d(TAG, "onInsertBlank  blank != null");
                return;
            }
        }
        L.d(TAG, "position = " + size + ", mCardList = " + this.mCarList);
        AddThirdAppCard addThirdAppCard = new AddThirdAppCard(context);
        addThirdAppCard.setData(g5.f.D().B("blank"));
        this.mCarList.add(addThirdAppCard);
        addCard(addThirdAppCard);
        calculateFull();
    }

    private synchronized void onRemoveBlank() {
        for (int size = this.mCarList.size() - 1; size >= 0; size--) {
            u3.c cVar = this.mCarList.get(size);
            if (cVar instanceof AddThirdAppCard) {
                this.mCarList.remove(cVar);
                removeCard(cVar);
                L.d(TAG, "remove success");
                return;
            }
        }
        L.d(TAG, "remove fail");
    }

    private synchronized void removeApps() {
        for (int size = this.mCarList.size() - 1; size >= 0; size--) {
            u3.c cVar = this.mCarList.get(size);
            if (cVar instanceof AppBaseCard) {
                this.mCarList.remove(cVar);
                removeCard(cVar);
            }
        }
    }

    private void removeCard(u3.c cVar) {
        this.cardChangeListener.e(cVar);
    }

    private void removeHide(List<i2.c> list) {
        SparseArray sparseArray = new SparseArray();
        i2.c cVar = i2.c.RADIO_MUSIC;
        int iIndexOf = list.indexOf(cVar);
        list.remove(cVar);
        sparseArray.put(iIndexOf, cVar);
        i2.c cVar2 = i2.c.QQ_MUSIC;
        int iIndexOf2 = list.indexOf(cVar2);
        list.remove(cVar2);
        sparseArray.put(iIndexOf2, cVar2);
        i2.c cVar3 = i2.c.WECHAT;
        int iIndexOf3 = list.indexOf(cVar3);
        L.d(TAG, "weChatIndex = " + iIndexOf3);
        if (iIndexOf3 >= 0) {
            list.remove(cVar3);
            sparseArray.put(iIndexOf3, cVar3);
        }
        i2.c cVar4 = i2.c.CAR_DESKTOP;
        int iIndexOf4 = list.indexOf(cVar4);
        L.d(TAG, "carDesktopIndex = " + iIndexOf4);
        if (iIndexOf4 >= 0) {
            list.remove(cVar4);
            sparseArray.put(iIndexOf4, cVar4);
        }
        L.d(TAG, "removeHide array = " + sparseArray);
    }

    @Nullable
    public synchronized u3.c findCardView(@NonNull i2.c cVar) {
        for (int size = this.mCarList.size() - 1; size >= 0; size--) {
            u3.c cVar2 = this.mCarList.get(size);
            if (cVar2 != null && cVar2.getIHomeType() == cVar) {
                return cVar2;
            }
        }
        return null;
    }

    @Override // f5.d
    public int getInstallActionOrder() {
        return 2;
    }

    public void initThirdAppPage() {
        addApps(g5.f.D().y());
        calculateFull();
    }

    public synchronized int on2CCardAdd(u3.c cVar) {
        int i7;
        try {
            i7 = this.startFixPosition;
            while (i7 < this.mCarList.size() && !(this.mCarList.get(i7) instanceof AppBaseCard)) {
                i7++;
            }
            this.mCarList.add(i7, cVar);
        } catch (Throwable th) {
            throw th;
        }
        return i7;
    }

    public synchronized void onClearAction() {
        removeApps();
        onEntryCheck();
    }

    @Override // f5.b
    public void onDeleteAction(int i7, @NotNull String str) {
    }

    public void onDestroy() {
        g5.f.D().h0(this);
        InstallAppBroadcastReceiver.j(this);
        this.cardChangeListener = null;
    }

    @Override // f5.b
    public void onInsertAction(int i7, @NotNull List<AppInfo> list) {
    }

    public synchronized void onLoginAction(List<AppInfo> list) {
        removeApps();
        addApps(list);
    }

    @Override // f5.b
    public synchronized void onMoveAction(int i7, int i8) {
        AppInfo appInfoA = g5.f.D().A(i7);
        AppInfo appInfoA2 = g5.f.D().A(i8);
        if (appInfoA != null && appInfoA2 != null) {
            String package_name = appInfoA.getPackage_name();
            String package_name2 = appInfoA2.getPackage_name();
            if (package_name != null && package_name2 != null) {
                int position = getPosition(package_name);
                int position2 = getPosition(package_name2);
                if (position != -1 && position2 != -1) {
                    u3.c cVarRemove = this.mCarList.remove(position);
                    removeCard(cVarRemove);
                    this.mCarList.add(position2, cVarRemove);
                    addCard(cVarRemove, position2);
                    onEntryCheck();
                    calculateFull();
                }
            }
        }
    }

    @Override // f5.d
    public void onPackageAdd(AppInfo appInfo) {
    }

    @Override // f5.d
    public synchronized void onPackageRemove(AppInfo appInfo) {
        if (appInfo == null) {
            return;
        }
        AppBaseCard appBaseCardFindCardView = findCardView(appInfo.getPackage_name());
        if (appBaseCardFindCardView != null) {
            this.mCarList.remove(appBaseCardFindCardView);
            removeCard(appBaseCardFindCardView);
            dealWithAddCard();
        }
    }

    public void onReceiveClientInfo() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this.mContext).m();
        g5.f.D().i0(b0VarM.Y0(), b0VarM.V0());
        c2.a.c(this.mContext).o(this.mContext, "key_car_desktop", false);
        SpUtil.put(net.easyconn.carman.common.base.x.a(), SPConstant.SUPPORT_MIRROR, Boolean.valueOf(b0VarM.X0()));
        this.showEntry = g5.f.D().P();
        L.d(TAG, "thread = " + Thread.currentThread() + " showEntry: " + this.showEntry);
        if (this.showEntry) {
            List<u3.c> list = this.mCarList;
            if (!(list.get(list.size() - 1) instanceof AppBaseCard)) {
                initThirdAppPage();
            }
        } else {
            removeApps();
        }
        L.d(TAG, "isQQMusicEnable save = " + this.isQQMusicEnable + ", channel = false");
        if (this.isQQMusicEnable) {
            this.isQQMusicEnable = false;
            onResetFixCard();
        }
        u3.c cVarFindCardView = findCardView(i2.c.WECHAT);
        if (cVarFindCardView != null) {
            cVarFindCardView.onResume();
        }
    }

    public synchronized void onResetAppCard() {
        try {
            for (int size = this.mCarList.size() - 1; size >= 0; size--) {
                u3.c cVar = this.mCarList.get(size);
                if (cVar.getIHomeType() == i2.c.APP) {
                    this.mCarList.remove(cVar);
                    removeCard(cVar);
                }
            }
            initThirdAppPage();
            moveToBottom();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onResetFixCard() {
        try {
            List<i2.c> listSynchronizedList = Collections.synchronizedList(PageSetting.getHomeArray());
            HashMap<i2.c, u3.c> map = new HashMap<>();
            for (int size = this.mCarList.size() - 1; size >= 0; size--) {
                u3.c cVar = this.mCarList.get(size);
                if (cVar.getIHomeType() != i2.c.TO_CUSTOM && listSynchronizedList.contains(cVar.getIHomeType())) {
                    this.mCarList.remove(cVar);
                    removeCard(cVar);
                    map.put(cVar.getIHomeType(), cVar);
                }
            }
            L.d(TAG, "homeArray = " + listSynchronizedList);
            initFixCard(map, listSynchronizedList);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void addCard(u3.c cVar, int i7) {
        this.cardChangeListener.a(cVar, i7);
    }

    @Override // f5.b
    public void onDeleteAction(int i7, @NotNull List<AppInfo> list) {
        Iterator<AppInfo> it = list.iterator();
        while (it.hasNext()) {
            int position = getPosition(it.next().getPackage_name());
            if (position != -1) {
                removeCard(this.mCarList.remove(position));
                dealWithAddCard();
            }
        }
    }

    @Override // f5.b
    public synchronized void onInsertAction(int i7, @NotNull String str) {
    }

    private synchronized AppBaseCard findCardView(String str) {
        if (str == null) {
            return null;
        }
        for (int size = this.mCarList.size() - 1; size >= 0; size--) {
            u3.c cVar = this.mCarList.get(size);
            if ((cVar instanceof AppBaseCard) && str.equals(((AppBaseCard) cVar).getPackageName())) {
                return (AppBaseCard) cVar;
            }
        }
        return null;
    }
}
