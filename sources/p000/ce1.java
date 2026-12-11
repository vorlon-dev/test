package p000;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zabs;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ce1 extends de1 {

    /* JADX INFO: renamed from: d */
    public static final Object f2195d = new Object();

    /* JADX INFO: renamed from: e */
    public static final ce1 f2196e = new ce1();

    /* JADX INFO: renamed from: c */
    public by0 f2197c;

    /* JADX INFO: renamed from: e */
    public static AlertDialog m1923e(Activity activity, int i, i45 i45Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(f45.m3538b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i == 1) {
            string = resources.getString(C1261R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(C1261R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(C1261R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, i45Var);
        }
        String strM3537a = f45.m3537a(activity, i);
        if (strM3537a != null) {
            builder.setTitle(strM3537a);
        }
        Log.w("GoogleApiAvailability", n32.m7629e(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX INFO: renamed from: i */
    public static zabs m1924i(Context context, p35 p35Var) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabs zabsVar = new zabs(p35Var);
        ym4.m11668A(context, zabsVar, intentFilter);
        zabsVar.zaa(context);
        if (oe1.m8112b(context)) {
            return zabsVar;
        }
        p35Var.mo1323a();
        zabsVar.zab();
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static void m1925j(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof y61) {
                q71 supportFragmentManager = ((y61) activity).getSupportFragmentManager();
                ca4 ca4Var = new ca4();
                lh0.m7229l(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                ca4Var.f2142D = alertDialog;
                if (onCancelListener != null) {
                    ca4Var.f2143E = onCancelListener;
                }
                ca4Var.f14876A = false;
                ca4Var.f14877B = true;
                supportFragmentManager.getClass();
                C2799sm c2799sm = new C2799sm(supportFragmentManager);
                c2799sm.f15570o = true;
                c2799sm.m9872e(0, ca4Var, str);
                c2799sm.m9871d(false);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        os0 os0Var = new os0();
        lh0.m7229l(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        os0Var.f12883a = alertDialog;
        if (onCancelListener != null) {
            os0Var.f12884b = onCancelListener;
        }
        os0Var.show(fragmentManager, str);
    }

    @Override // p000.de1
    /* JADX INFO: renamed from: b */
    public final int mo1926b(Context context) {
        return m3058c(context, de1.f3608a);
    }

    /* JADX INFO: renamed from: d */
    public final void m1927d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogM1923e = m1923e(googleApiActivity, i, new i45(super.m3057a(i, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogM1923e == null) {
            return;
        }
        m1925j(googleApiActivity, alertDialogM1923e, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX INFO: renamed from: f */
    public final void m1928f(Activity activity, d72 d72Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogM1923e = m1923e(activity, i, new i45(super.m3057a(i, activity, "d"), d72Var, 1), onCancelListener);
        if (alertDialogM1923e == null) {
            return;
        }
        m1925j(activity, alertDialogM1923e, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    /* JADX INFO: renamed from: g */
    public final void m1929g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", vc4.m10662o(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new b45(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM3541e = i == 6 ? f45.m3541e(context, "common_google_play_services_resolution_required_title") : f45.m3537a(context, i);
        if (strM3541e == null) {
            strM3541e = context.getResources().getString(C1261R.string.common_google_play_services_notification_ticker);
        }
        String strM3540d = (i == 6 || i == 19) ? f45.m3540d(context, "common_google_play_services_resolution_required_text", f45.m3539c(context)) : f45.m3538b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        lh0.m7228k(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        bv2 bv2Var = new bv2(context, null);
        bv2Var.f1785s = true;
        bv2Var.m1655d(16, true);
        bv2Var.f1771e = bv2.m1652b(strM3541e);
        av2 av2Var = new av2(0);
        av2Var.f1126b = bv2.m1652b(strM3540d);
        bv2Var.m1658g(av2Var);
        PackageManager packageManager = context.getPackageManager();
        if (yk3.f19817k == null) {
            yk3.f19817k = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean zBooleanValue = yk3.f19817k.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            bv2Var.f1765A.icon = i3;
            bv2Var.f1776j = 2;
            if (yk3.m11649l(context)) {
                bv2Var.f1768b.add(new xu2(resources.getString(C1261R.string.common_open_on_phone), 2131165314, pendingIntent));
            } else {
                bv2Var.f1773g = pendingIntent;
            }
        } else {
            bv2Var.f1765A.icon = R.drawable.stat_sys_warning;
            bv2Var.f1765A.tickerText = bv2.m1652b(resources.getString(C1261R.string.common_google_play_services_notification_ticker));
            bv2Var.f1765A.when = System.currentTimeMillis();
            bv2Var.f1773g = pendingIntent;
            bv2Var.f1772f = bv2.m1652b(strM3540d);
        }
        if (pd6.m8834A()) {
            lh0.m7230m(pd6.m8834A());
            synchronized (f2195d) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(C1261R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            bv2Var.f1789w = "com.google.android.gms.availability";
        }
        Notification notificationM1653a = bv2Var.m1653a();
        if (i == 1 || i == 2 || i == 3) {
            oe1.f11775a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationM1653a);
    }

    /* JADX INFO: renamed from: h */
    public final void m1930h(Context context, n60 n60Var, boolean z) {
        Integer num = n60Var.f10991e;
        int iIntValue = num == null ? -1 : num.intValue();
        d35 d35Var = new d35(iIntValue, n60Var.f10988b, System.currentTimeMillis(), context.getPackageName(), z);
        if (this.f2197c == null) {
            this.f2197c = new by0(context, null, by0.f1853m, InterfaceC2596o9.f11668g, ae1.f230c);
        }
        by0 by0Var = this.f2197c;
        by0Var.getClass();
        nc4 nc4VarM7717b = nc4.m7717b();
        nc4VarM7717b.f11097a = new sw0[]{yk3.f19811e};
        nc4VarM7717b.f11098b = false;
        nc4VarM7717b.f11100d = new kd1(d35Var, 26);
        by0Var.m1432b(2, nc4VarM7717b.m7718a());
    }
}
