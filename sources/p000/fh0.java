package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface fh0 {
    /* JADX INFO: renamed from: a */
    void mo3614a(dh0 dh0Var);

    /* JADX INFO: renamed from: b */
    default void m3615b(zg0 zg0Var, Runnable runnable) {
        mo3614a(new dh0(zg0Var == null ? null : new kl5(zg0Var, 8), runnable));
    }

    /* JADX INFO: renamed from: c */
    void mo3616c();

    void start();
}
