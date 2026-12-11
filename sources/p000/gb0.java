package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gb0 {

    /* JADX INFO: renamed from: a */
    public final C1466g5 f5733a;

    /* JADX INFO: renamed from: b */
    public final lx4 f5734b;

    public gb0(C1466g5 c1466g5, kz0 kz0Var) {
        this.f5733a = c1466g5;
        this.f5734b = new lx4(kz0Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m4108a(String str) {
        lx4 lx4Var = this.f5734b;
        synchronized (lx4Var) {
            if (!Objects.equals((String) lx4Var.f10256c, str)) {
                lx4.m7320K((kz0) lx4Var.f10255b, str, (String) lx4Var.f10257d);
                lx4Var.f10256c = str;
            }
        }
    }
}
