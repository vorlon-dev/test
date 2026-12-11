package p000;

import android.content.Intent;
import android.os.Bundle;
import com.onesignal.core.activities.PermissionsActivity;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pa3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f13287a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PermissionsActivity f13288b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Intent f13289c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa3(PermissionsActivity permissionsActivity, Intent intent, Continuation<? super pa3> continuation) {
        super(2, continuation);
        this.f13288b = permissionsActivity;
        this.f13289c = intent;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new pa3(this.f13288b, this.f13289c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((pa3) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f13287a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            Bundle extras = this.f13289c.getExtras();
            this.f13287a = 1;
            if (PermissionsActivity.m2602h(this.f13288b, extras, this) == coroutine_suspended) {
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
