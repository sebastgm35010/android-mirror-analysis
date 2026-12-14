package net.easyconn.carman.phone.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PhonePageAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f56619g0 = "PhonePageAdapter";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private List f56620f0;

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
        L.i(f56619g0, "destroyItem=" + i7);
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f56620f0.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i7) {
        L.i(f56619g0, "instantiateItem=" + i7);
        viewGroup.addView((View) this.f56620f0.get(i7), 0);
        return this.f56620f0.get(i7);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
