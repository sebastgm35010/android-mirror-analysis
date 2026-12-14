package net.easyconn.carman.phone.adapter;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import e4.g;
import java.util.List;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.phone.R;
import net.easyconn.carman.phone.model.CallLogUnit;
import net.easyconn.carman.utils.CircleDrawable;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PhoneCallLogAdapter extends BaseAdapter {
    private static final String TAG = "PhoneCallLogAdapter";
    private List<CallLogUnit> callLogUnits;
    private Context context;

    class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CallLogUnit f56611b;

        a(CallLogUnit callLogUnit) {
            this.f56611b = callLogUnit;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            g.i(PhoneCallLogAdapter.this.context, this.f56611b.getName(), this.f56611b.g());
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        LinearLayout f56613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LinearLayout f56614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f56615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f56616d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f56617e;

        b() {
        }
    }

    public PhoneCallLogAdapter(Context context, List<CallLogUnit> list) {
        this.context = context;
        this.callLogUnits = list;
    }

    private void drawDefault(b bVar, CallLogUnit callLogUnit) {
        bVar.f56614b.setBackgroundResource(R.drawable.first_name_shape);
        if (TextUtils.isEmpty(callLogUnit.g()) || !(callLogUnit.getName().equals(callLogUnit.g()) || this.context.getResources().getString(net.easyconn.carman.common.R.string.unknown_number).equals(callLogUnit.getName()))) {
            bVar.f56616d.setText(callLogUnit.getName());
            bVar.f56615c.setText(callLogUnit.getName().substring(0, 1));
        } else {
            bVar.f56616d.setText(callLogUnit.g());
            bVar.f56615c.setText(callLogUnit.g().substring(0, 1));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.callLogUnits.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        return Integer.valueOf(i7);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.listitem_phone_calllog_item, viewGroup, false);
            bVar = new b();
            bVar.f56613a = (LinearLayout) view.findViewById(R.id.ll_calllog_bg);
            bVar.f56615c = (TextView) view.findViewById(R.id.tv_calllog_avtor);
            bVar.f56616d = (TextView) view.findViewById(R.id.tv_calllog_name);
            bVar.f56617e = (TextView) view.findViewById(R.id.tv_calllog_time);
            bVar.f56614b = (LinearLayout) view.findViewById(R.id.ll_calllog_avtor_bg);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        CallLogUnit callLogUnit = this.callLogUnits.get(i7);
        bVar.f56617e.setText(callLogUnit.h());
        String strF = callLogUnit.f();
        if (TextUtils.isEmpty(strF)) {
            drawDefault(bVar, callLogUnit);
        } else {
            try {
                bVar.f56614b.setBackground(new CircleDrawable(BitmapFactory.decodeStream(this.context.getContentResolver().openInputStream(Uri.parse(strF))), 0, 0.0f));
                bVar.f56615c.setVisibility(8);
            } catch (Exception e7) {
                L.e(TAG, e7);
                drawDefault(bVar, callLogUnit);
            }
        }
        bVar.f56613a.setOnClickListener(new a(callLogUnit));
        return view;
    }
}
