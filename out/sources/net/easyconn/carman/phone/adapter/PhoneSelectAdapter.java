package net.easyconn.carman.phone.adapter;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.util.List;
import net.easyconn.carman.phone.R;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.utils.CircleDrawable;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PhoneSelectAdapter extends BaseAdapter {
    private static final String TAG = "PhoneSelectAdapter";
    private Context context;
    private String mKeywords = "";
    private List<CustomContact> mapList;

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        LinearLayout f56621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f56622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f56623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f56624d;

        private b() {
        }
    }

    public PhoneSelectAdapter(Context context, List<CustomContact> list) {
        this.mapList = list;
        this.context = context;
    }

    private void drawDefault(b bVar, CustomContact customContact) {
        bVar.f56622b.setVisibility(0);
        bVar.f56621a.setBackgroundResource(R.drawable.first_name_shape);
        bVar.f56622b.setText(customContact.getName().substring(0, 1));
    }

    private void highLightText(TextView textView, String str, String str2) {
        if (str.contains(str2)) {
            str = str.replaceFirst(str2, "<font color=#1da2fe >" + str2 + "</font>");
        }
        textView.setText(Html.fromHtml(str));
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
    public View getView(int i7, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.listitem_phone_select_contact_item, viewGroup, false);
            bVar = new b();
            bVar.f56623c = (TextView) view.findViewById(R.id.tv_psci_name);
            bVar.f56624d = (TextView) view.findViewById(R.id.tv_psci_number);
            bVar.f56621a = (LinearLayout) view.findViewById(R.id.ll_contact_avtor);
            bVar.f56622b = (TextView) view.findViewById(R.id.tv_contact_avtor);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        CustomContact customContact = this.mapList.get(i7);
        drawDefault(bVar, customContact);
        String strK = customContact.k();
        if (!TextUtils.isEmpty(strK)) {
            try {
                bVar.f56621a.setBackground(new CircleDrawable(BitmapFactory.decodeStream(this.context.getContentResolver().openInputStream(Uri.parse(strK))), 0, 0.0f));
                bVar.f56622b.setVisibility(8);
            } catch (FileNotFoundException e7) {
                L.e(TAG, e7);
            }
        }
        highLightText(bVar.f56623c, customContact.getName(), this.mKeywords);
        highLightText(bVar.f56624d, customContact.l(), this.mKeywords);
        return view;
    }

    public void setKeywords(String str) {
        this.mKeywords = str;
    }

    @Override // android.widget.Adapter
    public CustomContact getItem(int i7) {
        return this.mapList.get(i7);
    }
}
