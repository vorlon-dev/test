package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class aw1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public fr2 f1153a;

    /* JADX INFO: renamed from: b */
    public bw1 f1154b;

    /* JADX INFO: renamed from: c */
    public d40 f1155c;

    /* JADX INFO: renamed from: d */
    public int f1156d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ d40 f1157e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f1158f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ bw1 f1159v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw1(d40 d40Var, Object obj, bw1 bw1Var, Continuation<? super aw1> continuation) {
        super(2, continuation);
        this.f1157e = d40Var;
        this.f1158f = obj;
        this.f1159v = bw1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new aw1(this.f1157e, this.f1158f, this.f1159v, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((aw1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        bw1 bw1Var;
        Object obj2;
        fr2 fr2Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f1156d;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            d40 d40Var = this.f1157e;
            if (!((c22) d40Var).isCompleted()) {
                ((e40) d40Var).m1801z(this.f1158f);
            }
            bw1Var = this.f1159v;
            fr2 fr2Var2 = bw1Var.f1800a;
            this.f1153a = fr2Var2;
            this.f1154b = bw1Var;
            this.f1155c = d40Var;
            this.f1156d = 1;
            if (fr2Var2.m3855d(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = d40Var;
            fr2Var = fr2Var2;
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj3 = this.f1155c;
            bw1Var = this.f1154b;
            fr2Var = this.f1153a;
            AbstractC2425a.m6890b(obj);
            obj2 = obj3;
        }
        try {
            if (bw1Var.f1801b == obj2) {
                bw1Var.f1801b = null;
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            fr2Var.m3857f(null);
        }
    }
}
