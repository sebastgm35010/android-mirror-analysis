package net.easyconn.carman.hud.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import net.easyconn.carman.hud.R;

/* JADX INFO: loaded from: classes7.dex */
public class VANCardAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f55497f = {"info_capacity", "info_battery_voltage", "info_mileage_retain", "info_mileage_maintain", "info_temperature_water", "info_temperature_oil", "info_tyre_pressure", "info_tyre_temperature", "warn_oil", "warn_battery", "warn_engine", "warn_tyre", "warn_capacity", "warn_temperature", "warn_abs", "warn_break", "warn_tyre_battery"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f55498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f55499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f55500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f55501e;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f55502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f55503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f55504c;

        public a(String str) {
            this(str, "");
        }

        public a(String str, String str2) {
            this.f55502a = str;
            Integer numValueOf = Integer.valueOf(str.indexOf("warn_") == 0 ? 1 : 0);
            this.f55504c = numValueOf;
            this.f55503b = numValueOf.intValue() == 1 ? "" : str2;
        }
    }

    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        ImageView f55505f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        TextView f55506g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        TextView f55507h0;

        public b(View view) {
            super(view);
            this.f55505f0 = (ImageView) view.findViewById(R.id.iv_icon);
            this.f55506g0 = (TextView) view.findViewById(R.id.tv_title);
            this.f55507h0 = (TextView) view.findViewById(R.id.tv_info);
        }
    }

    public VANCardAdapter(Context context, List list) {
        this.f55501e = context;
        this.f55500d = list;
        a();
    }

    private void a() {
        this.f55498b = new HashMap();
        this.f55499c = new HashMap();
        String packageName = this.f55501e.getPackageName();
        Resources resources = this.f55501e.getResources();
        for (String str : f55497f) {
            int identifier = resources.getIdentifier("van_title_" + str, TypedValues.Custom.S_STRING, packageName);
            if (identifier != 0) {
                this.f55498b.put(str, this.f55501e.getString(identifier));
            }
            int identifier2 = resources.getIdentifier("van_icon_" + str, "drawable", packageName);
            if (identifier2 != 0) {
                this.f55499c.put(str, this.f55501e.getDrawable(identifier2));
            }
        }
        this.f55500d.add(new a("info_capacity"));
        this.f55500d.add(new a("info_battery_voltage"));
        this.f55500d.add(new a("info_mileage_retain"));
        this.f55500d.add(new a("info_temperature_water"));
        this.f55500d.add(new a("info_temperature_oil"));
        this.f55500d.add(new a("info_tyre_pressure"));
        this.f55500d.add(new a("info_tyre_temperature"));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i7) {
        a aVar = (a) this.f55500d.get(i7);
        bVar.f55506g0.setText(this.f55498b.containsKey(aVar.f55502a) ? (CharSequence) this.f55498b.get(aVar.f55502a) : "");
        bVar.f55507h0.setText(aVar.f55503b);
        if (this.f55499c.containsKey(aVar.f55502a)) {
            bVar.f55505f0.setImageDrawable((Drawable) this.f55499c.get(aVar.f55502a));
        }
        if (aVar.f55504c.intValue() > 0) {
            bVar.f55506g0.setTextColor(this.f55501e.getColor(net.easyconn.carman.theme.dark.R.color.white));
            bVar.f55507h0.setTextColor(this.f55501e.getColor(net.easyconn.carman.theme.dark.R.color.white));
        } else {
            bVar.f55506g0.setTextColor(this.f55501e.getColor(net.easyconn.carman.theme.dark.R.color.color_333));
            bVar.f55507h0.setTextColor(this.f55501e.getColor(net.easyconn.carman.theme.dark.R.color.color_666));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new b(LayoutInflater.from(this.f55501e).inflate(i7 == 1 ? R.layout.item_van_warn : R.layout.item_van_info, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f55500d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i7) {
        return ((a) this.f55500d.get(i7)).f55502a.indexOf("warn_") == 0 ? 1 : 0;
    }
}
