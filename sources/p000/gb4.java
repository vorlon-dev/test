package p000;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gb4 implements zw4, ut0 {

    /* JADX INFO: renamed from: y */
    public static final String f5748y = xc2.m11247j("SystemFgDispatcher");

    /* JADX INFO: renamed from: a */
    public final ix4 f5749a;

    /* JADX INFO: renamed from: b */
    public final jf4 f5750b;

    /* JADX INFO: renamed from: c */
    public final Object f5751c = new Object();

    /* JADX INFO: renamed from: d */
    public gx4 f5752d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f5753e;

    /* JADX INFO: renamed from: f */
    public final HashMap f5754f;

    /* JADX INFO: renamed from: v */
    public final HashSet f5755v;

    /* JADX INFO: renamed from: w */
    public final jf4 f5756w;

    /* JADX INFO: renamed from: x */
    public SystemForegroundService f5757x;

    public gb4(Context context) {
        ix4 ix4VarM5792b = ix4.m5792b(context);
        this.f5749a = ix4VarM5792b;
        this.f5750b = ix4VarM5792b.f7592d;
        this.f5752d = null;
        this.f5753e = new LinkedHashMap();
        this.f5755v = new HashSet();
        this.f5754f = new HashMap();
        this.f5756w = new jf4(ix4VarM5792b.f7598j, this);
        ix4VarM5792b.f7594f.m7194a(this);
    }

    /* JADX INFO: renamed from: a */
    public static Intent m4114a(Context context, gx4 gx4Var, s51 s51Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", s51Var.f15198a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", s51Var.f15199b);
        intent.putExtra("KEY_NOTIFICATION", s51Var.f15200c);
        intent.putExtra("KEY_WORKSPEC_ID", gx4Var.f6232a);
        intent.putExtra("KEY_GENERATION", gx4Var.f6233b);
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public static Intent m4115c(Context context, gx4 gx4Var, s51 s51Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", gx4Var.f6232a);
        intent.putExtra("KEY_GENERATION", gx4Var.f6233b);
        intent.putExtra("KEY_NOTIFICATION_ID", s51Var.f15198a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", s51Var.f15199b);
        intent.putExtra("KEY_NOTIFICATION", s51Var.f15200c);
        return intent;
    }

    @Override // p000.zw4
    /* JADX INFO: renamed from: b */
    public final void mo1187b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            tx4 tx4Var = (tx4) it.next();
            String str = tx4Var.f16559a;
            xc2.m11246h().m11249c(f5748y, "Constraints unmet for WorkSpec " + str);
            gx4 gx4VarM8047B = AbstractC2606oe.m8047B(tx4Var);
            ix4 ix4Var = this.f5749a;
            ix4Var.f7592d.m6477d(new n64(ix4Var, new p54(gx4VarM8047B), true));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4116d(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        gx4 gx4Var = new gx4(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        xc2.m11246h().m11249c(f5748y, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.f5757x == null) {
            return;
        }
        s51 s51Var = new s51(intExtra, intExtra2, notification);
        LinkedHashMap linkedHashMap = this.f5753e;
        linkedHashMap.put(gx4Var, s51Var);
        if (this.f5752d == null) {
            this.f5752d = gx4Var;
            this.f5757x.startForeground(intExtra, intExtra2, notification);
            return;
        }
        this.f5757x.notify(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((s51) ((Map.Entry) it.next()).getValue()).f15199b;
        }
        s51 s51Var2 = (s51) linkedHashMap.get(this.f5752d);
        if (s51Var2 != null) {
            this.f5757x.startForeground(s51Var2.f15198a, i, s51Var2.f15200c);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4117f() {
        this.f5757x = null;
        synchronized (this.f5751c) {
            this.f5756w.m6485n();
        }
        this.f5749a.f7594f.m7196d(this);
    }

    @Override // p000.ut0
    public final void onExecuted(gx4 gx4Var, boolean z) {
        Map.Entry entry;
        synchronized (this.f5751c) {
            try {
                tx4 tx4Var = (tx4) this.f5754f.remove(gx4Var);
                if (tx4Var != null ? this.f5755v.remove(tx4Var) : false) {
                    this.f5756w.m6484l(this.f5755v);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        s51 s51Var = (s51) this.f5753e.remove(gx4Var);
        if (gx4Var.equals(this.f5752d) && this.f5753e.size() > 0) {
            Iterator it = this.f5753e.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f5752d = (gx4) entry.getKey();
            if (this.f5757x != null) {
                s51 s51Var2 = (s51) entry.getValue();
                this.f5757x.startForeground(s51Var2.f15198a, s51Var2.f15199b, s51Var2.f15200c);
                this.f5757x.cancelNotification(s51Var2.f15198a);
            }
        }
        SystemForegroundService systemForegroundService = this.f5757x;
        if (s51Var == null || systemForegroundService == null) {
            return;
        }
        xc2.m11246h().m11249c(f5748y, "Removing Notification (id: " + s51Var.f15198a + ", workSpecId: " + gx4Var + ", notificationType: " + s51Var.f15199b);
        systemForegroundService.cancelNotification(s51Var.f15198a);
    }

    @Override // p000.zw4
    /* JADX INFO: renamed from: e */
    public final void mo1188e(List list) {
    }
}
