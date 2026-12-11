package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fz2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f5474a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yl3 f5475b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz2(String str, yl3 yl3Var) {
        super(1);
        this.f5474a = str;
        this.f5475b = yl3Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        if (bh0Var.f1537a.moveToFirst()) {
            String str = "Notification notValidOrDuplicated with id duplicated, duplicate FCM message received, skip processing of " + this.f5474a;
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, str, null);
            this.f5475b.f19827a = true;
        }
        return Unit.INSTANCE;
    }
}
