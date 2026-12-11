package p000;

import android.os.Bundle;
import com.onesignal.core.activities.PermissionsActivity;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oa3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f11687a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PermissionsActivity f11688b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa3(PermissionsActivity permissionsActivity, Continuation<? super oa3> continuation) {
        super(2, continuation);
        this.f11688b = permissionsActivity;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new oa3(this.f11688b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((oa3) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f11687a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            int i2 = PermissionsActivity.f3034b;
            PermissionsActivity permissionsActivity = this.f11688b;
            if (permissionsActivity.m2603i().f14671g == null) {
                Bundle extras = permissionsActivity.getIntent().getExtras();
                this.f11687a = 1;
                if (PermissionsActivity.m2602h(permissionsActivity, extras, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
