package p000;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uv4 extends cw4 {

    /* JADX INFO: renamed from: m */
    public static boolean f17278m = false;

    /* JADX INFO: renamed from: n */
    public static Method f17279n;

    /* JADX INFO: renamed from: o */
    public static Class f17280o;

    /* JADX INFO: renamed from: p */
    public static Field f17281p;

    /* JADX INFO: renamed from: q */
    public static Field f17282q;

    /* JADX INFO: renamed from: c */
    public final WindowInsets f17283c;

    /* JADX INFO: renamed from: d */
    public jx1[] f17284d;

    /* JADX INFO: renamed from: e */
    public jx1 f17285e;

    /* JADX INFO: renamed from: f */
    public fw4 f17286f;

    /* JADX INFO: renamed from: g */
    public jx1 f17287g;

    /* JADX INFO: renamed from: h */
    public int f17288h;

    /* JADX INFO: renamed from: i */
    public int f17289i;

    /* JADX INFO: renamed from: j */
    public int f17290j;

    /* JADX INFO: renamed from: k */
    public Rect[][] f17291k;

    /* JADX INFO: renamed from: l */
    public Rect[][] f17292l;

    public uv4(fw4 fw4Var, WindowInsets windowInsets) {
        super(fw4Var);
        this.f17285e = null;
        this.f17291k = new Rect[10][];
        this.f17292l = new Rect[10][];
        this.f17283c = windowInsets;
    }

    /* JADX INFO: renamed from: A */
    private mn0 m10500A(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.f3294a.f5432a.mo2816r()) {
            return mn0.m7541a(point.x, point.y, true, 0, 0, 0, 0);
        }
        or3 or3VarM6550a = jn0.m6550a(display, 0);
        or3 or3VarM6550a2 = jn0.m6550a(display, 1);
        or3 or3VarM6550a3 = jn0.m6550a(display, 2);
        or3 or3VarM6550a4 = jn0.m6550a(display, 3);
        return mn0.m7541a(point.x, point.y, false, or3VarM6550a != null ? or3VarM6550a.f12868b : 0, or3VarM6550a2 != null ? or3VarM6550a2.f12868b : 0, or3VarM6550a3 != null ? or3VarM6550a3.f12868b : 0, or3VarM6550a4 != null ? or3VarM6550a4.f12868b : 0);
    }

    /* JADX INFO: renamed from: B */
    private static List<Rect> m10501B(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[g36.m4024j(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    /* JADX INFO: renamed from: C */
    private Rect[] m10502C(jx1 jx1Var) {
        ArrayList arrayList = new ArrayList();
        int i = jx1Var.f8770a;
        int i2 = jx1Var.f8773d;
        int i3 = jx1Var.f8772c;
        int i4 = jx1Var.f8771b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, jx1Var.f8770a, this.f17289i));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.f17290j, i4));
        }
        if (i3 != 0) {
            int i5 = this.f17290j;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.f17289i));
        }
        if (i2 != 0) {
            int i6 = this.f17289i;
            arrayList.add(new Rect(0, i6 - i2, this.f17290j, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    /* JADX INFO: renamed from: D */
    private jx1 m10503D(int i, boolean z) {
        jx1 jx1VarM6611a = jx1.f8769e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                jx1 jx1VarM10508E = m10508E(i2, z);
                jx1VarM6611a = jx1.m6611a(Math.max(jx1VarM6611a.f8770a, jx1VarM10508E.f8770a), Math.max(jx1VarM6611a.f8771b, jx1VarM10508E.f8771b), Math.max(jx1VarM6611a.f8772c, jx1VarM10508E.f8772c), Math.max(jx1VarM6611a.f8773d, jx1VarM10508E.f8773d));
            }
        }
        return jx1VarM6611a;
    }

    /* JADX INFO: renamed from: G */
    private jx1 m10504G() {
        fw4 fw4Var = this.f17286f;
        return fw4Var != null ? fw4Var.f5432a.mo2810j() : jx1.f8769e;
    }

    /* JADX INFO: renamed from: H */
    private jx1 m10505H(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            a34.m138k("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!f17278m) {
            m10506J();
        }
        Method method = f17279n;
        if (method != null && f17280o != null && f17281p != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f17281p.get(f17282q.get(objInvoke));
                if (rect != null) {
                    return jx1.m6611a(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    private static void m10506J() {
        try {
            f17279n = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f17280o = cls;
            f17281p = cls.getDeclaredField("mVisibleInsets");
            f17282q = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f17281p.setAccessible(true);
            f17282q.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f17278m = true;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m10507L(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    /* JADX INFO: renamed from: E */
    public jx1 m10508E(int i, boolean z) {
        jx1 jx1VarMo2810j;
        int i2;
        jx1 jx1Var = jx1.f8769e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    jx1[] jx1VarArr = this.f17284d;
                    jx1VarMo2810j = jx1VarArr != null ? jx1VarArr[g36.m4024j(8)] : null;
                    if (jx1VarMo2810j != null) {
                        return jx1VarMo2810j;
                    }
                    jx1 jx1VarMo2812l = mo2812l();
                    jx1 jx1VarM10504G = m10504G();
                    int i3 = jx1VarMo2812l.f8773d;
                    if (i3 > jx1VarM10504G.f8773d) {
                        return jx1.m6611a(0, 0, 0, i3);
                    }
                    jx1 jx1Var2 = this.f17287g;
                    if (jx1Var2 != null && !jx1Var2.equals(jx1Var) && (i2 = this.f17287g.f8773d) > jx1VarM10504G.f8773d) {
                        return jx1.m6611a(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return mo2811k();
                    }
                    if (i == 32) {
                        return mo2809i();
                    }
                    if (i == 64) {
                        return mo2813m();
                    }
                    if (i == 128) {
                        fw4 fw4Var = this.f17286f;
                        kn0 kn0VarMo2808g = fw4Var != null ? fw4Var.f5432a.mo2808g() : mo2808g();
                        if (kn0VarMo2808g != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            return jx1.m6611a(i4 >= 28 ? p80.m8776l(kn0VarMo2808g.f9355a) : 0, i4 >= 28 ? p80.m8778n(kn0VarMo2808g.f9355a) : 0, i4 >= 28 ? p80.m8777m(kn0VarMo2808g.f9355a) : 0, i4 >= 28 ? p80.m8775k(kn0VarMo2808g.f9355a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    jx1 jx1VarM10504G2 = m10504G();
                    jx1 jx1VarMo2810j2 = mo2810j();
                    return jx1.m6611a(Math.max(jx1VarM10504G2.f8770a, jx1VarMo2810j2.f8770a), 0, Math.max(jx1VarM10504G2.f8772c, jx1VarMo2810j2.f8772c), Math.max(jx1VarM10504G2.f8773d, jx1VarMo2810j2.f8773d));
                }
                if ((this.f17288h & 2) == 0) {
                    jx1 jx1VarMo2812l2 = mo2812l();
                    fw4 fw4Var2 = this.f17286f;
                    jx1VarMo2810j = fw4Var2 != null ? fw4Var2.f5432a.mo2810j() : null;
                    int iMin = jx1VarMo2812l2.f8773d;
                    if (jx1VarMo2810j != null) {
                        iMin = Math.min(iMin, jx1VarMo2810j.f8773d);
                    }
                    return jx1.m6611a(jx1VarMo2812l2.f8770a, 0, jx1VarMo2812l2.f8772c, iMin);
                }
            }
        } else {
            if (z) {
                return jx1.m6611a(0, Math.max(m10504G().f8771b, mo2812l().f8771b), 0, 0);
            }
            if ((this.f17288h & 4) == 0) {
                return jx1.m6611a(0, mo2812l().f8771b, 0, 0);
            }
        }
        return jx1Var;
    }

    /* JADX INFO: renamed from: F */
    public jx1 mo1281F(int i) {
        return m10503D(i, true);
    }

    /* JADX INFO: renamed from: I */
    public boolean m10509I(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !m10508E(i, false).equals(jx1.f8769e);
    }

    /* JADX INFO: renamed from: K */
    public void m10510K(jx1 jx1Var) {
        this.f17287g = jx1Var;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: d */
    public void mo2807d(View view) {
        this.f17290j = view.getWidth();
        this.f17289i = view.getHeight();
        jx1 jx1VarM10505H = m10505H(view);
        if (jx1VarM10505H == null) {
            jx1VarM10505H = jx1.f8769e;
        }
        m10510K(jx1VarM10505H);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: e */
    public List<Rect> mo1667e(int i) {
        return m10501B(this.f17291k, i);
    }

    @Override // p000.cw4
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        uv4 uv4Var = (uv4) obj;
        return Objects.equals(this.f17287g, uv4Var.f17287g) && m10507L(this.f17288h, uv4Var.f17288h);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: f */
    public List<Rect> mo1668f(int i) {
        return m10501B(this.f17292l, i);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: h */
    public jx1 mo1282h(int i) {
        return m10503D(i, false);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: l */
    public final jx1 mo2812l() {
        if (this.f17285e == null) {
            WindowInsets windowInsets = this.f17283c;
            this.f17285e = jx1.m6611a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f17285e;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: n */
    public void mo1283n(View view) {
        m10500A(view);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: o */
    public void mo1669o() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iM4024j = g36.m4024j(i);
            this.f17291k[iM4024j] = m10502C(mo1282h(i));
            if (i != 8) {
                this.f17292l[iM4024j] = m10502C(mo1281F(i));
            }
        }
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: p */
    public fw4 mo2814p(int i, int i2, int i3, int i4) {
        tv4 nv4Var;
        fw4 fw4VarM3969c = fw4.m3969c(this.f17283c, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            nv4Var = new sv4(fw4VarM3969c);
        } else if (i5 >= 35) {
            nv4Var = new rv4(fw4VarM3969c);
        } else if (i5 >= 34) {
            nv4Var = new qv4(fw4VarM3969c);
        } else if (i5 >= 31) {
            nv4Var = new pv4(fw4VarM3969c);
        } else if (i5 >= 30) {
            nv4Var = new ov4(fw4VarM3969c);
        } else {
            nv4Var = i5 >= 29 ? new nv4(fw4VarM3969c) : new mv4(fw4VarM3969c);
        }
        nv4Var.mo7585e(fw4.m3968a(mo2812l(), i, i2, i3, i4));
        nv4Var.mo7584d(fw4.m3968a(mo2810j(), i, i2, i3, i4));
        return nv4Var.mo7583b();
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: r */
    public boolean mo2816r() {
        return this.f17283c.isRound();
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: s */
    public boolean mo1284s(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !m10509I(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: u */
    public void mo2818u(jx1[] jx1VarArr) {
        this.f17284d = jx1VarArr;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: v */
    public void mo2819v(fw4 fw4Var) {
        this.f17286f = fw4Var;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: x */
    public void mo2821x(int i) {
        this.f17288h = i;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: y */
    public void mo2822y(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f17291k = (Rect[][]) rectArr.clone();
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: z */
    public void mo2823z(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f17292l = (Rect[][]) rectArr.clone();
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: t */
    public void mo2817t(mn0 mn0Var) {
    }
}
