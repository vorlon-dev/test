package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pr3 extends w95 {
    @Override // p000.w95
    /* JADX INFO: renamed from: l */
    public final void mo8932l(w04 w04Var, float f, float f2) {
        w04Var.m10795d(f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        s04 s04Var = new s04(0.0f, 0.0f, f3, f3);
        s04Var.f15115f = 180.0f;
        s04Var.f15116g = 90.0f;
        w04Var.f18010f.add(s04Var);
        q04 q04Var = new q04(s04Var);
        w04Var.m10792a(180.0f);
        w04Var.f18011g.add(q04Var);
        w04Var.f18008d = 270.0f;
        float f4 = (0.0f + f3) * 0.5f;
        float f5 = (f3 - 0.0f) / 2.0f;
        w04Var.f18006b = (((float) Math.cos(Math.toRadians(270.0d))) * f5) + f4;
        w04Var.f18007c = (f5 * ((float) Math.sin(Math.toRadians(270.0d)))) + f4;
    }
}
