package net.easyconn.carman.phone.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e4.c;
import e4.g;
import e4.j;
import java.util.List;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.phone.R;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public class LayerPhoneContactAdapter extends BaseAdapter {
    private Context context;
    private boolean isSearch;
    private List<CustomContact> mapList;

    class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CustomContact f56603b;

        a(CustomContact customContact) {
            this.f56603b = customContact;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(CustomContact customContact, boolean z6) {
            if (z6 && z6) {
                c.a(LayerPhoneContactAdapter.this.context, "通讯录");
                g.i(LayerPhoneContactAdapter.this.context, customContact.getName(), customContact.l());
            }
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            final CustomContact customContact = this.f56603b;
            PermissionCheck.startCheckPermission(5, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.phone.adapter.a
                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public final void onResult(boolean z6) {
                    this.f56626b.b(customContact, z6);
                }
            });
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f56605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f56606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f56607c;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public LayerPhoneContactAdapter(Context context, List<CustomContact> list, boolean z6) {
        this.mapList = list;
        this.context = context;
        this.isSearch = z6;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mapList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    @Nullable
    public View getView(int i7, @Nullable View view, @NonNull ViewGroup viewGroup) {
        b bVar;
        Object[] objArr = 0;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layer2_phone_contact_item, viewGroup, false);
            bVar = new b(objArr == true ? 1 : 0);
            bVar.f56605a = view.findViewById(R.id.rl_contact_bg);
            bVar.f56606b = (TextView) view.findViewById(R.id.tv_contact_name);
            bVar.f56607c = (TextView) view.findViewById(R.id.tv_contact_number);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f56605a.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.theme_phone_dial_number);
        bVar.f56606b.setTextColor(view.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.C_Text_Main));
        bVar.f56607c.setTextColor(view.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.C_Text_Main));
        CustomContact customContact = this.mapList.get(i7);
        bVar.f56605a.setOnClickListener(new a(customContact));
        bVar.f56606b.setText(customContact.getName());
        bVar.f56607c.setText(customContact.l());
        if (this.isSearch) {
            String string = customContact.p() != null ? customContact.p().toString() : null;
            if (string != null && !"".equals(string.trim())) {
                j.c(bVar.f56607c, string, customContact.r(), customContact.q());
            }
        }
        return view;
    }

    @Override // android.widget.Adapter
    @Nullable
    public CustomContact getItem(int i7) {
        if (this.mapList.size() > i7) {
            return this.mapList.get(i7);
        }
        return null;
    }
}
