package net.easyconn.custom.home.staggered_grid.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import r5.a;

/* JADX INFO: loaded from: classes8.dex */
public class ViewFinder extends RecyclerView.ViewHolder implements a {

    @NonNull
    private final View mConvertView;
    private SparseArray<View> mViews;

    public ViewFinder(@NonNull View view) {
        super(view);
        this.mViews = new SparseArray<>();
        this.mConvertView = view;
    }

    public static a create(View view) {
        return new ViewFinder(view);
    }

    public a addTextChangedListener(int i7, TextWatcher textWatcher) {
        View view = getView(i7);
        if (view instanceof TextView) {
            ((TextView) view).addTextChangedListener(textWatcher);
        }
        return this;
    }

    public Context getContext() {
        return this.mConvertView.getContext();
    }

    public View getConvertView() {
        return this.mConvertView;
    }

    public CharSequence getText(@IdRes int i7) {
        return ((TextView) getView(i7)).getText();
    }

    public <T extends View> T getView(int i7) {
        T t6 = (T) this.mViews.get(i7);
        if (t6 != null) {
            return t6;
        }
        T t7 = (T) this.mConvertView.findViewById(i7);
        this.mViews.put(i7, t7);
        return t7;
    }

    public int getVisibility(@IdRes int i7) {
        return getView(i7).getVisibility();
    }

    public a inflate(int i7) {
        View view = getView(i7);
        if (view instanceof ViewStub) {
            try {
                ((ViewStub) view).inflate();
            } catch (Exception unused) {
                view.setVisibility(0);
            }
        }
        return this;
    }

    public a recycle() {
        this.mViews.clear();
        this.mViews = null;
        return this;
    }

    public a setBackgroundColor(int i7, int i8) {
        View view = getView(i7);
        if (view != null) {
            view.setBackgroundColor(this.mConvertView.getResources().getColor(i8));
        }
        return this;
    }

    public a setBackgroundResource(@IdRes int i7, @DrawableRes int i8) {
        View view = getView(i7);
        if (view != null) {
            view.setBackgroundResource(i8);
        }
        return this;
    }

    public a setCheckBox(@IdRes int i7, boolean z6) {
        View view = getView(i7);
        if (view instanceof CheckBox) {
            ((CheckBox) view).setChecked(z6);
        }
        return this;
    }

    public a setColorFilter(int i7, int i8) {
        View view = getView(i7);
        if (view instanceof ImageView) {
            ((ImageView) view).setColorFilter(i8);
        }
        return this;
    }

    public a setEnabled(@IdRes int i7, boolean z6) {
        View view = getView(i7);
        if (view != null) {
            view.setEnabled(z6);
        }
        return this;
    }

    public a setHint(@IdRes int i7, @StringRes int i8) {
        return setHint(i7, this.mConvertView.getContext().getString(i8));
    }

    public a setImageResource(@IdRes int i7, @DrawableRes int i8) {
        ImageView imageView = (ImageView) getView(i7);
        if (imageView != null) {
            imageView.setImageResource(i8);
        }
        return this;
    }

    public a setImageURI(int i7, Uri uri) {
        View view = getView(i7);
        if (view instanceof ImageView) {
            ((ImageView) view).setImageURI(uri);
        }
        return this;
    }

    public a setOnClickListener(int i7, View.OnClickListener onClickListener) {
        View view = getView(i7);
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
        return this;
    }

    public a setOnLongClickListener(int i7, View.OnLongClickListener onLongClickListener) {
        View view = getView(i7);
        if (view != null) {
            view.setOnLongClickListener(onLongClickListener);
        }
        return this;
    }

    public a setOnTouchListener(int i7, View.OnTouchListener onTouchListener) {
        View view = getView(i7);
        if (view != null) {
            view.setOnTouchListener(onTouchListener);
        }
        return this;
    }

    public a setText(@IdRes int i7, @StringRes int i8) {
        return setText(i7, this.mConvertView.getContext().getString(i8));
    }

    public a setTextColor(int i7, @ColorInt int i8) {
        TextView textView = (TextView) getView(i7);
        if (textView != null) {
            textView.setTextColor(i8);
        }
        return this;
    }

    public a setTextColorRes(int i7, @ColorRes int i8) {
        TextView textView = (TextView) getView(i7);
        if (textView != null) {
            textView.setTextColor(this.mConvertView.getResources().getColor(i8));
        }
        return this;
    }

    public a setVisibility(int i7, int i8) {
        View view = getView(i7);
        if (view != null && view.getVisibility() != i8) {
            view.setVisibility(i8);
        }
        return this;
    }

    public a setHint(@IdRes int i7, CharSequence charSequence) {
        View view = getView(i7);
        if (view instanceof TextView) {
            ((TextView) view).setHint(charSequence);
        }
        return this;
    }

    public a setText(@IdRes int i7, CharSequence charSequence) {
        TextView textView = (TextView) getView(i7);
        if (textView != null && charSequence != null) {
            textView.setText(charSequence);
        }
        return this;
    }

    public a setImageResource(int i7, Drawable drawable) {
        ImageView imageView = (ImageView) getView(i7);
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        return this;
    }

    public a setOnClickListener(int i7, Object obj, View.OnClickListener onClickListener) {
        View view = getView(i7);
        if (view != null) {
            view.setTag(obj);
            view.setOnClickListener(onClickListener);
        }
        return this;
    }

    public a setOnLongClickListener(int i7, Object obj, View.OnLongClickListener onLongClickListener) {
        View view = getView(i7);
        if (view != null) {
            view.setTag(obj);
            view.setOnLongClickListener(onLongClickListener);
        }
        return this;
    }

    public a setImageResource(int i7, Bitmap bitmap) {
        ImageView imageView = (ImageView) getView(i7);
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        return this;
    }
}
