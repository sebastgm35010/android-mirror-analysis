package j5;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import g5.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.LayerLargeButtonTitleView;
import net.easyconn.carman.common.base.mirror.b0;
import net.easyconn.carman.common.base.mirror.h;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes8.dex */
public class e extends c implements j5.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private LayerLargeButtonTitleView f48565o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ConstraintLayout f48566p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private m f48567q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final List f48568r0 = new ArrayList();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private List f48569s0 = new ArrayList();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            e.this.f48566p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            e eVar = e.this;
            eVar.y(eVar.f48566p0.getMeasuredWidth(), e.this.f48566p0.getMeasuredHeight());
            e eVar2 = e.this;
            eVar2.f48567q0 = new m(eVar2, eVar2.getContext());
            e.this.f48567q0.f();
            e.this.f48567q0.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList I() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f48569s0.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : (List) it.next()) {
                if (!c0227a.f48548c && c0227a.f48549d.booleanValue()) {
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    private ArrayList J() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f48569s0.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : (List) it.next()) {
                if (c0227a.f48549d.booleanValue()) {
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List K() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f48569s0.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : (List) it.next()) {
                if (c0227a.f48548c && !c0227a.f48549d.booleanValue()) {
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    private void L(ArrayList arrayList) {
        L.d(TAG(), "cacheAppInfo = " + arrayList);
        Iterator it = this.f48569s0.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : (List) it.next()) {
                boolean zContains = arrayList.contains(c0227a.f48547b);
                c0227a.f48548c = zContains;
                c0227a.f48549d = Boolean.valueOf(zContains);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (this.f48567q0 != null) {
            ArrayList<? extends Parcelable> arrayListJ = J();
            if (arrayListJ.isEmpty()) {
                v.e(R.string.not_has_set_orientation_app_list);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("addedApp", arrayListJ);
            h.f().b(new f(), bundle);
            m mVar = this.f48567q0;
            if (mVar != null) {
                mVar.i(I(), K());
                L(arrayListJ);
            }
        }
    }

    @Override // j5.c, net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "MirrorManagerAppNewLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.thirdapp.R.layout.layer_mirror_manage_app_new;
    }

    @Override // j5.a
    public void i(List list) {
        if (list.isEmpty()) {
            L.w(TAG(), "onLoadAppInfoList() appInfoList empty");
            return;
        }
        this.f48569s0 = w(list);
        this.f48553b.setOffscreenPageLimit(3);
        this.f48553b.setAdapter(new ThirdAppPagerAdapter(this.f48569s0, new b()));
        this.f48554f0.createIndicators(this.f48561m0, 0);
        z(this.f48561m0);
    }

    @Override // j5.c, net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f48565o0 = (LayerLargeButtonTitleView) view.findViewById(net.easyconn.carman.thirdapp.R.id.title_view);
        this.f48566p0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.thirdapp.R.id.cl_root);
        this.f48565o0.setButtonVisibility(OverSeaHelper.isForceLandscape(getContext()) ? 0 : 8);
        this.f48565o0.setOnButtonClickListener(new b0() { // from class: j5.d
            @Override // net.easyconn.carman.common.base.mirror.b0
            public final void onActionClick(View view2) {
                this.f48564a.lambda$onCreate$0(view2);
            }
        });
        this.f48566p0.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // j5.c, net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        m mVar = this.f48567q0;
        if (mVar != null) {
            mVar.h();
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO == null) {
            L.d(TAG(), "top activity is null");
            return;
        }
        if (activityO.isFinishing() || activityO.isDestroyed()) {
            L.d(TAG(), "activity is finished");
            return;
        }
        m mVar2 = this.f48567q0;
        if (mVar2 != null) {
            mVar2.i(I(), K());
        }
    }

    @Override // j5.a
    public void onPackageAdd(AppInfo appInfo) {
        m mVar = this.f48567q0;
        if (mVar != null) {
            mVar.f();
        }
    }

    @Override // j5.a
    public void onPackageRemove(AppInfo appInfo) {
        m mVar = this.f48567q0;
        if (mVar != null) {
            mVar.f();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
    }

    class b implements ThirdAppPagerAdapter.a {
        b() {
        }

        @Override // net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter.a
        public int a() {
            return e.this.f48558j0;
        }

        @Override // net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter.a
        public int b() {
            return e.this.f48557i0;
        }

        @Override // net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter.a
        public boolean c() {
            if (e.this.f48567q0 == null || e.this.f48567q0.c(e.this.I(), e.this.K()) < 50) {
                return false;
            }
            v.e(R.string.app_max_add_hint);
            return true;
        }

        @Override // net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter.a
        public void d(boolean z6) {
        }
    }
}
