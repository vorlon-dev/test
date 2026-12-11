package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sa2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f15295a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pa2 f15296b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f15297c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f15298d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa2(pa2 pa2Var, String str, boolean z, Continuation<? super sa2> continuation) {
        super(1, continuation);
        this.f15296b = pa2Var;
        this.f15297c = str;
        this.f15298d = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new sa2(this.f15296b, this.f15297c, this.f15298d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((sa2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f15295a;
        if (i != 0) {
            if (i == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        pa2 pa2Var = this.f15296b;
        String str = this.f15297c;
        pa2Var.f13286f = str;
        ko3 ko3Var = (ko3) pa2Var.f13281a;
        boolean z = this.f15298d;
        ko3Var.f9363c = z;
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ko3Var.f9361a).m2604a(new ko3.C2423a(ko3Var, "LOCATION", str, pa2.class, z));
        pt4 pt4Var = pa2Var.f13283c;
        this.f15295a = 1;
        Object objReceive = pt4Var.f13669a.receive(this);
        return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
    }
}
