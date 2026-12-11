package p000;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.zen.music.zenmusic.C1261R;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oy2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f13004a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ iy2 f13005b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f13006c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy2(iy2 iy2Var, boolean z, Continuation<? super oy2> continuation) {
        super(1, continuation);
        this.f13005b = iy2Var;
        this.f13006c = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new oy2(this.f13005b, this.f13006c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((oy2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f13004a;
        if (i != 0) {
            if (i == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        iy2 iy2Var = this.f13005b;
        if (iy2Var.f7618C) {
            ko3 ko3Var = (ko3) iy2Var.f7620b;
            boolean z = this.f13006c;
            ko3Var.f9363c = z;
            ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ko3Var.f9361a).m2604a(new ko3.C2423a(ko3Var, "NOTIFICATION", "android.permission.POST_NOTIFICATIONS", iy2.class, z));
        } else {
            ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) iy2Var.f7619a;
            Activity activity = viewTreeObserverOnGlobalLayoutListenerC1093a.f3047f;
            if (activity == null || (activity instanceof PermissionsActivity)) {
                viewTreeObserverOnGlobalLayoutListenerC1093a.m2604a(new sy2(iy2Var));
            } else {
                C1304d8 c1304d8 = C1304d8.f3501a;
                String string = activity.getString(C1261R.string.notification_permission_name_for_title);
                string.getClass();
                String string2 = activity.getString(C1261R.string.notification_permission_settings_message);
                string2.getClass();
                uy2 uy2Var = new uy2(iy2Var, activity);
                c1304d8.getClass();
                C1304d8.m2926a(activity, string, string2, uy2Var);
            }
        }
        pt4 pt4Var = iy2Var.f7624f;
        this.f13004a = 1;
        Object objReceive = pt4Var.f13669a.receive(this);
        return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
    }
}
