package net.easyconn.carman.thirdapp.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;
import net.easyconn.carman.thirdapp.R;

/* JADX INFO: loaded from: classes8.dex */
public class AppListViewPagerAdapter extends FragmentPagerAdapter {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    List f57505f0;

    public AppListViewPagerAdapter(FragmentManager fragmentManager, List list) {
        super(fragmentManager);
        this.f57505f0 = list;
    }

    public static String makeFragmentName(int i7, long j7) {
        return "android:switcher:" + i7 + ":" + j7;
    }

    public String c(int i7) {
        return makeFragmentName(R.id.vp_app_showing, i7);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f57505f0.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i7) {
        return (Fragment) this.f57505f0.get(i7);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return super.getItemPosition(obj);
    }
}
