package p000;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y65 extends d75 {

    /* JADX INFO: renamed from: b */
    public static final y65 f19452b = new y65(f75.f4873a);

    /* JADX INFO: renamed from: a */
    public final AtomicReference f19453a;

    public y65(d75 d75Var) {
        this.f19453a = new AtomicReference(d75Var);
    }

    @Override // p000.d75
    /* JADX INFO: renamed from: a */
    public final void mo2922a(String str, Level level, boolean z) {
        ((d75) this.f19453a.get()).mo2922a(str, level, z);
    }

    @Override // p000.d75
    /* JADX INFO: renamed from: b */
    public final s75 mo2923b() {
        return ((d75) this.f19453a.get()).mo2923b();
    }

    @Override // p000.d75
    /* JADX INFO: renamed from: c */
    public final g36 mo2924c() {
        return ((d75) this.f19453a.get()).mo2924c();
    }
}
