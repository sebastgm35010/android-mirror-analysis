package x3;

import android.app.Activity;
import android.content.Context;
import g5.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.easyconn.carman.common.base.h;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.inter.OnCardResetListener;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PageSetting;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f60809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f60810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f60811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final OnCardResetListener f60812d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f5.b f60813e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f5.d f60814f = new C0379c();

    class a implements OnCardResetListener {
        a() {
        }

        @Override // net.easyconn.carman.common.inter.OnCardResetListener
        public void d(int i7) {
            L.d("PalaceGridThirdAppHelper", "onResetCard() resetType:" + i7);
        }
    }

    class b implements f5.b {
        b() {
        }

        @Override // f5.b
        public void onDeleteAction(int i7, String str) {
            L.d("PalaceGridThirdAppHelper", "onDeleteAction() appPosition:" + i7 + ", packageName:" + str);
        }

        @Override // f5.b
        public void onInsertAction(int i7, String str) {
            L.d("PalaceGridThirdAppHelper", "onInsertAction() appPosition:" + i7 + ", packageName:" + str);
            AppInfo appInfoB = f.D().B(str);
            if (appInfoB != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(appInfoB);
                c.this.d(arrayList);
            }
        }

        @Override // f5.b
        public void onMoveAction(int i7, int i8) {
            L.d("PalaceGridThirdAppHelper", "onMoveAction() fromAppPosition:" + i7 + ", endAppPosition:" + i8);
        }

        @Override // f5.b
        public void onDeleteAction(int i7, List list) {
            L.d("PalaceGridThirdAppHelper", "onDeleteAction() appPosition:" + i7 + ", appInfos:" + list);
            c.this.c(list);
        }

        @Override // f5.b
        public void onInsertAction(int i7, List list) {
            L.d("PalaceGridThirdAppHelper", "onInsertAction() appPosition:" + i7 + ", appInfos:" + list);
            c.this.d(list);
        }
    }

    /* JADX INFO: renamed from: x3.c$c, reason: collision with other inner class name */
    class C0379c implements f5.d {
        C0379c() {
        }

        @Override // f5.d
        public int getInstallActionOrder() {
            return 0;
        }

        @Override // f5.d
        public void onPackageAdd(AppInfo appInfo) {
            L.d("PalaceGridThirdAppHelper", "onPackageAdd() appInfo:" + appInfo);
        }

        @Override // f5.d
        public void onPackageRemove(AppInfo appInfo) {
            L.d("PalaceGridThirdAppHelper", "onPackageRemove() appInfo:" + appInfo);
            c.this.c(Collections.singletonList(appInfo));
        }
    }

    public interface d {
        void f(List list);

        void l(List list);
    }

    public c(Context context, int i7) {
        this.f60809a = context;
        this.f60810b = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(List list) {
        d dVar;
        boolean zH = h(this.f60809a);
        L.d("PalaceGridThirdAppHelper", "callbackOnDeleteAppInfo() type:" + this.f60810b + ", supportDisplayThirdApp:" + zH);
        if ((this.f60810b == 2 || zH) && (dVar = this.f60811c) != null) {
            dVar.f(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(List list) {
        d dVar;
        boolean zH = h(this.f60809a);
        L.d("PalaceGridThirdAppHelper", "callbackOnInsertAppInfo() type:" + this.f60810b + ", supportDisplayThirdApp:" + zH);
        if ((this.f60810b == 2 || zH) && (dVar = this.f60811c) != null) {
            dVar.l(list);
        }
    }

    public static boolean e() {
        return h.a(SpUtil.getInt(x.a(), "KEY_RECORD_CONNECT_TYPE", h.STANDARD.f())) == h.NI;
    }

    public static boolean h(Context context) {
        boolean z6 = context instanceof Activity;
        boolean zI = i();
        boolean zE = e();
        if (z6) {
            zI = zI && zE;
        }
        L.d("PalaceGridThirdAppHelper", "supportDisplayThirdApp:" + zI);
        return zI;
    }

    public static boolean i() {
        if (m2.e.h().Q()) {
            return h0.k(x.a()).m().Y0() || f.D().P();
        }
        return false;
    }

    public void f(d dVar) {
        this.f60811c = dVar;
        PageSetting.getInstance().addCardResetListener(this.f60812d);
        f.D().t(this.f60813e);
        InstallAppBroadcastReceiver.h(this.f60814f);
    }

    public void g() {
        this.f60811c = null;
        PageSetting.getInstance().removeCardResetListener(this.f60812d);
        f.D().h0(this.f60813e);
        InstallAppBroadcastReceiver.j(this.f60814f);
    }
}
