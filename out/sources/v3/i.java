package v3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutInflater f60446b;

    class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f60447b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view) {
            super(null);
            this.f60447b = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f60447b.removeOnAttachStateChangeListener(this);
            i.this.B(this.f60447b);
        }
    }

    private static class b implements View.OnAttachStateChangeListener {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public abstract int A();

    public abstract void B(View view);

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "DialogLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public final int getLayoutId() {
        return R.layout.dialoglayer_base_layout;
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public boolean goneTop() {
        return false;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public final void onCreate(View view) {
        super.onCreate(view);
        View viewFindViewById = view.findViewById(R.id.view_root);
        viewFindViewById.setBackgroundColor(A());
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.findViewById(R.id.dialoglayer_container);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewGroup.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = w();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = y();
        View viewInflate = this.f60446b.inflate(z(), viewGroup, true);
        viewInflate.addOnAttachStateChangeListener(new a(viewInflate));
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.f60446b = layoutInflater;
        return super.onCreateView(layoutInflater, viewGroup);
    }

    public abstract int w();

    public abstract int y();

    public abstract int z();
}
