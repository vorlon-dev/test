package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h63 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f6389a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z53 f6390b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f6391c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h63(z53 z53Var, boolean z, Continuation<? super h63> continuation) {
        super(1, continuation);
        this.f6390b = z53Var;
        this.f6391c = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new h63(this.f6390b, this.f6391c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((h63) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Exception {
        ArrayList arrayList;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f6389a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            z53 z53Var = this.f6390b;
            this.f6389a = 1;
            Object objAwait = z53Var.f20325D.await(this);
            if (objAwait != vz1.getCOROUTINE_SUSPENDED()) {
                objAwait = Unit.INSTANCE;
            }
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        if (this.f6391c) {
            z53 z53Var2 = this.f6390b;
            synchronized (z53Var2.f20335x) {
                try {
                    ArrayList arrayList2 = z53Var2.f20335x;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (((z53.C3077c) obj2).f20340a.getExternalId() == null) {
                            arrayList3.add(obj2);
                        }
                    }
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        ((z53.C3077c) it.next()).m11894a(new s63(false, null, null, null, 14, null));
                    }
                    z53Var2.f20335x.removeAll(arrayList3);
                    Iterator it2 = z53Var2.f20335x.iterator();
                    while (it2.hasNext()) {
                        v53 v53Var = ((z53.C3077c) it2.next()).f20340a;
                        if ((v53Var instanceof be2) && ((be2) v53Var).getExistingOnesignalId() != null) {
                            String str = "OperationRepo: cleared existingOnesignalId on LoginUserOperation (was " + ((be2) v53Var).getExistingOnesignalId() + ')';
                            qd2 qd2Var = qd2.f14085a;
                            qd2.m9188c(gc2.DEBUG, str, null);
                            fm2.m3678D((be2) v53Var, "existingOnesignalId", null, null, 12);
                        }
                    }
                    String str2 = "OperationRepo: removeOperationsWithoutExternalId removed " + arrayList3.size() + " of " + (arrayList3.size() + z53Var2.f20335x.size()) + " operations";
                    qd2 qd2Var2 = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, str2, null);
                    arrayList = new ArrayList(j10.m6215t0(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((z53.C3077c) it3.next()).f20340a.getId());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                z53Var2.f20327a.m7280l((String) it4.next(), "NORMAL");
            }
        }
        this.f6390b.m11889g();
        return Unit.INSTANCE;
    }
}
