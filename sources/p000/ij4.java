package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ij4 implements qh0 {

    /* JADX INFO: renamed from: a */
    public final Toolbar f7248a;

    /* JADX INFO: renamed from: b */
    public int f7249b;

    /* JADX INFO: renamed from: c */
    public final View f7250c;

    /* JADX INFO: renamed from: d */
    public Drawable f7251d;

    /* JADX INFO: renamed from: e */
    public Drawable f7252e;

    /* JADX INFO: renamed from: f */
    public final Drawable f7253f;

    /* JADX INFO: renamed from: g */
    public boolean f7254g;

    /* JADX INFO: renamed from: h */
    public CharSequence f7255h;

    /* JADX INFO: renamed from: i */
    public final CharSequence f7256i;

    /* JADX INFO: renamed from: j */
    public final CharSequence f7257j;

    /* JADX INFO: renamed from: k */
    public Window.Callback f7258k;

    /* JADX INFO: renamed from: l */
    public boolean f7259l;

    /* JADX INFO: renamed from: m */
    public C2643p5 f7260m;

    /* JADX INFO: renamed from: n */
    public final int f7261n;

    /* JADX INFO: renamed from: o */
    public final Drawable f7262o;

    public ij4(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.f7261n = 0;
        this.f7248a = toolbar;
        this.f7255h = toolbar.getTitle();
        this.f7256i = toolbar.getSubtitle();
        this.f7254g = this.f7255h != null;
        this.f7253f = toolbar.getNavigationIcon();
        jf4 jf4VarM6474i = jf4.m6474i(toolbar.getContext(), null, hk3.f6658a, C1261R.attr.actionBarStyle);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        int i = 15;
        this.f7262o = jf4VarM6474i.m6479f(15);
        if (z) {
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f7254g = true;
                this.f7255h = text;
                if ((this.f7249b & 8) != 0) {
                    toolbar.setTitle(text);
                    if (this.f7254g) {
                        cs4.m2777j(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f7256i = text2;
                if ((this.f7249b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableM6479f = jf4VarM6474i.m6479f(20);
            if (drawableM6479f != null) {
                this.f7252e = drawableM6479f;
                m4951c();
            }
            Drawable drawableM6479f2 = jf4VarM6474i.m6479f(17);
            if (drawableM6479f2 != null) {
                this.f7251d = drawableM6479f2;
                m4951c();
            }
            if (this.f7253f == null && (drawable = this.f7262o) != null) {
                this.f7253f = drawable;
                if ((this.f7249b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            m4949a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f7250c;
                if (view != null && (this.f7249b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f7250c = viewInflate;
                if (viewInflate != null && (this.f7249b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                m4949a(this.f7249b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.m469d();
                toolbar.f579I.m9633a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f571A = resourceId2;
                C2408kc c2408kc = toolbar.f596b;
                if (c2408kc != null) {
                    c2408kc.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f572B = resourceId3;
                C2408kc c2408kc2 = toolbar.f598c;
                if (c2408kc2 != null) {
                    c2408kc2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f7262o = toolbar.getNavigationIcon();
            } else {
                i = 11;
            }
            this.f7249b = i;
        }
        jf4VarM6474i.m6483k();
        if (C1261R.string.abc_action_bar_up_description != this.f7261n) {
            this.f7261n = C1261R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i2 = this.f7261n;
                this.f7257j = i2 != 0 ? toolbar.getContext().getString(i2) : null;
                m4950b();
            }
        }
        this.f7257j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new gj4(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m4949a(int i) {
        View view;
        int i2 = this.f7249b ^ i;
        this.f7249b = i;
        if (i2 != 0) {
            int i3 = i2 & 4;
            Toolbar toolbar = this.f7248a;
            if (i3 != 0) {
                if ((i & 4) != 0) {
                    m4950b();
                }
                if ((this.f7249b & 4) != 0) {
                    Drawable drawable = this.f7253f;
                    if (drawable == null) {
                        drawable = this.f7262o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                m4951c();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    toolbar.setTitle(this.f7255h);
                    toolbar.setSubtitle(this.f7256i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f7250c) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4950b() {
        if ((this.f7249b & 4) != 0) {
            CharSequence charSequence = this.f7257j;
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            Toolbar toolbar = this.f7248a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f7261n);
            } else {
                toolbar.setNavigationContentDescription(charSequence);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4951c() {
        Drawable drawable;
        int i = this.f7249b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f7252e) == null) {
            drawable = this.f7251d;
        }
        this.f7248a.setLogo(drawable);
    }
}
