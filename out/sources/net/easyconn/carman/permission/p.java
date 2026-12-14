package net.easyconn.carman.permission;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
class p extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f56449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56450c = -1;

    static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final TextView f56451f0;

        a(View view) {
            super(view);
            this.f56451f0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_content);
        }
    }

    p(ArrayList arrayList) {
        this.f56449b = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i7) {
        aVar.f56451f0.setText(((e) this.f56449b.get(i7)).o());
        aVar.f56451f0.setTextColor(net.easyconn.carman.common.base.x.a().getColorStateList(net.easyconn.carman.common.R.color.selector_item_checking_permission_text));
        aVar.f56451f0.setBackgroundResource(net.easyconn.carman.ec.R.drawable.selector_item_checking_permission_bg);
        L.d("MirrorCheckPermissionAdapter", " refreshItem highLightPosition: " + this.f56450c + ", position = " + i7);
        aVar.f56451f0.setEnabled(i7 == this.f56450c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(net.easyconn.carman.ec.R.layout.mirror_item_checking_permission, viewGroup, false));
    }

    public void c(int i7) {
        this.f56450c = i7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f56449b.size();
    }
}
