package p000;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ne1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ le1 f11116a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne1(le1 le1Var, Continuation<? super ne1> continuation) {
        super(2, continuation);
        this.f11116a = le1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ne1(this.f11116a, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ne1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        final le1 le1Var = this.f11116a;
        final Activity activity = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) le1Var.f9847a).f3047f;
        if (activity == null) {
            return Unit.INSTANCE;
        }
        AndroidUtils.f3031a.getClass();
        String strM2594d = AndroidUtils.m2594d(activity, "onesignal_gms_missing_alert_text", "To receive push notifications please press 'Update' to enable 'Google Play services'.");
        String strM2594d2 = AndroidUtils.m2594d(activity, "onesignal_gms_missing_alert_button_update", "Update");
        String strM2594d3 = AndroidUtils.m2594d(activity, "onesignal_gms_missing_alert_button_skip", "Skip");
        new AlertDialog.Builder(activity).setMessage(strM2594d).setPositiveButton(strM2594d2, new DialogInterface.OnClickListener() { // from class: me1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                Activity activity2 = activity;
                le1.C2466a c2466a = le1.Companion;
                le1 le1Var2 = le1Var;
                le1Var2.getClass();
                try {
                    ce1 ce1Var = ce1.f2196e;
                    Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) le1Var2.f9847a).f3046e;
                    context.getClass();
                    PendingIntent activity3 = null;
                    Intent intentM3057a = ce1Var.m3057a(ce1Var.m3058c(context, de1.f3608a), activity2, null);
                    if (intentM3057a != null) {
                        activity3 = PendingIntent.getActivity(activity2, 9000, intentM3057a, 201326592);
                    }
                    if (activity3 != null) {
                        activity3.send();
                    }
                } catch (PendingIntent.CanceledException e) {
                    e.printStackTrace();
                }
            }
        }).setNegativeButton(strM2594d3, new DialogInterfaceOnClickListenerC3081z7(le1Var, 2)).setNeutralButton(AndroidUtils.m2594d(activity, "onesignal_gms_missing_alert_button_close", "Close"), (DialogInterface.OnClickListener) null).create().show();
        return Unit.INSTANCE;
    }
}
