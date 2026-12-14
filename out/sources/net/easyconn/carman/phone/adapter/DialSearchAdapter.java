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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e4.j;
import java.io.InputStream;
import java.util.List;
import net.easyconn.carman.phone.R;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.utils.CircleDrawable;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class DialSearchAdapter extends BaseAdapter {
    static String TAG = "DialSearchAdapter";
    private List<CustomContact> contacts;
    private Context mContext;

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        LinearLayout f56591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f56592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f56593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f56594d;

        a() {
        }
    }

    public DialSearchAdapter(Context context, List<CustomContact> list) {
        this.mContext = context;
        this.contacts = list;
    }

    private void drawDefault(@NonNull a aVar, @NonNull CustomContact customContact) {
        aVar.f56592b.setVisibility(0);
        aVar.f56591a.setBackgroundResource(R.drawable.first_name_shape);
        if (TextUtils.isEmpty(customContact.l()) || !(customContact.getName().equals(customContact.l()) || this.mContext.getResources().getString(net.easyconn.carman.common.R.string.unknown_number).equals(customContact.getName()))) {
            aVar.f56593c.setText(customContact.getName());
            aVar.f56592b.setText(customContact.getName().substring(0, 1));
        } else {
            aVar.f56593c.setText(customContact.l());
            aVar.f56592b.setText(customContact.l().substring(0, 1));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.contacts.size();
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
    @Nullable
    public View getView(int i7, @Nullable View view, ViewGroup viewGroup) {
        View viewInflate;
        a aVar;
        if (view == null) {
            aVar = new a();
            viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.listitem_phone_dial_search, viewGroup, false);
            aVar.f56593c = (TextView) viewInflate.findViewById(R.id.tv_pds_name);
            aVar.f56594d = (TextView) viewInflate.findViewById(R.id.tv_pds_number);
            aVar.f56592b = (TextView) viewInflate.findViewById(R.id.tv_pds_avtor);
            aVar.f56591a = (LinearLayout) viewInflate.findViewById(R.id.ll_pds_avtor_bg);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = view;
            aVar = (a) view.getTag();
        }
        CustomContact customContact = this.contacts.get(i7);
        String strK = customContact.k();
        drawDefault(aVar, customContact);
        if (!TextUtils.isEmpty(strK)) {
            try {
                InputStream inputStreamOpenInputStream = this.mContext.getContentResolver().openInputStream(Uri.parse(strK));
                if (inputStreamOpenInputStream != null) {
                    aVar.f56591a.setBackground(new CircleDrawable(BitmapFactory.decodeStream(inputStreamOpenInputStream), 0, 0.0f));
                    inputStreamOpenInputStream.close();
                }
                aVar.f56592b.setVisibility(8);
            } catch (Exception e7) {
                L.e(TAG, e7);
            }
        }
        aVar.f56594d.setText(customContact.l());
        String string = customContact.p().toString();
        if (!string.trim().equals("") && !j.c(aVar.f56593c, string, customContact.r(), customContact.q())) {
            j.c(aVar.f56594d, string, customContact.r(), customContact.q());
        }
        return viewInflate;
    }
}
