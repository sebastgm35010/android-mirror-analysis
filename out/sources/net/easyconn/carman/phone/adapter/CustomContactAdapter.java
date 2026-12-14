package net.easyconn.carman.phone.adapter;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import e4.g;
import java.util.HashMap;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.phone.CustomContactFragment;
import net.easyconn.carman.phone.R;
import net.easyconn.carman.phone.model.CustomContact;

/* JADX INFO: loaded from: classes7.dex */
public class CustomContactAdapter extends BaseAdapter {
    private Context context;
    private boolean isLongClick = false;
    private c4.c listener;
    private HashMap<Integer, CustomContact> mCustomContactList;

    class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CustomContact f56575b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ int f56576f0;

        a(CustomContact customContact, int i7) {
            this.f56575b = customContact;
            this.f56576f0 = i7;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (CustomContactAdapter.this.isLongClick) {
                CustomContactAdapter.this.listener.I();
                return;
            }
            if (this.f56575b != null) {
                g.i(CustomContactAdapter.this.context, this.f56575b.getName(), this.f56575b.l());
                return;
            }
            CustomContactAdapter.this.isLongClick = false;
            Bundle bundle = new Bundle();
            bundle.putInt("position", this.f56576f0);
            ((BaseActivity) CustomContactAdapter.this.context).S(new CustomContactFragment(), false, bundle);
        }
    }

    class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CustomContact f56578b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ int f56579f0;

        b(CustomContact customContact, int i7) {
            this.f56578b = customContact;
            this.f56579f0 = i7;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (this.f56578b != null) {
                if (CustomContactAdapter.this.listener == null || this.f56578b == null) {
                    return true;
                }
                CustomContactAdapter.this.listener.s(this.f56578b.l());
                return true;
            }
            CustomContactAdapter.this.isLongClick = false;
            Bundle bundle = new Bundle();
            bundle.putInt("position", this.f56579f0);
            ((BaseActivity) CustomContactAdapter.this.context).S(new CustomContactFragment(), false, bundle);
            return true;
        }
    }

    class c extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CustomContact f56581b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ int f56582f0;

        c(CustomContact customContact, int i7) {
            this.f56581b = customContact;
            this.f56582f0 = i7;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (CustomContactAdapter.this.listener == null || this.f56581b == null) {
                return;
            }
            CustomContactAdapter.this.listener.G(this.f56582f0);
        }
    }

    class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f56584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f56585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f56586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RelativeLayout f56587d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ImageView f56588e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ImageView f56589f;

        d() {
        }
    }

    public CustomContactAdapter(Context context, HashMap<Integer, CustomContact> map) {
        this.context = context;
        this.mCustomContactList = map;
    }

    private void shakeAnimation(View view) {
        RotateAnimation rotateAnimation = new RotateAnimation(-2.0f, 2.0f);
        rotateAnimation.setDuration(100L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(2);
        view.startAnimation(rotateAnimation);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 4;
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
        d dVar;
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.listitem_phone_custom_contact_item, viewGroup, false);
            dVar = new d();
            dVar.f56584a = (TextView) view.findViewById(R.id.tv_item_name);
            dVar.f56585b = (TextView) view.findViewById(R.id.tv_item_number);
            dVar.f56586c = (TextView) view.findViewById(R.id.tv_item_desc);
            dVar.f56589f = (ImageView) view.findViewById(R.id.img_add);
            dVar.f56587d = (RelativeLayout) view.findViewById(R.id.rl_item_main_holder);
            dVar.f56588e = (ImageView) view.findViewById(R.id.iv_item_delete);
            dVar.f56587d.setTag(Integer.valueOf(i7));
            view.setTag(dVar);
        } else {
            dVar = (d) view.getTag();
        }
        int i8 = i7 % 4;
        if (i8 == 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) dVar.f56588e.getLayoutParams();
            layoutParams.addRule(9);
            layoutParams.addRule(10);
        } else if (i8 == 1) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) dVar.f56588e.getLayoutParams();
            layoutParams2.addRule(11);
            layoutParams2.addRule(10);
        } else if (i8 == 2) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) dVar.f56588e.getLayoutParams();
            layoutParams3.addRule(9);
            layoutParams3.addRule(12);
        } else if (i8 == 3) {
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) dVar.f56588e.getLayoutParams();
            layoutParams4.addRule(11);
            layoutParams4.addRule(12);
        }
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) dVar.f56587d.getLayoutParams();
        if (this.context.getResources().getConfiguration().orientation == 2) {
            layoutParams5.width = (int) this.context.getResources().getDimension(net.easyconn.carman.common.R.dimen.x384);
            layoutParams5.height = (int) this.context.getResources().getDimension(net.easyconn.carman.common.R.dimen.x384);
        } else {
            layoutParams5.width = (int) this.context.getResources().getDimension(net.easyconn.carman.common.R.dimen.x453);
            layoutParams5.height = (int) this.context.getResources().getDimension(net.easyconn.carman.common.R.dimen.x273);
        }
        dVar.f56587d.setLayoutParams(layoutParams5);
        dVar.f56586c.setVisibility(0);
        dVar.f56589f.setVisibility(0);
        dVar.f56586c.setText(this.context.getResources().getString(net.easyconn.carman.common.R.string.phone_main_add_contact));
        dVar.f56584a.setVisibility(4);
        CustomContact customContact = this.mCustomContactList.get(Integer.valueOf(i7));
        if (customContact != null) {
            dVar.f56584a.setVisibility(0);
            dVar.f56584a.setText(customContact.getName());
            dVar.f56586c.setVisibility(4);
            dVar.f56589f.setVisibility(4);
        }
        dVar.f56587d.setOnClickListener(new a(customContact, i7));
        if (!this.isLongClick || customContact == null) {
            dVar.f56588e.clearAnimation();
            dVar.f56588e.setVisibility(4);
        } else {
            dVar.f56588e.setVisibility(0);
            shakeAnimation(dVar.f56588e);
        }
        dVar.f56587d.setOnLongClickListener(new b(customContact, i7));
        dVar.f56588e.setOnClickListener(new c(customContact, i7));
        return view;
    }

    public void setListener(c4.c cVar) {
        this.listener = cVar;
    }

    public void setLongClick(boolean z6) {
        this.isLongClick = z6;
    }
}
