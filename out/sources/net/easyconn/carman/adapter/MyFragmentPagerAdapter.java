package net.easyconn.carman.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.fragment.AggregationPageFragment;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MyFragmentPagerAdapter extends FragmentPagerAdapter {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f53822j0 = "MyFragmentPagerAdapter";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private List f53823f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ArrayList f53824g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    FragmentManager f53825h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Fragment f53826i0;

    public MyFragmentPagerAdapter(FragmentManager fragmentManager, List list) {
        super(fragmentManager);
        this.f53823f0 = list;
        this.f53825h0 = fragmentManager;
        if (this.f53824g0 == null) {
            this.f53824g0 = new ArrayList();
        }
    }

    public static String makeFragmentName(int i7, long j7) {
        return "android:switcher:" + i7 + ":" + j7;
    }

    public AggregationPageFragment a() {
        return (AggregationPageFragment) this.f53823f0.get(0);
    }

    public Fragment b() {
        return this.f53826i0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f53823f0.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i7) {
        return (Fragment) this.f53823f0.get(i7);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i7) {
        String strMakeFragmentName = makeFragmentName(viewGroup.getId(), i7);
        this.f53824g0.add(strMakeFragmentName);
        L.p(f53822j0, "fragmentTag = " + strMakeFragmentName);
        return super.instantiateItem(viewGroup, i7);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void notifyDataSetChanged() {
        try {
            super.notifyDataSetChanged();
        } catch (Exception e7) {
            L.e(f53822j0, e7);
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i7, Object obj) {
        this.f53826i0 = (Fragment) obj;
        super.setPrimaryItem(viewGroup, i7, obj);
    }
}
