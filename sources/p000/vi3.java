package p000;

import com.google.firebase.C0618a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vi3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0618a f17721a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ri3 f17722b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi3(C0618a c0618a, ri3 ri3Var) {
        super(0);
        this.f17721a = c0618a;
        this.f17722b = ri3Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        C0618a c0618a = this.f17721a;
        if (c0618a == null) {
            return null;
        }
        ri3.C2747a c2747a = ri3.Companion;
        ri3 ri3Var = this.f17722b;
        ri3Var.getClass();
        return new zv0.C3111b(ri3.m9513i(c0618a), new wi3(c0618a), new xi3(c0618a), new yi3(ri3Var));
    }
}
