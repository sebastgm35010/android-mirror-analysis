package net.easyconn.carman.phone.layer;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import net.easyconn.carman.phone.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class DialResultView extends RelativeLayout implements View.OnLongClickListener {
    private static final String TAG = "DialResultView";
    private c callback;
    private int edit_position;
    private Context mContext;
    private ImageView mDelete;
    private EditText mInputEdit;

    @NonNull
    private net.easyconn.carman.common.view.f mSingleClickListener;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            DialResultView.this.mInputEdit.setSelection(DialResultView.this.edit_position);
            DialResultView.this.executeDialCharChanged(editable.toString());
            if (TextUtils.isEmpty(editable.toString())) {
                DialResultView.this.mDelete.setVisibility(8);
                DialResultView.access$400(DialResultView.this);
                throw null;
            }
            DialResultView.this.mDelete.setVisibility(0);
            DialResultView.access$400(DialResultView.this);
            throw null;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            L.i(DialResultView.TAG, "beforeTextChanged" + i7 + "---" + i8 + "---" + i9);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            DialResultView.this.edit_position = i7 + i9;
            L.i(DialResultView.TAG, "onTextChanged=" + i7 + "---" + i8 + "---" + i9);
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view.getId() == R.id.iv_phone_dial_search_delete) {
                DialResultView.this.deleteSingleDialCharacter();
            }
        }
    }

    interface c {
    }

    public DialResultView(Context context) {
        this(context, null);
    }

    static /* synthetic */ c access$400(DialResultView dialResultView) {
        dialResultView.getClass();
        return null;
    }

    private void deleteAllDialCharacter() {
        if (this.mInputEdit.getText().toString().length() > 0) {
            this.mInputEdit.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteSingleDialCharacter() {
        if (this.mInputEdit.getText().toString().length() > 0) {
            if (this.mInputEdit.getSelectionEnd() > this.mInputEdit.getSelectionStart()) {
                this.mInputEdit.getText().delete(this.mInputEdit.getSelectionStart(), this.mInputEdit.getSelectionEnd());
            } else {
                if (this.mInputEdit.getSelectionStart() == 0) {
                    return;
                }
                this.mInputEdit.getText().delete(this.mInputEdit.getSelectionStart() - 1, this.mInputEdit.getSelectionStart());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeDialCharChanged(String str) {
        if (TextUtils.isEmpty(str)) {
            b4.c.f().l(null);
        } else {
            b4.c.f().l(str);
        }
        TextUtils.isEmpty(str);
        throw null;
    }

    private void initView() {
        View viewInflate = View.inflate(this.mContext, R.layout.dial_result_view, this);
        this.mDelete = (ImageView) viewInflate.findViewById(R.id.iv_phone_dial_search_delete);
        this.mInputEdit = (EditText) viewInflate.findViewById(R.id.et_phone_dial_search_input);
    }

    private void setListener() {
        this.mDelete.setOnClickListener(this.mSingleClickListener);
        this.mDelete.setOnLongClickListener(this);
        this.mInputEdit.addTextChangedListener(new a());
        this.mInputEdit.setShowSoftInputOnFocus(false);
    }

    public void addSingleDialCharacter(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mInputEdit.getText().insert(this.mInputEdit.getSelectionStart(), str);
    }

    public void dialPhone(String str, String str2) {
        if (!TextUtils.isEmpty(this.mInputEdit.getText().toString())) {
            throw null;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        e4.g.i(this.mContext, str, str2);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(@NonNull View view) {
        if (view.getId() != R.id.iv_phone_dial_search_delete) {
            return false;
        }
        deleteAllDialCharacter();
        return true;
    }

    public void setDialResultCallback(c cVar) {
    }

    public DialResultView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DialResultView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mSingleClickListener = new b(0);
        this.mContext = context;
        initView();
        setListener();
    }
}
