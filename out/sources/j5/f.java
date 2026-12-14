package j5;

import android.view.View;
import android.view.ViewTreeObserver;
import g5.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.thirdapp.R;
import net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class f extends c implements j5.b {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private View f48572o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private List f48573p0 = new ArrayList();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private List f48574q0 = new ArrayList();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private n f48575r0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            f.this.f48572o0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            f fVar = f.this;
            fVar.y(fVar.f48572o0.getMeasuredWidth(), f.this.f48572o0.getMeasuredHeight());
            f fVar2 = f.this;
            fVar2.f48575r0 = new n(fVar2, fVar2.getContext());
            if (f.this.getArguments() != null) {
                f.this.f48575r0.a(f.this.getArguments());
            }
        }
    }

    private List E() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f48573p0.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : (List) it.next()) {
                int is_landscape_srceen = c0227a.f48547b.getIs_landscape_srceen();
                int i7 = c0227a.f48551f;
                if (is_landscape_srceen != i7) {
                    c0227a.f48547b.setIs_landscape_srceen(i7);
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    private void G() {
        this.f48572o0.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // j5.c, net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "MirrorSetAppOrientationLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_mirror_set_app_orientaion_new;
    }

    @Override // j5.b
    public void o(List list) {
        if (list.size() <= 0) {
            L.w(TAG(), "onLoadAppInfoList() appInfoList empty");
            return;
        }
        List listW = w(list);
        this.f48573p0 = listW;
        this.f48553b.setAdapter(new ThirdAppPagerAdapter(listW, new b()));
        this.f48554f0.createIndicators(this.f48561m0, 0);
        z(this.f48561m0);
    }

    @Override // j5.c, net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f48572o0 = view;
        G();
    }

    @Override // j5.c, net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        n nVar = this.f48575r0;
        if (nVar != null) {
            nVar.b();
        }
        n nVar2 = this.f48575r0;
        if (nVar2 != null) {
            nVar2.c(E());
        }
    }

    class b implements ThirdAppPagerAdapter.a {
        b() {
        }

        @Override // net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter.a
        public int a() {
            return f.this.f48558j0;
        }

        @Override // net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter.a
        public int b() {
            return f.this.f48557i0;
        }

        @Override // net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter.a
        public boolean c() {
            return false;
        }

        @Override // net.easyconn.carman.thirdapp.adapter.ThirdAppPagerAdapter.a
        public void d(boolean z6) {
        }
    }

    @Override // j5.b
    public void onPackageAdd(AppInfo appInfo) {
    }

    @Override // j5.b
    public void onPackageRemove(AppInfo appInfo) {
    }
}
