package net.easyconn.server;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.easyconn.carman.common.base.n2;

/* JADX INFO: loaded from: classes8.dex */
public class WifiDirectAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f58637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f58638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f58639d;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        TextView f58640f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        TextView f58641g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        View f58642h0;

        /* JADX INFO: renamed from: net.easyconn.server.WifiDirectAdapter$a$a, reason: collision with other inner class name */
        class C0308a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ WifiDirectAdapter f58644b;

            C0308a(WifiDirectAdapter wifiDirectAdapter) {
                this.f58644b = wifiDirectAdapter;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                int adapterPosition = a.this.getAdapterPosition();
                if (adapterPosition == -1 || WifiDirectAdapter.this.f58639d == null) {
                    return;
                }
                WifiDirectAdapter.this.f58639d.onItemClick(adapterPosition);
            }
        }

        a(View view) {
            super(view);
            this.f58640f0 = (TextView) view.findViewById(R.id.tv_name);
            this.f58641g0 = (TextView) view.findViewById(R.id.tv_state);
            this.f58642h0 = view.findViewById(R.id.view_divider);
            view.setOnClickListener(new C0308a(WifiDirectAdapter.this));
        }
    }

    public interface b {
        void onItemClick(int i7);
    }

    public WifiDirectAdapter(Context context, List list) {
        this.f58637b = context;
        this.f58638c = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i7) {
        aVar.f58640f0.setText(((n2) this.f58638c.get(i7)).b());
        aVar.f58642h0.setVisibility(i7 == 0 ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new a(LayoutInflater.from(this.f58637b).inflate(R.layout.item_wifi_direct, viewGroup, false));
    }

    public void d(b bVar) {
        this.f58639d = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f58638c.size();
    }
}
