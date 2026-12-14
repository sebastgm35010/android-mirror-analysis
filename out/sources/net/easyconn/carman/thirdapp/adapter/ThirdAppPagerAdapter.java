package net.easyconn.carman.thirdapp.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.easyconn.carman.thirdapp.ui.view.AdapterPageView;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class ThirdAppPagerAdapter extends RecyclerView.Adapter<ViewHoder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f57509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f57510c;

    public static class ViewHoder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final AdapterPageView f57511f0;

        public ViewHoder(AdapterPageView adapterPageView) {
            super(adapterPageView);
            this.f57511f0 = adapterPageView;
        }
    }

    public interface a {
        int a();

        int b();

        boolean c();

        void d(boolean z6);
    }

    public ThirdAppPagerAdapter(List list, a aVar) {
        this.f57509b = list;
        this.f57510c = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHoder viewHoder, int i7) {
        L.d("ThirdAppPagerAdapter", "onBindViewHolder: " + i7);
        viewHoder.f57511f0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewHoder.f57511f0.setMode(1);
        viewHoder.f57511f0.i(this.f57510c.b(), this.f57510c.a());
        viewHoder.f57511f0.setAdapter(new ThirdAppPagerSubAdapter((List) this.f57509b.get(i7), this.f57510c));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ViewHoder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        AdapterPageView adapterPageView = new AdapterPageView(viewGroup.getContext());
        adapterPageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new ViewHoder(adapterPageView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f57509b.size();
    }
}
