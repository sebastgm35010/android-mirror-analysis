package net.easyconn.carman.thirdapp.ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import g5.f;
import java.util.Calendar;
import java.util.List;
import net.easyconn.carman.common.utils.CarmanDialogUtil;
import net.easyconn.carman.common.view.OnItemSingleClickListener;
import net.easyconn.carman.j;
import net.easyconn.carman.thirdapp.adapter.LocalListAdapter;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes8.dex */
public class AppShowingSystemFragment extends AppShowingBaseFragment {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Handler f57579q0 = new c(this);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private OnItemSingleClickListener f57580r0 = new b();

    class a implements AbsListView.RecyclerListener {
        a() {
        }

        @Override // android.widget.AbsListView.RecyclerListener
        public void onMovedToScrapHeap(View view) {
            if (CarmanDialogUtil.g()) {
                AppShowingSystemFragment.this.f57579q0.sendMessage(AppShowingSystemFragment.this.f57579q0.obtainMessage(0));
            }
        }
    }

    class b extends OnItemSingleClickListener {
        b() {
        }

        @Override // net.easyconn.carman.common.view.OnItemSingleClickListener
        public void onItemSingleClick(AdapterView adapterView, View view, int i7, long j7) {
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            AppShowingSystemFragment appShowingSystemFragment = AppShowingSystemFragment.this;
            if (timeInMillis - appShowingSystemFragment.f57570k0 > 500) {
                appShowingSystemFragment.f57570k0 = timeInMillis;
                try {
                    Object itemAtPosition = adapterView.getItemAtPosition(i7);
                    if (itemAtPosition == null || !(itemAtPosition instanceof AppInfo)) {
                        return;
                    }
                    AppInfo appInfo = (AppInfo) itemAtPosition;
                    appInfo.setIs_landscape_srceen(1);
                    AppShowingSystemFragment.this.executeSystemAppClick(appInfo);
                } catch (Exception e7) {
                    L.e(OnItemSingleClickListener.TAG, e7);
                } catch (OutOfMemoryError e8) {
                    L.e(OnItemSingleClickListener.TAG, e8);
                }
            }
        }
    }

    static class c extends WeakReferenceHandler {
        public c(AppShowingSystemFragment appShowingSystemFragment) {
            super(appShowingSystemFragment);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AppShowingSystemFragment appShowingSystemFragment;
            int i7 = message.what;
            if (i7 == 0) {
                Message messageObtainMessage = obtainMessage(1);
                removeMessages(1);
                sendMessageDelayed(messageObtainMessage, 20L);
            } else if (i7 == 1 && (appShowingSystemFragment = (AppShowingSystemFragment) this.mWeakReferenceInstance.get()) != null) {
                appShowingSystemFragment.N();
            }
        }
    }

    private void V() {
        f fVar = this.f57575p0;
        if (fVar != null) {
            this.f57568i0 = fVar.E();
        }
        List list = this.f57568i0;
        if (list == null || list.isEmpty()) {
            X();
        } else {
            j.i().f(new AppShowingBaseFragment.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W(AppInfo appInfo) {
        AppIconCacheContainer.getInstance().removeBitmapToMemoryCache(appInfo.getPackage_name());
    }

    private void X() {
        try {
            f fVar = this.f57575p0;
            if (fVar != null) {
                fVar.L(this);
            }
        } catch (Exception unused) {
            S();
        }
    }

    private void setListener() {
        this.f57567h0.setOnItemClickListener(this.f57580r0);
        this.f57567h0.setRecyclerListener(new a());
    }

    @Override // net.easyconn.carman.thirdapp.ui.fragment.AppShowingBaseFragment
    void M() {
        f fVar = this.f57575p0;
        if (fVar != null) {
            this.f57568i0 = fVar.E();
            this.f57575p0.v(false);
        }
    }

    @Override // net.easyconn.carman.thirdapp.ui.fragment.AppShowingBaseFragment
    protected void O() {
        if (this.f57569j0 == null) {
            this.f57569j0 = new LocalListAdapter(this.f57566g0, this.f57568i0, this.f57567h0);
        }
        super.O();
    }

    @Override // f5.d
    public int getInstallActionOrder() {
        return 2;
    }

    @Override // net.easyconn.carman.thirdapp.ui.fragment.AppShowingBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        V();
        setListener();
        return viewOnCreateView;
    }

    @Override // net.easyconn.carman.thirdapp.ui.fragment.AppShowingBaseFragment, f5.d
    public void onPackageAdd(AppInfo appInfo) {
        if (appInfo == null || 1 != appInfo.getType()) {
            return;
        }
        A();
    }

    @Override // net.easyconn.carman.thirdapp.ui.fragment.AppShowingBaseFragment, f5.d
    public void onPackageRemove(final AppInfo appInfo) {
        f fVar;
        if (appInfo == null || (fVar = this.f57575p0) == null || fVar.B(appInfo.getPackage_name()) != null) {
            return;
        }
        j.i().f(new Runnable() { // from class: net.easyconn.carman.thirdapp.ui.fragment.c
            @Override // java.lang.Runnable
            public final void run() {
                AppShowingSystemFragment.W(appInfo);
            }
        });
        A();
    }
}
