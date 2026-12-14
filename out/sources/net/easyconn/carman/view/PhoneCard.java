package net.easyconn.carman.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.utils.BlueToothPhoneTools;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.phone.CustomContactFragment;
import net.easyconn.carman.phone.PhonePageNewFragment;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class PhoneCard extends AbstractHomeCardView implements u3.c {
    private static final String TAG = "PhoneCard";
    private CustomContact contact1;
    private CustomContact contact2;
    private ImageView imgAdd1;
    private ImageView imgAdd2;
    private final net.easyconn.carman.common.view.f singleClickListener;
    private TextView tvVip1;
    private TextView tvVip2;
    private final View view;

    class a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f58027b;

        a(Context context) {
            this.f58027b = context;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (BlueToothPhoneTools.c() && !BlueToothPhoneTools.b()) {
                BlueToothPhoneTools.f();
                return;
            }
            L.e(PhoneCard.TAG, "send ECP_P2C_OPEN_BLUETOOTH_PHONE ");
            ((BaseActivity) this.f58027b).G0(new PhonePageNewFragment(), false);
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(PhoneCard.this.getContext()).m();
            if (b0VarM.n()) {
                b0VarM.e(new j4.y(PhoneCard.this.getContext()));
            }
        }
    }

    class b implements e4.a.InterfaceC0206a {
        b() {
        }

        @Override // e4.a.InterfaceC0206a
        public void m(HashMap map) {
            if (map != null) {
                PhoneCard.this.contact1 = (CustomContact) map.get(0);
                PhoneCard.this.contact2 = (CustomContact) map.get(1);
            } else {
                PhoneCard.this.contact1 = null;
                PhoneCard.this.contact2 = null;
            }
            PhoneCard.this.refreshVipView();
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (R.id.iv_add1 == view.getId()) {
                Bundle bundle = new Bundle();
                bundle.putInt("position", 0);
                ((BaseActivity) PhoneCard.this.getContext()).S(new CustomContactFragment(), false, bundle);
            } else if (R.id.tv_show1 == view.getId()) {
                if (PhoneCard.this.contact1 != null) {
                    e4.g.i(PhoneCard.this.getContext(), PhoneCard.this.contact1.getName(), PhoneCard.this.contact1.l());
                }
            } else if (R.id.iv_add2 == view.getId()) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("position", 1);
                ((BaseActivity) PhoneCard.this.getContext()).S(new CustomContactFragment(), false, bundle2);
            } else {
                if (R.id.tv_show2 != view.getId() || PhoneCard.this.contact2 == null) {
                    return;
                }
                e4.g.i(PhoneCard.this.getContext(), PhoneCard.this.contact2.getName(), PhoneCard.this.contact2.l());
            }
        }
    }

    public PhoneCard(@NonNull Context context) {
        this(context, null);
    }

    private void initView() {
        this.imgAdd1 = (ImageView) findViewById(R.id.iv_add1);
        this.imgAdd2 = (ImageView) findViewById(R.id.iv_add2);
        this.tvVip1 = (TextView) findViewById(R.id.tv_show1);
        this.tvVip2 = (TextView) findViewById(R.id.tv_show2);
        this.imgAdd1.setOnClickListener(this.singleClickListener);
        this.imgAdd2.setOnClickListener(this.singleClickListener);
        this.tvVip1.setOnClickListener(this.singleClickListener);
        this.tvVip2.setOnClickListener(this.singleClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshVipView$0() {
        if (this.contact1 != null) {
            this.imgAdd1.setVisibility(4);
            this.tvVip1.setVisibility(0);
            this.tvVip1.setText(this.contact1.getName());
        } else {
            this.imgAdd1.setVisibility(0);
            this.tvVip1.setVisibility(4);
        }
        if (this.contact2 == null) {
            this.imgAdd2.setVisibility(0);
            this.tvVip2.setVisibility(4);
        } else {
            this.imgAdd2.setVisibility(4);
            this.tvVip2.setVisibility(0);
            this.tvVip2.setText(this.contact2.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVipView() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.b1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58196b.lambda$refreshVipView$0();
            }
        });
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void bottomLeftClick() {
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void bottomRightClick() {
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView, u3.b
    public i2.c getIHomeType() {
        return i2.c.PHONE;
    }

    @Override // u3.c
    public float getViewHeight() {
        return TypedValue.applyDimension(1, 110.0f, getResources().getDisplayMetrics());
    }

    @Override // u3.c
    public void onDestroy() {
    }

    public void onRefresh() {
    }

    @Override // u3.c
    public void onResume() {
    }

    @Override // net.easyconn.carman.view.AbstractHomeCardView
    public void topClick() {
        this.view.performClick();
    }

    public PhoneCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhoneCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.singleClickListener = new c();
        View.inflate(context, R.layout.card_phone, this);
        initView();
        View viewFindViewById = findViewById(R.id.view_card_bg);
        this.view = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(context));
        HashMap map = (HashMap) SpUtil.readObject(context, "VIP_CONTACT");
        if (map != null) {
            this.contact1 = (CustomContact) map.get(0);
            this.contact2 = (CustomContact) map.get(1);
        }
        refreshVipView();
        e4.a.a((BaseActivity) context).c(new b());
    }
}
