package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oa2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public static final oa2 f11686a = new oa2();

    public oa2() {
        super(1);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        zo1 zo1Var = (zo1) obj;
        zo1Var.getClass();
        jm0 jm0Var = (jm0) ((xk1) zo1Var.mo3527a(xk1.class));
        if (jm0Var.m6544a() == vk1.Android) {
            ab2.f188a.getClass();
            if (ab2.m309a()) {
                return new pd1((ck1) zo1Var.mo3527a(ck1.class), (gl1) zo1Var.mo3527a(gl1.class));
            }
        }
        if (jm0Var.m6544a() == vk1.Huawei) {
            ab2.f188a.getClass();
            if (ab2.m310b()) {
                return new xg1((ck1) zo1Var.mo3527a(ck1.class));
            }
        }
        return new y03();
    }
}
