package p000;

import com.onesignal.core.activities.PermissionsActivity;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class na3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f11074a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PermissionsActivity f11075b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(PermissionsActivity permissionsActivity, Continuation<? super na3> continuation) {
        super(2, continuation);
        this.f11075b = permissionsActivity;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new na3(this.f11075b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((na3) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f11074a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            int i2 = PermissionsActivity.f3034b;
            PermissionsActivity permissionsActivity = this.f11075b;
            jl3 jl3Var = permissionsActivity.m2603i().f14669e;
            ma3 ma3Var = new ma3(permissionsActivity, null);
            this.f11074a = 1;
            int i3 = p31.f13104a;
            Object objCollect = oq4.m8589b(new C3018xw(new o31(ma3Var, null), jl3Var, jr0.f8629a, -2, EnumC2805ss.f15665a), 0).collect(ju2.f8714a, this);
            if (objCollect != vz1.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect != vz1.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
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
