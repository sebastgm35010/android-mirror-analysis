package x3;

import android.content.Context;
import net.easyconn.carman.mirror.vm.j;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;
import u3.i;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f60819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f60820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f60821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f60822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f5.d f60823e;

    class a implements f5.d {
        a() {
        }

        @Override // f5.d
        public int getInstallActionOrder() {
            return 0;
        }

        @Override // f5.d
        public void onPackageAdd(AppInfo appInfo) {
            L.d("PalaceGridVm2AppHelper", "onPackageAdd() appInfo:" + appInfo);
        }

        @Override // f5.d
        public void onPackageRemove(AppInfo appInfo) {
            L.d("PalaceGridVm2AppHelper", "onPackageRemove() appInfo:" + appInfo);
            e.this.a(appInfo.getPackage_name(), false);
        }
    }

    public interface b {
        void c(String str);

        void n(String str);
    }

    public e(Context context) {
        this(context, -1);
    }

    public void a(String str, boolean z6) {
        b bVar = this.f60821c;
        if (bVar != null) {
            if (z6) {
                bVar.c(str);
            } else {
                bVar.n(str);
            }
        }
    }

    public void b(b bVar) {
        this.f60821c = bVar;
        InstallAppBroadcastReceiver.h(this.f60823e);
        j.a().c(this.f60822d);
    }

    public void c() {
        InstallAppBroadcastReceiver.j(this.f60823e);
        j.a().d(this.f60822d);
    }

    public e(Context context, int i7) {
        this.f60822d = new i() { // from class: x3.d
            @Override // u3.i
            public final void a(String str, boolean z6) {
                this.f60818a.a(str, z6);
            }
        };
        this.f60823e = new a();
        this.f60819a = context;
        this.f60820b = i7;
    }
}
