package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class og2 implements pk2 {

    /* JADX INFO: renamed from: a */
    public pk2[] f11809a;

    @Override // p000.pk2
    public final boolean isSupported(Class cls) {
        for (pk2 pk2Var : this.f11809a) {
            if (pk2Var.isSupported(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.pk2
    public final tk3 messageInfoFor(Class cls) {
        for (pk2 pk2Var : this.f11809a) {
            if (pk2Var.isSupported(cls)) {
                return pk2Var.messageInfoFor(cls);
            }
        }
        a34.m138k("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }
}
