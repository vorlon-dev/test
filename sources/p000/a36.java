package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a36 extends dc0 {

    /* JADX INFO: renamed from: j */
    public final w92 f67j;

    public a36(w92 w92Var, xp0 xp0Var) {
        m147D0(w92Var, xp0Var);
        this.f67j = w92Var;
    }

    /* JADX INFO: renamed from: D0 */
    public static void m147D0(w92 w92Var, xp0 xp0Var) {
        zm5 zm5Var = (zm5) w92Var.f18167d;
        if (zm5Var == zm5.f20635d || zm5Var == zm5.f20636e) {
            xp0.m11357j(xp0Var);
        }
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: B0 */
    public final Integer mo148B0() {
        return (Integer) this.f67j.f18169f;
    }

    /* JADX INFO: renamed from: E0 */
    public final e75 m149E0() {
        w92 w92Var = this.f67j;
        xm5 xm5Var = (xm5) w92Var.f18168e;
        Integer num = (Integer) w92Var.f18169f;
        xm5 xm5Var2 = (xm5) w92Var.f18168e;
        if (xm5Var.equals(xm5.f19067e)) {
            return e75.m3328a(new byte[0]);
        }
        if (xm5Var2.equals(xm5.f19065c)) {
            return c46.m1836b(num.intValue());
        }
        if (xm5Var2.equals(xm5.f19066d) || xm5Var2.equals(xm5.f19068f)) {
            return c46.m1835a(num.intValue());
        }
        nl5.m7797e("Unknown output prefix type");
        return null;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final um5 mo150w0() {
        w92 w92Var = this.f67j;
        return new y26((String) w92Var.f18165b, (xm5) w92Var.f18168e);
    }
}
