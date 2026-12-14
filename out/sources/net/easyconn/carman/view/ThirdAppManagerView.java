package net.easyconn.carman.view;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.easyconn.carman.adapter.ManagerAppPagerAdapter;
import net.easyconn.carman.common.view.PalaceGridIndicatorView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class ThirdAppManagerView extends ConstraintLayout implements j5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ManagerAppView f58104b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final PalaceGridIndicatorView f58105f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private m5.e f58106g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final List f58107h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final List f58108i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Handler f58109j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final ViewPager2.OnPageChangeCallback f58110k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final g5.m f58111l0;

    class a extends ViewPager2.OnPageChangeCallback {
        a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i7) {
            ThirdAppManagerView.this.f58105f0.onPageSelected(i7);
        }
    }

    public ThirdAppManagerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @NonNull
    private ArrayList<AppInfo> getAddAppInfoList() {
        Boolean bool;
        ArrayList<AppInfo> arrayList = new ArrayList<>();
        Iterator it = this.f58108i0.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : (List) it.next()) {
                if (!c0227a.f48548c && (bool = c0227a.f48549d) != null && bool.booleanValue()) {
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    @NonNull
    private List<AppInfo> getRemoveAppInfoList() {
        Boolean bool;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f58108i0.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : (List) it.next()) {
                if (c0227a.f48548c && (bool = c0227a.f48549d) != null && !bool.booleanValue()) {
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    @NonNull
    private ArrayList<AppInfo> getSetOrientationAppInfoList() {
        ArrayList<AppInfo> arrayList = new ArrayList<>();
        Iterator it = this.f58108i0.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : (List) it.next()) {
                Boolean bool = c0227a.f48549d;
                if (bool == null && c0227a.f48548c) {
                    arrayList.add(c0227a.f48547b);
                } else if (bool != null && bool.booleanValue()) {
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        m5.e eVarP = this.f58104b.p();
        m5.e eVar = this.f58106g0;
        if (eVarP != eVar) {
            L.d("ThirdAppManagerView", String.format("onSizeChanged() pageInfo:%s, mPageInfo:%s", eVarP, eVar));
            this.f58106g0 = eVarP;
            r();
        }
    }

    private void r() {
        m5.e eVar;
        L.d("ThirdAppManagerView", String.format("notifyPage() appInfoList:%s, mPageInfo:%s", Integer.valueOf(this.f58107h0.size()), this.f58106g0));
        if (this.f58107h0.size() <= 0 || (eVar = this.f58106g0) == null) {
            return;
        }
        List listQ = this.f58104b.q(this.f58107h0, eVar.f53561a, eVar.f53562b);
        L.d("ThirdAppManagerView", String.format("notifyPage() pageList:%s", Integer.valueOf(listQ.size())));
        this.f58108i0.clear();
        this.f58108i0.addAll(listQ);
        this.f58105f0.createIndicators(this.f58108i0.size(), this.f58104b.getCurrentItem());
        this.f58104b.setAdapter(new ManagerAppPagerAdapter(this.f58108i0, this.f58106g0));
    }

    @Override // j5.a
    public void i(List list) {
        L.d("ThirdAppManagerView", String.format("onLoadAppInfoList() appInfoList:%s", Integer.valueOf(list.size())));
        this.f58107h0.clear();
        this.f58107h0.addAll(list);
        r();
    }

    public void onDestroy() {
        this.f58104b.r(this.f58110k0);
        this.f58111l0.h();
        this.f58111l0.i(getAddAppInfoList(), getRemoveAppInfoList());
    }

    @Override // j5.a
    public void onPackageAdd(AppInfo appInfo) {
        this.f58111l0.f();
    }

    @Override // j5.a
    public void onPackageRemove(AppInfo appInfo) {
        this.f58111l0.f();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f58109j0.removeCallbacksAndMessages(null);
        this.f58109j0.postDelayed(new Runnable() { // from class: net.easyconn.carman.view.t1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58382b.q();
            }
        }, 60L);
    }

    public void setOrientationSwitchVisible(int i7) {
        if (i7 != 0 || (getContext() instanceof Activity) || net.easyconn.carman.common.base.z1.A().p()) {
            return;
        }
        this.f58107h0.add(0, new j5.a.C0227a(2));
        r();
    }

    public ThirdAppManagerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f58107h0 = new ArrayList();
        this.f58108i0 = new ArrayList();
        this.f58109j0 = new Handler(Looper.getMainLooper());
        View.inflate(context, R.layout.view_third_app_manager, this);
        final ManagerAppView managerAppView = (ManagerAppView) findViewById(R.id.manager_app_layout);
        this.f58104b = managerAppView;
        PalaceGridIndicatorView palaceGridIndicatorView = (PalaceGridIndicatorView) findViewById(R.id.indicator_view);
        this.f58105f0 = palaceGridIndicatorView;
        Objects.requireNonNull(managerAppView);
        palaceGridIndicatorView.setOnSelectedIndexChanged(new PalaceGridIndicatorView.a() { // from class: net.easyconn.carman.view.s1
        });
        a aVar = new a();
        this.f58110k0 = aVar;
        managerAppView.o(aVar);
        g5.m mVar = new g5.m(this, context);
        this.f58111l0 = mVar;
        mVar.f();
        mVar.g();
    }
}
