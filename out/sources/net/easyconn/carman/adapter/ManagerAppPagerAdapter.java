package net.easyconn.carman.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.easyconn.carman.view.GridPageView;

/* JADX INFO: loaded from: classes7.dex */
public class ManagerAppPagerAdapter extends RecyclerView.Adapter<ViewHoder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f53809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m5.e f53810c;

    public static class ViewHoder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final GridPageView f53811f0;

        public ViewHoder(GridPageView gridPageView) {
            super(gridPageView);
            this.f53811f0 = gridPageView;
        }
    }

    public ManagerAppPagerAdapter(List list, m5.e eVar) {
        this.f53809b = list;
        this.f53810c = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHoder viewHoder, int i7) {
        List list = (List) this.f53809b.get(i7);
        m5.e eVar = this.f53810c;
        if (eVar != null) {
            viewHoder.f53811f0.g(eVar.f53561a, eVar.f53562b, eVar.f53563c, eVar.f53564d);
        }
        viewHoder.f53811f0.setAdapter(new ManagerAppPagerItemAdapter(list, this.f53809b));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ViewHoder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        GridPageView gridPageView = new GridPageView(viewGroup.getContext());
        gridPageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new ViewHoder(gridPageView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f53809b.size();
    }
}
