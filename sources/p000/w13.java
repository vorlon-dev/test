package p000;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w13 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public Iterator f18016a;

    /* JADX INFO: renamed from: b */
    public ic2 f18017b;

    /* JADX INFO: renamed from: c */
    public int f18018c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f18019d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ im1 f18020e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ t13 f18021f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w13(List<ic2> list, im1 im1Var, t13 t13Var, Continuation<? super w13> continuation) {
        super(2, continuation);
        this.f18019d = list;
        this.f18020e = im1Var;
        this.f18021f = t13Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new w13(this.f18019d, this.f18020e, this.f18021f, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((w13) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0042 -> B:13:0x0026). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        ic2 ic2Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f18018c;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            it = this.f18019d.iterator();
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ic2Var = this.f18017b;
            it = this.f18016a;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                String str = "failed to emit " + ic2Var.f7124b + ": " + e2.getMessage();
                t13.C2818a c2818a = t13.Companion;
                this.f18021f.m9927d(str);
            }
        }
        while (it.hasNext()) {
            ic2Var = (ic2) it.next();
            im1 im1Var = this.f18020e;
            this.f18016a = it;
            this.f18017b = ic2Var;
            this.f18018c = 1;
            if (im1Var.mo4970a(ic2Var, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
