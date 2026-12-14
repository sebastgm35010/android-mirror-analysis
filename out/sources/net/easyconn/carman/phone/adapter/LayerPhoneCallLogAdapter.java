package net.easyconn.carman.phone.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e4.c;
import e4.g;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.phone.model.CallLogUnit;

/* JADX INFO: loaded from: classes7.dex */
public class LayerPhoneCallLogAdapter extends BaseAdapter {

    @NonNull
    static String TAG = "LayerPhoneCallLogAdapter";
    private List<CallLogUnit> callLogUnits;
    private Context context;

    class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CallLogUnit f56596b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i7, CallLogUnit callLogUnit) {
            super(i7);
            this.f56596b = callLogUnit;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            g.i(LayerPhoneCallLogAdapter.this.context, this.f56596b.getName(), this.f56596b.g());
            c.a(LayerPhoneCallLogAdapter.this.context, "通话记录");
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        RelativeLayout f56598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f56599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f56600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f56601d;

        b() {
        }
    }

    public LayerPhoneCallLogAdapter(Context context, List<CallLogUnit> list) {
        this.context = context;
        this.callLogUnits = list;
    }

    private void drawDefault(@NonNull b bVar, @NonNull CallLogUnit callLogUnit) {
        if (callLogUnit.getName() != null) {
            if (TextUtils.isEmpty(callLogUnit.g()) || !(callLogUnit.getName().equals(callLogUnit.g()) || this.context.getResources().getString(R.string.unknown_number).equals(callLogUnit.getName()))) {
                bVar.f56599b.setText(callLogUnit.getName());
            } else {
                bVar.f56599b.setText(callLogUnit.g());
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.callLogUnits.size();
    }

    @Override // android.widget.Adapter
    @Nullable
    public Object getItem(int i7) {
        List<CallLogUnit> list = this.callLogUnits;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.callLogUnits.get(i7);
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
            view = LayoutInflater.from(viewGroup.getContext()).inflate(net.easyconn.carman.phone.R.layout.layer2_phone_calllog_item, viewGroup, false);
            bVar = new b();
            bVar.f56598a = (RelativeLayout) view.findViewById(net.easyconn.carman.phone.R.id.rl_calllog_bg);
            bVar.f56599b = (TextView) view.findViewById(net.easyconn.carman.phone.R.id.tv_calllog_name);
            bVar.f56600c = (TextView) view.findViewById(net.easyconn.carman.phone.R.id.tv_calllog_time);
            bVar.f56601d = (ImageView) view.findViewById(net.easyconn.carman.phone.R.id.iv_calllog_type);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f56598a.setBackground(view.getContext().getResources().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_selector_mirror_music_item));
        bVar.f56599b.setTextColor(view.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t12));
        bVar.f56600c.setTextColor(view.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t13));
        CallLogUnit callLogUnit = this.callLogUnits.get(i7);
        bVar.f56600c.setText(callLogUnit.h());
        drawDefault(bVar, callLogUnit);
        bVar.f56598a.setOnClickListener(new a(1000, callLogUnit));
        if ("2".equals(callLogUnit.i())) {
            bVar.f56601d.setBackground(view.getContext().getResources().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_tel_list_ic_callout));
        } else if ("1".equals(callLogUnit.i())) {
            bVar.f56601d.setBackground(view.getContext().getResources().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_tel_list_ic_callin));
        } else {
            bVar.f56601d.setBackground(view.getContext().getResources().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_tel_list_ic_missed));
        }
        return view;
    }
}
