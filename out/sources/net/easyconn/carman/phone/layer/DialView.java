package net.easyconn.carman.phone.layer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.phone.R;

/* JADX INFO: loaded from: classes7.dex */
public class DialView extends ConstraintLayout {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final List f56634f0 = Arrays.asList(Integer.valueOf(R.id.tv_phone_dial_num1), Integer.valueOf(R.id.tv_phone_dial_num2), Integer.valueOf(R.id.tv_phone_dial_num3), Integer.valueOf(R.id.tv_phone_dial_num4), Integer.valueOf(R.id.tv_phone_dial_num5), Integer.valueOf(R.id.tv_phone_dial_num6), Integer.valueOf(R.id.tv_phone_dial_num7), Integer.valueOf(R.id.tv_phone_dial_num8), Integer.valueOf(R.id.tv_phone_dial_num9), Integer.valueOf(R.id.tv_phone_dial_numzero), Integer.valueOf(R.id.tv_phone_dial_numjing));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f56635b;

    class a extends net.easyconn.carman.common.view.f {
        a(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            int id = view.getId();
            if (id == R.id.tv_phone_dial_numstar) {
                DialView.this.f56635b.b("*");
                return;
            }
            if ((view instanceof TextView) && DialView.f56634f0.contains(Integer.valueOf(id))) {
                DialView.this.f56635b.b(((TextView) view).getText().toString());
            } else if (id == R.id.rl_dail_button) {
                DialView.this.f56635b.a();
            } else if (id == R.id.tv_phone_dial_numzero) {
                DialView.this.f56635b.b("0");
            }
        }
    }

    interface b {
        void a();

        void b(String str);
    }

    public DialView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean r(View view) {
        this.f56635b.b("+");
        return true;
    }

    public void setDialViewCallback(b bVar) {
        this.f56635b = bVar;
    }

    public DialView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layer_dial_layout, this);
        View viewFindViewById = findViewById(R.id.rl_dail_button);
        ImageView imageView = (ImageView) findViewById(R.id.iv_phone_dial_search_dial);
        ImageView imageView2 = (ImageView) findViewById(R.id.tv_phone_dial_numstar);
        a aVar = new a(0);
        imageView2.setOnClickListener(aVar);
        imageView2.setColorFilter(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_t1));
        imageView2.setBackground(ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_phone_dial_number));
        viewFindViewById.setBackground(AppCompatResources.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_phone_dial));
        imageView.setImageDrawable(AppCompatResources.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_tel_btn_ic_dial));
        ((TextView) findViewById(R.id.tv_phone_dial_num0)).setTextColor(AppCompatResources.getColorStateList(getContext(), net.easyconn.carman.theme.dark.R.color.c_t1));
        ((FrameLayout) findViewById(R.id.tv_phone_dial_numzero)).setOnLongClickListener(new View.OnLongClickListener() { // from class: net.easyconn.carman.phone.layer.a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f56637b.r(view);
            }
        });
        Iterator it = f56634f0.iterator();
        while (it.hasNext()) {
            View viewFindViewById2 = findViewById(((Integer) it.next()).intValue());
            viewFindViewById2.setOnClickListener(aVar);
            if (viewFindViewById2 instanceof TextView) {
                ((TextView) viewFindViewById2).setTextColor(AppCompatResources.getColorStateList(getContext(), net.easyconn.carman.theme.dark.R.color.c_t1));
            }
            viewFindViewById2.setBackground(AppCompatResources.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_phone_dial_number));
        }
        viewFindViewById.setOnClickListener(aVar);
    }
}
