package p000;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ta2 implements zj1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pa2 f15992a;

    public ta2(pa2 pa2Var) {
        this.f15992a = pa2Var;
    }

    @Override // p000.zj1
    /* JADX INFO: renamed from: a */
    public final void mo3043a(Activity activity) {
        activity.getClass();
        if (activity instanceof PermissionsActivity) {
            return;
        }
        pa2 pa2Var = this.f15992a;
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) pa2Var.f13282b).f3042a.m9400e(this);
        C1304d8 c1304d8 = C1304d8.f3501a;
        String string = activity.getString(C1261R.string.location_permission_name_for_title);
        string.getClass();
        String string2 = activity.getString(C1261R.string.location_permission_settings_message);
        string2.getClass();
        xa2 xa2Var = new xa2(pa2Var, activity);
        c1304d8.getClass();
        C1304d8.m2926a(activity, string, string2, xa2Var);
    }

    @Override // p000.zj1
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
