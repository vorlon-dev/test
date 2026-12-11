package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pv1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public ArrayList f13703a;

    /* JADX INFO: renamed from: b */
    public int f13704b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ uu1 f13705c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv1(uu1 uu1Var, Continuation<? super pv1> continuation) {
        super(1, continuation);
        this.f13705c = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new pv1(this.f13705c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((pv1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[LOOP:0: B:21:0x0062->B:23:0x0068, LOOP_END] */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        ArrayList arrayList;
        Iterator it;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f13704b;
        uu1 uu1Var = this.f13705c;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            vl1 vl1Var = uu1Var.f17247z;
            this.f13704b = 1;
            kj0 kj0Var = in0.f7320a;
            Object objM11678K = ym4.m11678K(cj0.f2297b, new tv1((rv1) vl1Var, null), this);
            if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                objM11678K = Unit.INSTANCE;
            }
            if (objM11678K != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            AbstractC2425a.m6890b(obj);
        } else {
            if (i != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = this.f13703a;
            AbstractC2425a.m6890b(obj);
        }
        arrayList.addAll((Collection) obj);
        it = uu1Var.f17229T.iterator();
        while (it.hasNext()) {
            ((at1) it.next()).f1086g = false;
        }
        return Unit.INSTANCE;
        ArrayList arrayList2 = uu1Var.f17229T;
        vl1 vl1Var2 = uu1Var.f17247z;
        this.f13703a = arrayList2;
        this.f13704b = 2;
        Object objM9668a = ((rv1) vl1Var2).m9668a(this);
        if (objM9668a != coroutine_suspended) {
            obj = objM9668a;
            arrayList = arrayList2;
            arrayList.addAll((Collection) obj);
            it = uu1Var.f17229T.iterator();
            while (it.hasNext()) {
                ((at1) it.next()).f1086g = false;
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
