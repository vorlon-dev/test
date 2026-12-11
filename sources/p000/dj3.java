package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class dj3 extends j84 implements po1 {

    /* JADX INFO: renamed from: b */
    public final qt0 f3740b;

    /* JADX INFO: renamed from: c */
    public fj3 f3741c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj3(b94 b94Var) {
        super(b94Var);
        b94Var.getClass();
        this.f3740b = new qt0();
        String strM6356a = m6356a();
        b94 b94Var2 = this.f8260a;
        this.f3741c = new fj3(strM6356a, b94Var2.getAddress(), b94Var2.getOptedIn() && b94Var2.getStatus() != o94.NO_PERMISSION && b94Var2.getRemoteDisabledReason() == 0);
    }
}
