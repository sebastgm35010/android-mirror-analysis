package net.easyconn.carman.common.avatar;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import java.io.File;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.x;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ImageView f54119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected TextView f54120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected TextView f54121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected View f54122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected PhotoUpImageBucket f54123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected PhotoUpImageItem f54124f;

    public a() {
        View viewInflate = LayoutInflater.from(x.a()).inflate(R.layout.fragment_system_personal_details_imagelist_item, (ViewGroup) null);
        this.f54122d = viewInflate;
        a(viewInflate);
    }

    private void a(View view) {
        this.f54119a = (ImageView) view.findViewById(R.id.image);
        this.f54120b = (TextView) view.findViewById(R.id.tvName);
        this.f54121c = (TextView) view.findViewById(R.id.tvCount);
    }

    public View b() {
        return this.f54122d;
    }

    public void c(PhotoUpImageBucket photoUpImageBucket) {
        if (!TextUtils.isEmpty(photoUpImageBucket.g()) || photoUpImageBucket.k().isEmpty()) {
            this.f54123e = photoUpImageBucket;
            this.f54120b.setVisibility(8);
            this.f54121c.setVisibility(8);
            RequestOptions requestOptionsError = new RequestOptions().diskCacheStrategy(DiskCacheStrategy.ALL).error(net.easyconn.carman.theme.dark.R.drawable.no_pic);
            Glide.with(x.a()).load("file:///android_asset/" + photoUpImageBucket.g()).apply((BaseRequestOptions<?>) requestOptionsError).transition(DrawableTransitionOptions.withCrossFade()).into(this.f54119a);
            return;
        }
        this.f54123e = photoUpImageBucket;
        this.f54120b.setVisibility(0);
        this.f54121c.setVisibility(0);
        this.f54120b.setText(photoUpImageBucket.f() + "");
        File file = new File(((PhotoUpImageItem) photoUpImageBucket.k().get(0)).f());
        if (file.exists()) {
            Glide.with(x.a()).load(file).apply((BaseRequestOptions<?>) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.ALL).error(net.easyconn.carman.theme.dark.R.drawable.no_pic)).transition(DrawableTransitionOptions.withCrossFade()).into(this.f54119a);
        }
    }

    public void d(PhotoUpImageItem photoUpImageItem) {
        this.f54124f = photoUpImageItem;
        this.f54120b.setVisibility(8);
        this.f54121c.setVisibility(8);
        File file = new File(photoUpImageItem.f());
        if (file.exists()) {
            Glide.with(x.a()).load(file).apply((BaseRequestOptions<?>) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.ALL).error(net.easyconn.carman.theme.dark.R.drawable.no_pic)).transition(DrawableTransitionOptions.withCrossFade()).into(this.f54119a);
        }
    }
}
