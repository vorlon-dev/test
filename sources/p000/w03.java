package p000;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w03 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public static final w03 f18004a = new w03();

    public w03() {
        super(1);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        zo1 zo1Var = (zo1) obj;
        zo1Var.getClass();
        a01.Companion.getClass();
        try {
            a01.f6f = FirebaseAnalytics.class;
            return new a01((ck1) zo1Var.mo3527a(ck1.class), (g60) zo1Var.mo3527a(g60.class), (mp1) zo1Var.mo3527a(mp1.class));
        } catch (ClassNotFoundException unused) {
            return new wt2();
        }
    }
}
