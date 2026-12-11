package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: f6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1427f6 extends AbstractC0510c6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4842a;

    public /* synthetic */ C1427f6(int i) {
        this.f4842a = i;
    }

    @Override // p000.AbstractC0510c6
    /* JADX INFO: renamed from: a */
    public final Intent mo1837a(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f4842a) {
            case 0:
                String str = (String) obj;
                str.getClass();
                C1345e6.Companion.getClass();
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str});
                intentPutExtra.getClass();
                return intentPutExtra;
            default:
                iy1 iy1Var = (iy1) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = iy1Var.f7613b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        iy1Var = new iy1(iy1Var.f7612a, null, iy1Var.f7614c, iy1Var.f7615d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", iy1Var);
                if (q71.m9101J(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
        }
    }

    @Override // p000.AbstractC0510c6
    /* JADX INFO: renamed from: b */
    public r55 mo1838b(Context context, Object obj) {
        switch (this.f4842a) {
            case 0:
                String str = (String) obj;
                str.getClass();
                if (ym4.m11690e(context, str) == 0) {
                    return new r55(Boolean.TRUE, 4);
                }
                return null;
            default:
                return super.mo1838b(context, obj);
        }
    }

    @Override // p000.AbstractC0510c6
    /* JADX INFO: renamed from: c */
    public final Object mo1839c(Intent intent, int i) {
        switch (this.f4842a) {
            case 0:
                if (intent == null || i != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                boolean z = false;
                if (intArrayExtra != null) {
                    for (int i2 : intArrayExtra) {
                        if (i2 == 0) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                return new C0010a6(intent, i);
        }
    }
}
