package net.easyconn.carman.phone.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import net.easyconn.carman.phone.R;
import net.easyconn.carman.phone.model.CustomContact;

/* JADX INFO: loaded from: classes7.dex */
public class LayerVipContactAdapter extends BaseAdapter {

    @NonNull
    static String TAG = "LayerVipContactAdapter";
    private Context context;
    private List<CustomContact> mapList;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f56608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f56609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f56610c;

        private b() {
        }
    }

    public LayerVipContactAdapter(Context context, List<CustomContact> list) {
        this.mapList = list;
        this.context = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mapList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    @Nullable
    public View getView(int i7, @Nullable View view, @NonNull ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layer2_phone_contact_item, viewGroup, false);
            bVar = new b();
            bVar.f56608a = view.findViewById(R.id.rl_contact_bg);
            bVar.f56609b = (TextView) view.findViewById(R.id.tv_contact_name);
            bVar.f56610c = (TextView) view.findViewById(R.id.tv_contact_number);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f56608a.setBackground(view.getContext().getResources().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_selector_mirror_music_item));
        bVar.f56609b.setTextColor(view.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t12));
        bVar.f56610c.setTextColor(view.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t12));
        CustomContact customContact = this.mapList.get(i7);
        bVar.f56609b.setText(customContact.getName());
        bVar.f56610c.setText(customContact.l());
        return view;
    }

    @Override // android.widget.Adapter
    public CustomContact getItem(int i7) {
        return this.mapList.get(i7);
    }
}
