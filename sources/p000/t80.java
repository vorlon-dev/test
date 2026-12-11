package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t80 extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    public static Configuration f15939f;

    /* JADX INFO: renamed from: a */
    public int f15940a;

    /* JADX INFO: renamed from: b */
    public Resources.Theme f15941b;

    /* JADX INFO: renamed from: c */
    public LayoutInflater f15942c;

    /* JADX INFO: renamed from: d */
    public Configuration f15943d;

    /* JADX INFO: renamed from: e */
    public Resources f15944e;

    public t80(Context context, int i) {
        super(context);
        this.f15940a = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m9955a(Configuration configuration) {
        if (this.f15944e != null) {
            C0522cg.m1953m("getResources() or getAssets() has already been called");
        } else if (this.f15943d == null) {
            this.f15943d = new Configuration(configuration);
        } else {
            C0522cg.m1953m("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: b */
    public final void m9956b() {
        if (this.f15941b == null) {
            this.f15941b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f15941b.setTo(theme);
            }
        }
        this.f15941b.applyStyle(this.f15940a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f15944e == null) {
            Configuration configuration = this.f15943d;
            if (configuration == null) {
                this.f15944e = super.getResources();
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (f15939f == null) {
                        Configuration configuration2 = new Configuration();
                        configuration2.fontScale = 0.0f;
                        f15939f = configuration2;
                    }
                    if (configuration.equals(f15939f)) {
                        this.f15944e = super.getResources();
                    }
                }
                this.f15944e = createConfigurationContext(this.f15943d).getResources();
            }
        }
        return this.f15944e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f15942c == null) {
            this.f15942c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f15942c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f15941b;
        if (theme != null) {
            return theme;
        }
        if (this.f15940a == 0) {
            this.f15940a = C1261R.style.Theme_AppCompat_Light;
        }
        m9956b();
        return this.f15941b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        if (this.f15940a != i) {
            this.f15940a = i;
            m9956b();
        }
    }
}
