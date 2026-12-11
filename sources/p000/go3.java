package p000;

import android.app.Activity;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class go3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ko3.C2423a f6053a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fh1 f6054b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Activity f6055c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go3(ko3.C2423a c2423a, fh1 fh1Var, Activity activity) {
        super(0);
        this.f6053a = c2423a;
        this.f6054b = fh1Var;
        this.f6055c = activity;
    }

    @Override // p000.l91
    public final Object invoke() {
        Object objM1370i;
        try {
            objM1370i = Result.m12273constructorimpl(Boolean.valueOf(this.f6054b.m3619c(this.f6055c)));
        } catch (Throwable th) {
            objM1370i = ba0.m1370i(th);
        }
        boolean zM12279isFailureimpl = Result.m12279isFailureimpl(objM1370i);
        ko3.C2423a c2423a = this.f6053a;
        if (zM12279isFailureimpl) {
            String strM1379r = ba0.m1379r(new StringBuilder("Host permission prompt failed for "), c2423a.f9369b, '.');
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(objM1370i);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, strM1379r, thM12276exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m12279isFailureimpl(objM1370i)) {
            objM1370i = bool;
        }
        if (!((Boolean) objM1370i).booleanValue()) {
            c2423a.m6885c();
        }
        return Unit.INSTANCE;
    }
}
