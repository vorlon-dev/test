package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mx2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public static final mx2 f10860a = new mx2();

    public mx2() {
        super(1);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        exc.getClass();
        if (exc instanceof C2924vm) {
            StringBuilder sb = new StringBuilder("Notification opened confirmation failed with statusCode: ");
            C2924vm c2924vm = (C2924vm) exc;
            sb.append(c2924vm.f17760a);
            sb.append(" response: ");
            sb.append(c2924vm.f17761b);
            String string = sb.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, string, null);
        } else {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.INFO, "Unexpected error in notification opened confirmation", exc);
        }
        return Unit.INSTANCE;
    }
}
