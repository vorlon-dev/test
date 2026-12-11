package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j36 implements InterfaceC2915ve {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8145a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8146b;

    public /* synthetic */ j36(Object obj, int i) {
        this.f8145a = i;
        this.f8146b = obj;
    }

    @Override // p000.InterfaceC2915ve
    public final ListenableFuture apply(Object obj) throws IOException {
        int i = this.f8145a;
        Object obj2 = this.f8146b;
        switch (i) {
            case 0:
                z36 z36Var = (z36) obj2;
                int i2 = ((pz5) obj).f13784a;
                if ((i2 == 29501 || i2 == 29537 || i2 == 29538 || i2 == 29539 || i2 == 29540 || i2 == 29541 || i2 == 29542 || i2 == 29543 || i2 == 29544) && !z36Var.f20288h.m6313b()) {
                    z36Var.m11879b();
                }
                return yq1.f19927b;
            case 1:
                j56 j56Var = (j56) obj2;
                j56Var.getClass();
                iu5 iu5Var = new iu5(j56Var, (n56) obj);
                um2 um2VarM1297a = j56Var.f8204a.m1297a();
                ql4 ql4Var = new ql4(iu5Var);
                um2VarM1297a.execute(ql4Var);
                return ql4Var;
            case 2:
                return va1.m10627e((ListenableFuture) ((y56) obj2).f19436e.get());
            case 3:
                return va1.m10626d(((eh2) obj2).apply(obj));
            case 4:
                return ((d86) obj2).f3519e.m292g();
            default:
                IOException iOException = (IOException) obj2;
                iOException.addSuppressed((IOException) obj);
                throw iOException;
        }
    }
}
