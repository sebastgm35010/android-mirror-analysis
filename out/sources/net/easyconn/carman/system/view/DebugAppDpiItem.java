package net.easyconn.carman.system.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class DebugAppDpiItem extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditText f57411b;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strTrim = editable.toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                SpUtil.put(DebugAppDpiItem.this.getContext(), "SP_DPI", 0);
            } else {
                SpUtil.put(DebugAppDpiItem.this.getContext(), "SP_DPI", Integer.valueOf(strTrim));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }
    }

    public DebugAppDpiItem(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setDpi(int i7) {
        if (i7 > 0) {
            this.f57411b.setText(String.valueOf(i7));
        }
    }

    public DebugAppDpiItem(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.debug_app_dpi_item, this);
        EditText editText = (EditText) findViewById(R.id.item_dpi);
        this.f57411b = editText;
        editText.addTextChangedListener(new a());
    }
}
