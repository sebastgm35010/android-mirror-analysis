package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class AddThirdAppCard extends AppBaseCard {
    private View card;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
        }
    }

    public AddThirdAppCard(@NonNull Context context) {
        this(context, null);
    }

    private void initListener() {
        this.card.setOnClickListener(new a());
    }

    private void initView() {
        this.card = findViewById(R.id.view_card_bg);
    }

    @Override // net.easyconn.carman.view.AppBaseCard, u3.c
    public void onDestroy() {
    }

    @Override // net.easyconn.carman.view.AppBaseCard
    public void onRefresh() {
    }

    public AddThirdAppCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AddThirdAppCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.card_add_third_app, this);
        initView();
        initListener();
    }
}
