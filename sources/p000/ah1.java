package p000;

import com.huawei.hms.location.FusedLocationProviderClient;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ah1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f321a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FusedLocationProviderClient f322b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bm3 f323c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(FusedLocationProviderClient fusedLocationProviderClient, bm3 bm3Var, Continuation<? super ah1> continuation) {
        super(1, continuation);
        this.f322b = fusedLocationProviderClient;
        this.f323c = bm3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new ah1(this.f322b, this.f323c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((ah1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f321a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            nt4 nt4Var = new nt4();
            this.f322b.getLastLocation().addOnSuccessListener(new yg1()).addOnFailureListener(new zg1());
            this.f321a = 1;
            if (nt4Var.f11356a.receive(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }
}
