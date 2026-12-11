package p000;

import java.io.IOException;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y73 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ e83 f19469a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f19470b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y73(e83 e83Var, List<g73> list, Continuation<? super y73> continuation) {
        super(2, continuation);
        this.f19469a = e83Var;
        this.f19470b = list;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new y73(this.f19469a, this.f19470b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((y73) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        vn3 vn3Var = vn3.f17774a;
        e83 e83Var = this.f19469a;
        uk1 uk1Var = e83Var.f4147a;
        vn3Var.getClass();
        ((ch0) uk1Var).m1955a().m2848b("outcome", "name = \"os__session_duration\" AND (session_time = 0 OR session_time IS NULL)", null);
        AbstractC2606oe.m8066U(((ch0) e83Var.f4147a).m1955a(), "outcome", null, null, null, null, null, new x73(e83Var, this.f19470b), 254);
        return Unit.INSTANCE;
    }
}
