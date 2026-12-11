package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a50 extends AbstractC2691q6 {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ d50 f87h;

    public a50(d50 d50Var) {
        this.f87h = d50Var;
    }

    @Override // p000.AbstractC2691q6
    /* JADX INFO: renamed from: b */
    public final void mo172b(int i, AbstractC0510c6 abstractC0510c6, Object obj) {
        Bundle bundleExtra;
        int i2;
        abstractC0510c6.getClass();
        d50 d50Var = this.f87h;
        r55 r55VarMo1838b = abstractC0510c6.mo1838b(d50Var, obj);
        if (r55VarMo1838b != null) {
            new Handler(Looper.getMainLooper()).post(new z40(this, i, 0, r55VarMo1838b));
            return;
        }
        Intent intentMo1837a = abstractC0510c6.mo1837a(d50Var, obj);
        if (intentMo1837a.getExtras() != null) {
            Bundle extras = intentMo1837a.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentMo1837a.setExtrasClassLoader(d50Var.getClassLoader());
            }
        }
        if (intentMo1837a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentMo1837a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentMo1837a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo1837a.getAction())) {
            String[] stringArrayExtra = intentMo1837a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            ym4.m11669B(d50Var, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo1837a.getAction())) {
            d50Var.startActivityForResult(intentMo1837a, i, bundle);
            return;
        }
        iy1 iy1Var = (iy1) intentMo1837a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            iy1Var.getClass();
            i2 = i;
            try {
                d50Var.startIntentSenderForResult(iy1Var.f7612a, i2, iy1Var.f7613b, iy1Var.f7614c, iy1Var.f7615d, 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new z40(this, i2, 1, e));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }
}
