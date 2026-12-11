package p000;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fw4 {

    /* JADX INFO: renamed from: b */
    public static final fw4 f5431b;

    /* JADX INFO: renamed from: a */
    public final cw4 f5432a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            f5431b = aw4.f1168w;
        } else if (i >= 30) {
            f5431b = yv4.f20048v;
        } else {
            f5431b = cw4.f3293b;
        }
    }

    public fw4(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.f5432a = new bw4(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.f5432a = new aw4(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.f5432a = new zv4(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.f5432a = new yv4(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f5432a = new xv4(this, windowInsets);
        } else if (i >= 28) {
            this.f5432a = new wv4(this, windowInsets);
        } else {
            this.f5432a = new vv4(this, windowInsets);
        }
    }

    /* JADX INFO: renamed from: a */
    public static jx1 m3968a(jx1 jx1Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, jx1Var.f8770a - i);
        int iMax2 = Math.max(0, jx1Var.f8771b - i2);
        int iMax3 = Math.max(0, jx1Var.f8772c - i3);
        int iMax4 = Math.max(0, jx1Var.f8773d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? jx1Var : jx1.m6611a(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: c */
    public static fw4 m3969c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        fw4 fw4Var = new fw4(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = cs4.f3237a;
            fw4 fw4VarM11060a = wr4.m11060a(view);
            cw4 cw4Var = fw4Var.f5432a;
            cw4Var.mo2819v(fw4VarM11060a);
            View rootView = view.getRootView();
            cw4Var.mo2807d(rootView);
            cw4Var.mo1283n(rootView);
            cw4Var.mo1669o();
            cw4Var.mo2821x(view.getWindowSystemUiVisibility());
        }
        return fw4Var;
    }

    /* JADX INFO: renamed from: b */
    public final WindowInsets m3970b() {
        cw4 cw4Var = this.f5432a;
        if (cw4Var instanceof uv4) {
            return ((uv4) cw4Var).f17283c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fw4) {
            return Objects.equals(this.f5432a, ((fw4) obj).f5432a);
        }
        return false;
    }

    public final int hashCode() {
        cw4 cw4Var = this.f5432a;
        if (cw4Var == null) {
            return 0;
        }
        return cw4Var.hashCode();
    }

    public fw4() {
        this.f5432a = new cw4(this);
    }
}
