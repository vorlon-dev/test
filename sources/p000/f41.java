package p000;

import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthUser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f41 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f4765b;

    public /* synthetic */ f41(og1 og1Var, String str) {
        this.f4764a = 2;
        this.f4765b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f4764a;
        String str = this.f4765b;
        switch (i) {
            case 0:
                return FlutterFirebaseAuthUser.updatePassword$lambda$0(str, (m21) obj);
            case 1:
                return FlutterFirebaseAuthUser.updateEmail$lambda$0(str, (m21) obj);
            case 2:
                xq2 xq2Var = (xq2) obj;
                xq2Var.m11371e(og1.f11807d, str);
                og1.m8126d(xq2Var, str);
                return null;
            default:
                ey1 ey1Var = (ey1) obj;
                ey1Var.getClass();
                return o74.m8004y1(str, ey1Var);
        }
    }

    public /* synthetic */ f41(String str, int i) {
        this.f4764a = i;
        this.f4765b = str;
    }
}
