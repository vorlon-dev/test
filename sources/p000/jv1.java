package p000;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jv1 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ uu1 f8741a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv1(uu1 uu1Var) {
        super(1);
        this.f8741a = uu1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    @Override // p000.n91
    public final Object invoke(Object obj) {
        boolean z;
        at1 at1Var = (at1) obj;
        at1Var.getClass();
        uu1 uu1Var = this.f8741a;
        if (((kl4) uu1Var.f17211B).m6867a(at1Var)) {
            Date date = at1Var.f1089j;
            z = (date == null ? false : date.before(new Date())) || uu1Var.f17223N.contains(at1Var.f1080a);
        }
        return Boolean.valueOf(z);
    }
}
