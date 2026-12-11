package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class cw4 {

    /* JADX INFO: renamed from: b */
    public static final fw4 f3293b;

    /* JADX INFO: renamed from: a */
    public final fw4 f3294a;

    static {
        tv4 nv4Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            nv4Var = new sv4();
        } else if (i >= 35) {
            nv4Var = new rv4();
        } else if (i >= 34) {
            nv4Var = new qv4();
        } else if (i >= 31) {
            nv4Var = new pv4();
        } else if (i >= 30) {
            nv4Var = new ov4();
        } else {
            nv4Var = i >= 29 ? new nv4() : new mv4();
        }
        f3293b = nv4Var.mo7583b().f5432a.mo2804a().f5432a.mo2805b().f5432a.mo2806c();
    }

    public cw4(fw4 fw4Var) {
        this.f3294a = fw4Var;
    }

    /* JADX INFO: renamed from: a */
    public fw4 mo2804a() {
        return this.f3294a;
    }

    /* JADX INFO: renamed from: b */
    public fw4 mo2805b() {
        return this.f3294a;
    }

    /* JADX INFO: renamed from: c */
    public fw4 mo2806c() {
        return this.f3294a;
    }

    /* JADX INFO: renamed from: e */
    public List<Rect> mo1667e(int i) {
        return Collections.EMPTY_LIST;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw4)) {
            return false;
        }
        cw4 cw4Var = (cw4) obj;
        return mo2816r() == cw4Var.mo2816r() && mo2815q() == cw4Var.mo2815q() && Objects.equals(mo2812l(), cw4Var.mo2812l()) && Objects.equals(mo2810j(), cw4Var.mo2810j()) && Objects.equals(mo2808g(), cw4Var.mo2808g());
    }

    /* JADX INFO: renamed from: f */
    public List<Rect> mo1668f(int i) {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: g */
    public kn0 mo2808g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public jx1 mo1282h(int i) {
        return jx1.f8769e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo2816r()), Boolean.valueOf(mo2815q()), mo2812l(), mo2810j(), mo2808g());
    }

    /* JADX INFO: renamed from: i */
    public jx1 mo2809i() {
        return mo2812l();
    }

    /* JADX INFO: renamed from: j */
    public jx1 mo2810j() {
        return jx1.f8769e;
    }

    /* JADX INFO: renamed from: k */
    public jx1 mo2811k() {
        return mo2812l();
    }

    /* JADX INFO: renamed from: l */
    public jx1 mo2812l() {
        return jx1.f8769e;
    }

    /* JADX INFO: renamed from: m */
    public jx1 mo2813m() {
        return mo2812l();
    }

    /* JADX INFO: renamed from: p */
    public fw4 mo2814p(int i, int i2, int i3, int i4) {
        return f3293b;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo2815q() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    public boolean mo2816r() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo1284s(int i) {
        return true;
    }

    /* JADX INFO: renamed from: o */
    public void mo1669o() {
    }

    /* JADX INFO: renamed from: d */
    public void mo2807d(View view) {
    }

    /* JADX INFO: renamed from: n */
    public void mo1283n(View view) {
    }

    /* JADX INFO: renamed from: t */
    public void mo2817t(mn0 mn0Var) {
    }

    /* JADX INFO: renamed from: u */
    public void mo2818u(jx1[] jx1VarArr) {
    }

    /* JADX INFO: renamed from: v */
    public void mo2819v(fw4 fw4Var) {
    }

    /* JADX INFO: renamed from: w */
    public void mo2820w(jx1 jx1Var) {
    }

    /* JADX INFO: renamed from: x */
    public void mo2821x(int i) {
    }

    /* JADX INFO: renamed from: y */
    public void mo2822y(Rect[][] rectArr) {
    }

    /* JADX INFO: renamed from: z */
    public void mo2823z(Rect[][] rectArr) {
    }
}
