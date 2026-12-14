package net.easyconn.carman.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public class PermissionAdapter extends RecyclerView.Adapter<PermissionViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f53827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u3.f f53828c;

    public class PermissionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public TextView f53829f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public TextView f53830g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public TextView f53831h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public ImageView f53832i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public ImageView f53833j0;

        public PermissionViewHolder(View view) {
            super(view);
            this.f53829f0 = (TextView) view.findViewById(R.id.tv_title);
            this.f53830g0 = (TextView) view.findViewById(R.id.tv_des);
            this.f53831h0 = (TextView) view.findViewById(R.id.tv_status);
            this.f53832i0 = (ImageView) view.findViewById(R.id.iv_icon);
            this.f53833j0 = (ImageView) view.findViewById(R.id.iv_arrow);
            this.f53829f0.setTextColor(view.getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_main));
            TextView textView = this.f53829f0;
            textView.setTypeface(textView.getTypeface(), 1);
            this.f53830g0.setTextColor(view.getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_scend));
            this.f53831h0.setTextColor(view.getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_sp));
            this.f53833j0.setImageDrawable(view.getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_into));
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f53835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f53836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f53837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f53838d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f53839e;

        public a(int i7, String str, String str2, boolean z6, List list) {
            this.f53839e = i7;
            this.f53835a = str;
            this.f53836b = str2;
            this.f53837c = z6;
            this.f53838d = list;
        }
    }

    public PermissionAdapter(List list, u3.f fVar) {
        this.f53827b = list;
        this.f53828c = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i7, a aVar, boolean z6) {
        if (!z6) {
            aVar.f53837c = false;
            return;
        }
        u3.f fVar = this.f53828c;
        if (fVar != null) {
            fVar.a();
        }
        ((a) this.f53827b.get(i7)).f53837c = true;
        notifyItemChanged(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(final a aVar, PermissionViewHolder permissionViewHolder, final int i7, View view) {
        if (((net.easyconn.carman.permission.e) aVar.f53838d.get(0)).u() != 8 || PermissionCheck.checkPermissionGrant(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})) {
            PermissionCheck.checkPermissionsOnPhone(aVar.f53838d, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.adapter.c
                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public final void onResult(boolean z6) {
                    this.f53870b.e(i7, aVar, z6);
                }
            });
        } else {
            Toast.makeText(permissionViewHolder.itemView.getContext(), net.easyconn.carman.common.R.string.permission_location, 0).show();
        }
    }

    public void d() {
        u3.f fVar = this.f53828c;
        if (fVar != null) {
            fVar.a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final PermissionViewHolder permissionViewHolder, final int i7) {
        OutlineProvider.clipRoundRect(permissionViewHolder.itemView, net.easyconn.carman.theme.dark.R.dimen.r_2);
        final a aVar = (a) this.f53827b.get(i7);
        permissionViewHolder.f53829f0.setText(aVar.f53835a);
        permissionViewHolder.f53830g0.setText(aVar.f53836b);
        permissionViewHolder.f53832i0.setBackground(permissionViewHolder.itemView.getContext().getDrawable(aVar.f53839e));
        if (aVar.f53837c) {
            permissionViewHolder.f53831h0.setText(net.easyconn.carman.common.R.string.status_success);
            permissionViewHolder.f53831h0.setTextColor(permissionViewHolder.itemView.getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_sp));
        } else {
            permissionViewHolder.f53831h0.setText(net.easyconn.carman.common.R.string.tosetting);
            permissionViewHolder.f53831h0.setTextColor(permissionViewHolder.itemView.getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_scend));
        }
        permissionViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.adapter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53866b.f(aVar, permissionViewHolder, i7, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f53827b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public PermissionViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new PermissionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_permission, viewGroup, false));
    }
}
