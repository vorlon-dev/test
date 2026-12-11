package p000;

import com.onesignal.core.activities.PermissionsActivity;
import com.zen.music.zenmusic.C1261R;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ma3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f10434a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PermissionsActivity f10435b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma3(PermissionsActivity permissionsActivity, Continuation<? super ma3> continuation) {
        super(2, continuation);
        this.f10435b = permissionsActivity;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        ma3 ma3Var = new ma3(this.f10435b, continuation);
        ma3Var.f10434a = ((Boolean) obj).booleanValue();
        return ma3Var;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((ma3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        if (this.f10434a) {
            int i = PermissionsActivity.f3034b;
            PermissionsActivity permissionsActivity = this.f10435b;
            permissionsActivity.finish();
            permissionsActivity.overridePendingTransition(C1261R.anim.onesignal_fade_in, C1261R.anim.onesignal_fade_out);
        }
        return Unit.INSTANCE;
    }
}
