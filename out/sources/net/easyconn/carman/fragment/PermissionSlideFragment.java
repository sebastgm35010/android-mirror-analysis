package net.easyconn.carman.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.List;
import l5.c;
import net.easyconn.carman.bridge.UmengBridge;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.view.DisclosurePagerView;
import net.easyconn.carman.view.LocationPermissionView;
import net.easyconn.carman.view.NoScrollViewPager;
import net.easyconn.carman.view.PrivacyView;

/* JADX INFO: loaded from: classes7.dex */
public class PermissionSlideFragment extends BaseFragment implements PrivacyView.c, LocationPermissionView.b, c {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private NoScrollViewPager f55302g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private a f55303h0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private b f55305j0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final String f55301f0 = "PermissionSlideFragment";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private List f55304i0 = new ArrayList();

    private class a extends PagerAdapter {
        public a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
            viewGroup.removeView((View) PermissionSlideFragment.this.f55304i0.get(i7));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return PermissionSlideFragment.this.f55304i0.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i7) {
            viewGroup.addView((View) PermissionSlideFragment.this.f55304i0.get(i7));
            return PermissionSlideFragment.this.f55304i0.get(i7);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    public interface b {
        void a();

        void c();

        void d();
    }

    public PermissionSlideFragment() {
    }

    private void N() {
    }

    private void initView(View view) {
        List list = this.f55304i0;
        if (list != null) {
            list.add(new PrivacyView(getActivity(), this));
            this.f55304i0.add(new DisclosurePagerView(getActivity(), this));
            this.f55304i0.add(new LocationPermissionView(getActivity(), this));
        }
        this.f55302g0 = (NoScrollViewPager) view.findViewById(R.id.vPager);
        if (this.f55303h0 == null) {
            this.f55303h0 = new a();
        }
        this.f55302g0.setAdapter(this.f55303h0);
        this.f55302g0.setScroll(false);
    }

    public void O(b bVar) {
        this.f55305j0 = bVar;
    }

    @Override // net.easyconn.carman.view.PrivacyView.c, l5.c
    public void a() {
        b bVar = this.f55305j0;
        if (bVar == null) {
            L.w("PermissionSlideFragment", "disagreeClick permissionSlideStateListener is null");
        } else {
            bVar.a();
            L.d("PermissionSlideFragment", "disagreeClick");
        }
    }

    @Override // net.easyconn.carman.view.LocationPermissionView.b
    public void c() {
        b bVar = this.f55305j0;
        if (bVar == null) {
            L.w("PermissionSlideFragment", "agreeAndEnterClick permissionSlideStateListener is null");
        } else {
            bVar.c();
            L.d("PermissionSlideFragment", "agreeAndEnterClick");
        }
    }

    @Override // net.easyconn.carman.view.LocationPermissionView.b
    public void d() {
        b bVar = this.f55305j0;
        if (bVar != null) {
            bVar.d();
        }
    }

    @Override // net.easyconn.carman.view.PrivacyView.c, l5.c
    public void e() {
        int currentItem = this.f55302g0.getCurrentItem() + 1;
        if (currentItem < this.f55303h0.getCount()) {
            this.f55302g0.setCurrentItem(currentItem, false);
            if (currentItem == 1) {
                L.d("PermissionSlideFragment", "agreeAndNextClick");
                SpUtil.put(getContext(), "is_agree_privacy_umeng", Boolean.TRUE);
                UmengBridge.getImpl().agree(getContext());
            }
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "PermissionFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_permission_slide, viewGroup, false);
        TranslucentStatusUtil.applyStatusBarPadding(viewInflate);
        initView(viewInflate);
        N();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i7, strArr, iArr);
    }

    public PermissionSlideFragment(b bVar) {
        this.f55305j0 = bVar;
    }
}
