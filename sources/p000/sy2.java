package p000;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sy2 implements zj1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ iy2 f15751a;

    public sy2(iy2 iy2Var) {
        this.f15751a = iy2Var;
    }

    @Override // p000.zj1
    /* JADX INFO: renamed from: a */
    public final void mo3043a(Activity activity) {
        activity.getClass();
        if (activity instanceof PermissionsActivity) {
            return;
        }
        iy2 iy2Var = this.f15751a;
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) iy2Var.f7619a).f3042a.m9400e(this);
        C1304d8 c1304d8 = C1304d8.f3501a;
        String string = activity.getString(C1261R.string.notification_permission_name_for_title);
        string.getClass();
        String string2 = activity.getString(C1261R.string.notification_permission_settings_message);
        string2.getClass();
        uy2 uy2Var = new uy2(iy2Var, activity);
        c1304d8.getClass();
        C1304d8.m2926a(activity, string, string2, uy2Var);
    }

    @Override // p000.zj1
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
