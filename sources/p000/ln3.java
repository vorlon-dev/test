package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ln3 extends fm2 {

    /* JADX INFO: renamed from: ln3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2478a extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C2478a f10095a = new C2478a();

        public C2478a() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln3(fm2 fm2Var, String str) {
        super(fm2Var, str);
        fm2Var.getClass();
        str.getClass();
    }

    public final gc2 getLogLevel() {
        Enum r1 = null;
        Object objM3693k = m3693k("logLevel", null);
        if (objM3693k != null) {
            if (objM3693k instanceof gc2) {
                r1 = (Enum) objM3693k;
            } else if (objM3693k instanceof String) {
                for (Enum r4 : gc2.values()) {
                    if (nz1.m7903b(r4.name(), objM3693k)) {
                        r1 = r4;
                        break;
                    }
                }
            } else {
                r1 = (gc2) objM3693k;
            }
        }
        return (gc2) r1;
    }

    public final boolean isEnabled() {
        return m3690f("isEnabled", C2478a.f10095a);
    }
}
