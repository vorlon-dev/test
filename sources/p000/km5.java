package p000;

import com.google.firebase.auth.internal.C0620b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class km5 {

    /* JADX INFO: renamed from: c */
    public static final km5 f9352c = new km5();

    /* JADX INFO: renamed from: a */
    public final xk5 f9353a;

    /* JADX INFO: renamed from: b */
    public final C0620b f9354b;

    public km5() {
        xk5 xk5Var = xk5.f19040d;
        if (C0620b.f2689c == null) {
            C0620b c0620b = new C0620b();
            c0620b.f2690a = false;
            C0620b.f2689c = c0620b;
        }
        C0620b c0620b2 = C0620b.f2689c;
        this.f9353a = xk5Var;
        this.f9354b = c0620b2;
    }

    /* JADX INFO: renamed from: a */
    public final void m6882a(y61 y61Var) {
        xk5 xk5Var = this.f9353a;
        xk5Var.getClass();
        xk5.m11345d(y61Var.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        xk5Var.f19042b = 0L;
    }
}
