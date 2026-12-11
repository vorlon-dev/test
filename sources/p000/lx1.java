package p000;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lx1 implements xl1 {

    /* JADX INFO: renamed from: a */
    public final lo1 f10239a;

    /* JADX INFO: renamed from: b */
    public final bb4 f10240b;

    /* JADX INFO: renamed from: lx1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2499a extends o52 implements l91 {
        public C2499a() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            lx1 lx1Var = lx1.this;
            String strM6409N = jd1.m6409N("PREFS_OS_INSTALL_ID", lx1Var.f10239a);
            if (strM6409N != null) {
                return UUID.fromString(strM6409N);
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            ((jf3) lx1Var.f10239a).m6472c("OneSignal", "PREFS_OS_INSTALL_ID", uuidRandomUUID.toString());
            return uuidRandomUUID;
        }
    }

    public lx1(lo1 lo1Var) {
        lo1Var.getClass();
        this.f10239a = lo1Var;
        this.f10240b = new bb4(new C2499a());
    }
}
