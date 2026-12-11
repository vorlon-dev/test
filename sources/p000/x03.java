package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x03 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public static final x03 f18643a = new x03();

    public x03() {
        super(1);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        zo1 zo1Var = (zo1) obj;
        zo1Var.getClass();
        xk1 xk1Var = (xk1) zo1Var.mo3527a(xk1.class);
        if (((jm0) xk1Var).m6544a() == vk1.Fire) {
            return new li3((ck1) zo1Var.mo3527a(ck1.class));
        }
        return ((jm0) xk1Var).m6544a() == vk1.Android ? new ri3((g60) zo1Var.mo3527a(g60.class), (ck1) zo1Var.mo3527a(ck1.class), (le1) zo1Var.mo3527a(le1.class), xk1Var) : new zi3(xk1Var, (ck1) zo1Var.mo3527a(ck1.class));
    }
}
