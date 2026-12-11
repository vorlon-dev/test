package p000;

import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fg0 extends pa4 implements da1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4990a = 1;

    /* JADX INFO: renamed from: b */
    public int f4991b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4992c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg0(tg0 tg0Var, Continuation continuation) {
        super(3, continuation);
        this.f4992c = tg0Var;
    }

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f4990a) {
            case 0:
                return new fg0((tg0) this.f4992c, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
            default:
                ((Boolean) obj2).getClass();
                fg0 fg0Var = new fg0(3, (Continuation) obj3);
                fg0Var.f4992c = (cz0) obj;
                return fg0Var.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        int i = 1;
        Continuation continuation = null;
        switch (this.f4990a) {
            case 0:
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i2 = this.f4991b;
                if (i2 == 0) {
                    AbstractC2425a.m6890b(obj);
                    tg0 tg0Var = (tg0) this.f4992c;
                    this.f4991b = 1;
                    if (tg0.m10014b(tg0Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i3 = this.f4991b;
                if (i3 == 0) {
                    AbstractC2425a.m6890b(obj);
                    cz0 cz0Var = (cz0) this.f4992c;
                    this.f4991b = 1;
                    if (!cz0Var.f3330c.get()) {
                        Object objM10178c = tx3.m10178c(cz0Var.f3328a, new ng0(cz0Var, continuation, i), this);
                        return objM10178c == coroutine_suspended2 ? coroutine_suspended2 : objM10178c;
                    }
                    C0522cg.m1953m("This scope has already been closed.");
                } else {
                    if (i3 == 1) {
                        AbstractC2425a.m6890b(obj);
                        return obj;
                    }
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    public /* synthetic */ fg0(int i, Continuation continuation) {
        super(i, continuation);
    }
}
