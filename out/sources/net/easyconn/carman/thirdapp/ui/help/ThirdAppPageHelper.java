package net.easyconn.carman.thirdapp.ui.help;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import f5.d;
import f5.e;
import g5.f;
import g5.i;
import java.util.List;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.thirdapp.entity.AppChangeData;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.ui.help.ThirdAppPageHelper;
import net.easyconn.carman.thirdapp.ui.view.AppDisplayView;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.PageSetting;

/* JADX INFO: loaded from: classes8.dex */
public class ThirdAppPageHelper implements d, ViewPager.OnPageChangeListener, View.OnDragListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f57620b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ViewPager f57621f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private PagerAdapter f57622g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private View f57623h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private b f57624i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f57625j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private SparseArray f57626k0 = new SparseArray();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private e f57627l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f57628m0;

    class a extends PagerAdapter {
        a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return ThirdAppPageHelper.this.f57626k0.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            if (!(obj instanceof AppDisplayView)) {
                return super.getItemPosition(obj);
            }
            int iIndexOfValue = ThirdAppPageHelper.this.f57626k0.indexOfValue((AppDisplayView) obj);
            if (iIndexOfValue < 0) {
                return -2;
            }
            return iIndexOfValue;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i7) {
            RecyclerView recyclerView = (RecyclerView) ThirdAppPageHelper.this.f57626k0.get(i7);
            if (recyclerView == null) {
                return super.instantiateItem(viewGroup, i7);
            }
            viewGroup.addView(recyclerView);
            return recyclerView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    public interface b {
        void onPageChange(int i7, int i8);
    }

    public ThirdAppPageHelper(Context context, ViewPager viewPager, e eVar) {
        this.f57620b = context;
        this.f57621f0 = viewPager;
        this.f57627l0 = eVar;
    }

    private void i() {
        this.f57621f0.addOnPageChangeListener(this);
    }

    private void j() {
        List listY = f.D().y();
        AppDisplayView appDisplayView = null;
        for (int i7 = 0; i7 < Math.min(listY.size(), (5 - PageSetting.T_BEGIN) * 4); i7++) {
            if (i7 % 4 == 0) {
                appDisplayView = new AppDisplayView(this.f57620b, this);
                this.f57626k0.put(i7 / 4, appDisplayView);
            }
            appDisplayView.i((AppInfo) listY.get(i7));
        }
    }

    private void k() {
        a aVar = new a();
        this.f57622g0 = aVar;
        this.f57621f0.setAdapter(aVar);
        for (int i7 = 0; i7 < this.f57626k0.size(); i7++) {
            ((AppDisplayView) this.f57626k0.valueAt(i7)).l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(AppInfo appInfo) {
        k5.f.o((BaseActivity) this.f57620b, appInfo.getPackage_name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(AppInfo appInfo) {
        appInfo.setIs_landscape_srceen(1);
        i.a().c(appInfo, 1);
    }

    private void p() {
        b bVar = this.f57624i0;
        if (bVar != null) {
            int size = this.f57626k0.size();
            int i7 = PageSetting.T_BEGIN;
            bVar.onPageChange(size + i7, this.f57625j0 + i7);
        }
    }

    private void u(int i7, int i8) {
        int iMin = Math.min(i7, i8);
        int iMax = Math.max(i7, i8);
        List listY = f.D().y();
        while (iMin <= Math.min(iMax, ((5 - PageSetting.T_BEGIN) * 4) - 1)) {
            int i9 = iMin / 4;
            AppDisplayView appDisplayView = (AppDisplayView) this.f57626k0.get(i9);
            AppInfo appInfo = (iMin >= listY.size() || iMin < 0) ? null : (AppInfo) listY.get(iMin);
            if (appDisplayView == null) {
                if (appInfo != null) {
                    AppDisplayView appDisplayView2 = new AppDisplayView(this.f57620b, this);
                    appDisplayView2.i(appInfo);
                    this.f57626k0.put(i9, appDisplayView2);
                    p();
                }
            } else if (appInfo != null) {
                appDisplayView.i(appInfo);
            } else {
                appDisplayView.o(iMin);
                if (iMin % 4 == 0) {
                    this.f57626k0.remove(i9);
                    p();
                }
            }
            iMin++;
        }
    }

    private void v(int i7, int i8) {
        int i9 = i8 / 4;
        for (int i10 = i7 / 4; i10 <= i9; i10++) {
            AppDisplayView appDisplayView = (AppDisplayView) this.f57626k0.get(i10);
            if (appDisplayView != null) {
                appDisplayView.m();
            }
        }
    }

    public void e(int i7) {
        AppChangeData appChangeData = new AppChangeData();
        appChangeData.setChangeType(i7);
        for (int i8 = 0; i8 < this.f57626k0.size(); i8++) {
            ((AppDisplayView) this.f57626k0.get(i8)).n(appChangeData);
        }
    }

    public int f() {
        return this.f57625j0;
    }

    public void g(View view) {
        this.f57623h0 = view;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // f5.d
    public int getInstallActionOrder() {
        return 2;
    }

    public void h() {
        j();
        k();
        i();
    }

    public void o(int i7, int i8) {
        u(i7, i8);
        v(i7, i8);
        e(0);
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        int i7;
        if (dragEvent.getAction() == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (dragEvent.getX() < this.f57621f0.getWidth() * 0.15f && (i7 = this.f57625j0) > 0 && jCurrentTimeMillis - this.f57628m0 > 1000) {
                this.f57621f0.setCurrentItem(i7 - 1, true);
                this.f57628m0 = jCurrentTimeMillis;
            } else if (dragEvent.getX() > ((double) this.f57621f0.getWidth()) * 0.85d && this.f57625j0 < this.f57626k0.size() - 1 && System.currentTimeMillis() - this.f57628m0 > 1000) {
                this.f57621f0.setCurrentItem(this.f57625j0 + 1, true);
                this.f57628m0 = jCurrentTimeMillis;
            }
        } else if (3 == dragEvent.getAction()) {
            f.b bVarC = f.D().C();
            if (bVarC != null && bVarC.b()) {
                x();
                bVarC.d(false);
                bVarC.f(false);
                e(0);
            }
            return true;
        }
        return false;
    }

    @Override // f5.d
    public void onPackageAdd(AppInfo appInfo) {
        f fVarD = f.D();
        if (appInfo == null) {
            return;
        }
        int position = appInfo.getPosition();
        int size = fVarD.y().size() - 1;
        u(position, size);
        v(position, size);
        PagerAdapter pagerAdapter = this.f57622g0;
        if (pagerAdapter != null) {
            pagerAdapter.notifyDataSetChanged();
        }
    }

    @Override // f5.d
    public void onPackageRemove(AppInfo appInfo) {
        if (appInfo == null) {
            return;
        }
        int position = appInfo.getPosition();
        int size = f.D().y().size();
        u(position, size);
        v(position, size);
        PagerAdapter pagerAdapter = this.f57622g0;
        if (pagerAdapter != null) {
            pagerAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i7) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i7, float f7, int i8) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i7) {
        this.f57625j0 = i7;
        p();
    }

    public void q(int i7) {
        int size = f.D().y().size();
        u(i7, size);
        v(i7, size);
        PagerAdapter pagerAdapter = this.f57622g0;
        if (pagerAdapter != null) {
            pagerAdapter.notifyDataSetChanged();
        }
    }

    public void r(int i7) {
        int size = f.D().y().size() - 1;
        u(i7, size);
        v(i7, size);
        PagerAdapter pagerAdapter = this.f57622g0;
        if (pagerAdapter != null) {
            pagerAdapter.notifyDataSetChanged();
        }
    }

    public void s(int i7, final AppInfo appInfo) {
        if (appInfo == null || appInfo.getPackage_name().isEmpty()) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: i5.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f47961b.l(appInfo);
            }
        };
        OpenAndSafeDriveAppState.getInstance().openSafe((Activity) this.f57620b, new Runnable() { // from class: i5.b
            @Override // java.lang.Runnable
            public final void run() {
                ThirdAppPageHelper.m();
            }
        }, runnable, new Runnable() { // from class: i5.c
            @Override // java.lang.Runnable
            public final void run() {
                ThirdAppPageHelper.n(appInfo);
            }
        });
    }

    public void t(int i7) {
        e eVar = this.f57627l0;
        if (eVar != null) {
            eVar.b(i7);
        }
    }

    public void w(b bVar) {
        this.f57624i0 = bVar;
    }

    public void x() {
        View view = this.f57623h0;
        if (view != null) {
            view.setVisibility(0);
            this.f57623h0 = null;
        }
    }
}
