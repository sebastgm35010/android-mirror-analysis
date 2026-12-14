package x3;

import android.content.Context;
import g5.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.mirror.MirrorAppCard;
import net.easyconn.carman.mirror.MirrorManagerAppCard;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PageSetting;

/* JADX INFO: loaded from: classes7.dex */
public class b implements f5.d, f5.b, u3.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f60806b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final List f60807f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private a f60808g0;

    public interface a {
        IMirrorCard b(i2.c cVar);

        void d(boolean z6);
    }

    public b(Context context, List list, a aVar) {
        this.f60806b = context;
        this.f60807f0 = list;
        this.f60808g0 = aVar;
    }

    private IMirrorCard g(String str) {
        if (str == null) {
            return null;
        }
        for (int size = this.f60807f0.size() - 1; size >= 0; size--) {
            IMirrorCard iMirrorCard = (IMirrorCard) this.f60807f0.get(size);
            if ((iMirrorCard instanceof MirrorAppCard) && str.equals(((MirrorAppCard) iMirrorCard).getRecordedString())) {
                return iMirrorCard;
            }
        }
        return null;
    }

    private void i(ArrayList arrayList) {
        IMirrorCard iMirrorCardB;
        Iterator it = arrayList.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            i2.c cVar = (i2.c) it.next();
            a aVar = this.f60808g0;
            if (aVar != null && (iMirrorCardB = aVar.b(cVar)) != null) {
                synchronized (this.f60807f0) {
                    try {
                        if (i7 < this.f60807f0.size()) {
                            this.f60807f0.add(i7, iMirrorCardB);
                        } else {
                            this.f60807f0.add(iMirrorCardB);
                        }
                        i7++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private boolean j(IMirrorCard iMirrorCard, ArrayList arrayList) {
        if (iMirrorCard == null || iMirrorCard.getCardType() == null) {
            return false;
        }
        i2.c cardType = iMirrorCard.getCardType();
        if (i2.c.CAR_DESKTOP == cardType) {
            return true;
        }
        return arrayList.contains(cardType);
    }

    private void l(int i7) {
        if (i7 == 0) {
            synchronized (this.f60807f0) {
                try {
                    for (int size = this.f60807f0.size() - 1; size >= 0; size--) {
                        IMirrorCard iMirrorCard = (IMirrorCard) this.f60807f0.get(size);
                        if ((iMirrorCard instanceof MirrorAppCard) || (iMirrorCard instanceof MirrorManagerAppCard)) {
                            this.f60807f0.remove(iMirrorCard);
                        }
                    }
                    h();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (i7 == 1) {
            synchronized (this.f60807f0) {
                try {
                    ArrayList<i2.c> homeArray = PageSetting.getHomeArray();
                    for (int size2 = this.f60807f0.size() - 1; size2 >= 0; size2--) {
                        IMirrorCard iMirrorCard2 = (IMirrorCard) this.f60807f0.get(size2);
                        if (j(iMirrorCard2, homeArray)) {
                            this.f60807f0.remove(iMirrorCard2);
                        }
                    }
                    i(homeArray);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // net.easyconn.carman.common.inter.OnCardResetListener
    public void d(int i7) {
        l(i7);
        a aVar = this.f60808g0;
        if (aVar != null) {
            aVar.d(i7 == 0);
        }
        m();
    }

    @Override // f5.d
    public int getInstallActionOrder() {
        return 1;
    }

    public void h() {
        if (f.D().P()) {
            List listY = f.D().y();
            for (int i7 = 0; i7 < listY.size(); i7++) {
                AppInfo appInfo = (AppInfo) listY.get(i7);
                if (appInfo == null) {
                    L.d("MirrorAppPositionHelper", "initAppCardPosition() continue because appInfo null");
                } else if ("blank".equals(appInfo.getPackage_name())) {
                    MirrorManagerAppCard mirrorManagerAppCard = new MirrorManagerAppCard(this.f60806b);
                    if (this.f60807f0.contains(mirrorManagerAppCard)) {
                        L.d("MirrorAppPositionHelper", "skip add MirrorManageAppCard because exist in CardList");
                    } else {
                        this.f60807f0.add(mirrorManagerAppCard);
                    }
                } else {
                    MirrorAppCard mirrorAppCard = new MirrorAppCard(this.f60806b);
                    mirrorAppCard.setAppInfo(appInfo);
                    if (this.f60807f0.contains(mirrorAppCard)) {
                        L.d("MirrorAppPositionHelper", "skip add MirrorAppCard because exist in CardList " + appInfo);
                    } else {
                        this.f60807f0.add(mirrorAppCard);
                    }
                }
            }
        }
        f();
    }

    public void k() {
        l(0);
        l(1);
        L.d("MirrorAppPositionHelper", "resetAll list = " + this.f60807f0);
    }

    @Override // f5.b
    public void onDeleteAction(int i7, String str) {
    }

    @Override // f5.b
    public void onInsertAction(int i7, String str) {
    }

    @Override // f5.d
    public void onPackageRemove(AppInfo appInfo) {
        if (appInfo != null) {
            IMirrorCard iMirrorCardG = g(appInfo.getPackage_name());
            if (iMirrorCardG != null) {
                this.f60807f0.remove(iMirrorCardG);
                a aVar = this.f60808g0;
                if (aVar != null) {
                    aVar.d(false);
                }
            }
            m();
        }
    }

    @Override // f5.b
    public void onDeleteAction(int i7, List list) {
    }

    @Override // f5.b
    public void onInsertAction(int i7, List list) {
    }

    @Override // u3.d
    public void b() {
    }

    public void f() {
    }

    public void m() {
    }

    @Override // u3.d
    public void c(u3.c cVar) {
    }

    @Override // u3.d
    public void e(u3.c cVar) {
    }

    @Override // f5.d
    public void onPackageAdd(AppInfo appInfo) {
    }

    @Override // u3.d
    public void a(u3.c cVar, int i7) {
    }

    @Override // f5.b
    public void onMoveAction(int i7, int i8) {
    }
}
