package p000;

import android.util.Log;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v14 extends pa4 implements da1 {

    /* JADX INFO: renamed from: a */
    public int f17413a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ y21 f17414b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Throwable f17415c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ a24 f17416d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v14(a24 a24Var, Continuation continuation) {
        super(3, continuation);
        this.f17416d = a24Var;
    }

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        v14 v14Var = new v14(this.f17416d, (Continuation) obj3);
        v14Var.f17414b = (y21) obj;
        v14Var.f17415c = (Throwable) obj2;
        return v14Var.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f17413a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            y21 y21Var = this.f17414b;
            Throwable th = this.f17415c;
            iy3 iy3VarM9709a = this.f17416d.f38b.m9709a(null);
            fy3 fy3Var = new fy3(iy3VarM9709a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + iy3VarM9709a.f7633a);
            this.f17414b = null;
            this.f17413a = 1;
            if (y21Var.emit(fy3Var, this) == coroutine_suspended) {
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
