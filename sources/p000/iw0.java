package p000;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class iw0 extends nk4 {

    /* JADX INFO: renamed from: L */
    public static final String[] f7565L = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: K */
    public final int f7566K;

    public iw0(int i) {
        this.f7566K = i;
    }

    /* JADX INFO: renamed from: H */
    public static void m5786H(uk4 uk4Var) {
        View view = uk4Var.f17061b;
        int visibility = view.getVisibility();
        HashMap map = uk4Var.f17060a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX INFO: renamed from: J */
    public static lt4 m5787J(uk4 uk4Var, uk4 uk4Var2) {
        lt4 lt4Var = new lt4();
        lt4Var.f10168a = false;
        lt4Var.f10169b = false;
        if (uk4Var != null) {
            HashMap map = uk4Var.f17060a;
            if (map.containsKey("android:visibility:visibility")) {
                lt4Var.f10170c = ((Integer) map.get("android:visibility:visibility")).intValue();
                lt4Var.f10172e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                lt4Var.f10170c = -1;
                lt4Var.f10172e = null;
            }
        } else {
            lt4Var.f10170c = -1;
            lt4Var.f10172e = null;
        }
        if (uk4Var2 != null) {
            HashMap map2 = uk4Var2.f17060a;
            if (map2.containsKey("android:visibility:visibility")) {
                lt4Var.f10171d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                lt4Var.f10173f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                lt4Var.f10171d = -1;
                lt4Var.f10173f = null;
            }
        } else {
            lt4Var.f10171d = -1;
            lt4Var.f10173f = null;
        }
        if (uk4Var != null && uk4Var2 != null) {
            int i = lt4Var.f10170c;
            int i2 = lt4Var.f10171d;
            if (i != i2 || lt4Var.f10172e != lt4Var.f10173f) {
                if (i != i2) {
                    if (i == 0) {
                        lt4Var.f10169b = false;
                        lt4Var.f10168a = true;
                        return lt4Var;
                    }
                    if (i2 == 0) {
                        lt4Var.f10169b = true;
                        lt4Var.f10168a = true;
                        return lt4Var;
                    }
                } else {
                    if (lt4Var.f10173f == null) {
                        lt4Var.f10169b = false;
                        lt4Var.f10168a = true;
                        return lt4Var;
                    }
                    if (lt4Var.f10172e == null) {
                        lt4Var.f10169b = true;
                        lt4Var.f10168a = true;
                        return lt4Var;
                    }
                }
            }
        } else {
            if (uk4Var == null && lt4Var.f10171d == 0) {
                lt4Var.f10169b = true;
                lt4Var.f10168a = true;
                return lt4Var;
            }
            if (uk4Var2 == null && lt4Var.f10170c == 0) {
                lt4Var.f10169b = false;
                lt4Var.f10168a = true;
            }
        }
        return lt4Var;
    }

    /* JADX INFO: renamed from: I */
    public final ObjectAnimator m5788I(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        bt4.f1727a.mo3449U(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, bt4.f1728b, f2);
        objectAnimatorOfFloat.addListener(new hw0(view));
        m7773a(new gw0(view, 0));
        return objectAnimatorOfFloat;
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: e */
    public final void mo5782e(uk4 uk4Var) {
        m5786H(uk4Var);
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: h */
    public final void mo5783h(uk4 uk4Var) {
        m5786H(uk4Var);
        uk4Var.f17060a.put("android:fade:transitionAlpha", Float.valueOf(bt4.f1727a.mo3448T(uk4Var.f17061b)));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (m5787J(m7782o(r3, false), m7783r(r3, false)).f10168a != false) goto L9;
     */
    @Override // p000.nk4
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator mo5784l(android.view.ViewGroup r18, p000.uk4 r19, p000.uk4 r20) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.iw0.mo5784l(android.view.ViewGroup, uk4, uk4):android.animation.Animator");
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: q */
    public final String[] mo5785q() {
        return f7565L;
    }

    @Override // p000.nk4
    /* JADX INFO: renamed from: s */
    public final boolean mo5789s(uk4 uk4Var, uk4 uk4Var2) {
        if (uk4Var == null && uk4Var2 == null) {
            return false;
        }
        if (uk4Var != null && uk4Var2 != null && uk4Var2.f17060a.containsKey("android:visibility:visibility") != uk4Var.f17060a.containsKey("android:visibility:visibility")) {
            return false;
        }
        lt4 lt4VarM5787J = m5787J(uk4Var, uk4Var2);
        if (lt4VarM5787J.f10168a) {
            return lt4VarM5787J.f10170c == 0 || lt4VarM5787J.f10171d == 0;
        }
        return false;
    }
}
