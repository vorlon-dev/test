package p000;

import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ky0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qy0 f9533a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f9534b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky0(qy0 qy0Var, String str, Continuation<? super ky0> continuation) {
        super(2, continuation);
        this.f9533a = qy0Var;
        this.f9534b = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ky0(this.f9533a, this.f9534b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ky0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        String str = this.f9534b;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        try {
            qy0 qy0Var = this.f9533a;
            int i = qy0.f14449c;
            String str2 = "FileLogStore: delete id=" + str + " deleted=" + new File(qy0Var.m9418e(), str).delete();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, str2, null);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            StringBuilder sbM7642r = n32.m7642r("FileLogStore: delete failed id=", str, ": ");
            sbM7642r.append(th.getMessage());
            qd2.m9189d(sbM7642r.toString());
        }
        return Unit.INSTANCE;
    }
}
