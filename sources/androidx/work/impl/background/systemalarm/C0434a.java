package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p000.AbstractC2606oe;
import p000.AbstractC2645p7;
import p000.RunnableC0517cc;
import p000.eb4;
import p000.gx4;
import p000.ix4;
import p000.j91;
import p000.jb4;
import p000.jf4;
import p000.kb4;
import p000.lb4;
import p000.m70;
import p000.n64;
import p000.p54;
import p000.q54;
import p000.rf1;
import p000.tk0;
import p000.tx4;
import p000.ut0;
import p000.vc4;
import p000.xc2;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0434a implements ut0 {

    /* JADX INFO: renamed from: e */
    public static final String f1004e = xc2.m11247j("CommandHandler");

    /* JADX INFO: renamed from: a */
    public final Context f1005a;

    /* JADX INFO: renamed from: b */
    public final HashMap f1006b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Object f1007c = new Object();

    /* JADX INFO: renamed from: d */
    public final q54 f1008d;

    public C0434a(Context context, q54 q54Var) {
        this.f1005a = context;
        this.f1008d = q54Var;
    }

    /* JADX INFO: renamed from: b */
    public static gx4 m1184b(Intent intent) {
        return new gx4(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    /* JADX INFO: renamed from: c */
    public static void m1185c(Intent intent, gx4 gx4Var) {
        intent.putExtra("KEY_WORKSPEC_ID", gx4Var.f6232a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", gx4Var.f6233b);
    }

    /* JADX INFO: renamed from: a */
    public final void m1186a(Intent intent, int i, eb4 eb4Var) {
        List<p54> listM9047c;
        ArrayList arrayList;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            xc2.m11246h().m11249c(f1004e, "Handling constraints changed " + intent);
            Context context = this.f1005a;
            m70 m70Var = new m70(context, i, eb4Var);
            ArrayList<tx4> arrayListM10523e = eb4Var.f4225e.f7591c.mo1177t().m10523e();
            ConstraintProxy.updateAll(context, arrayListM10523e);
            jf4 jf4Var = m70Var.f10387b;
            jf4Var.m6484l(arrayListM10523e);
            ArrayList<tx4> arrayList2 = new ArrayList(arrayListM10523e.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (tx4 tx4Var : arrayListM10523e) {
                String str = tx4Var.f16559a;
                if (jCurrentTimeMillis >= tx4Var.m10197a() && (!tx4Var.m10198b() || jf4Var.m6476a(str))) {
                    arrayList2.add(tx4Var);
                }
            }
            for (tx4 tx4Var2 : arrayList2) {
                String str2 = tx4Var2.f16559a;
                gx4 gx4VarM8047B = AbstractC2606oe.m8047B(tx4Var2);
                Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent2.setAction("ACTION_DELAY_MET");
                m1185c(intent2, gx4VarM8047B);
                xc2.m11246h().m11249c(m70.f10385c, "Creating a delay_met command for workSpec with id (" + str2 + ")");
                ((rf1) eb4Var.f4222b.f8405d).execute(new RunnableC0517cc(eb4Var, m70Var.f10386a, 3, intent2));
            }
            jf4Var.m6485n();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            xc2.m11246h().m11249c(f1004e, "Handling reschedule " + intent + ", " + i);
            eb4Var.f4225e.m5796e();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            xc2.m11246h().m11250d(f1004e, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.f1005a;
            gx4 gx4VarM1184b = m1184b(intent);
            xc2 xc2VarM11246h = xc2.m11246h();
            String str3 = f1004e;
            xc2VarM11246h.m11249c(str3, "Handling schedule work for " + gx4VarM1184b);
            WorkDatabase workDatabase = eb4Var.f4225e.f7591c;
            workDatabase.m1616c();
            try {
                tx4 tx4VarM10526h = workDatabase.mo1177t().m10526h(gx4VarM1184b.f6232a);
                if (tx4VarM10526h == null) {
                    xc2.m11246h().m11253k(str3, "Skipping scheduling " + gx4VarM1184b + " because it's no longer in the DB");
                    return;
                }
                if (vc4.m10648a(tx4VarM10526h.f16560b)) {
                    xc2.m11246h().m11253k(str3, "Skipping scheduling " + gx4VarM1184b + "because it is finished.");
                    return;
                }
                long jM10197a = tx4VarM10526h.m10197a();
                if (tx4VarM10526h.m10198b()) {
                    xc2.m11246h().m11249c(str3, "Opportunistically setting an alarm for " + gx4VarM1184b + "at " + jM10197a);
                    AbstractC2645p7.m8759b(context2, workDatabase, gx4VarM1184b, jM10197a);
                    Intent intent3 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent3.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((rf1) eb4Var.f4222b.f8405d).execute(new RunnableC0517cc(eb4Var, i, 3, intent3));
                } else {
                    xc2.m11246h().m11249c(str3, "Setting up Alarms for " + gx4VarM1184b + "at " + jM10197a);
                    AbstractC2645p7.m8759b(context2, workDatabase, gx4VarM1184b, jM10197a);
                }
                workDatabase.m1621m();
                return;
            } finally {
                workDatabase.m1618j();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.f1007c) {
                try {
                    gx4 gx4VarM1184b2 = m1184b(intent);
                    xc2 xc2VarM11246h2 = xc2.m11246h();
                    String str4 = f1004e;
                    xc2VarM11246h2.m11249c(str4, "Handing delay met for " + gx4VarM1184b2);
                    if (this.f1006b.containsKey(gx4VarM1184b2)) {
                        xc2.m11246h().m11249c(str4, "WorkSpec " + gx4VarM1184b2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        tk0 tk0Var = new tk0(this.f1005a, i, eb4Var, this.f1008d.m9048d(gx4VarM1184b2));
                        this.f1006b.put(gx4VarM1184b2, tk0Var);
                        tk0Var.m10064d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                xc2.m11246h().m11253k(f1004e, "Ignoring intent " + intent);
                return;
            }
            gx4 gx4VarM1184b3 = m1184b(intent);
            boolean z = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            xc2.m11246h().m11249c(f1004e, "Handling onExecutionCompleted " + intent + ", " + i);
            onExecuted(gx4VarM1184b3, z);
            return;
        }
        q54 q54Var = this.f1008d;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i2 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            arrayList = new ArrayList(1);
            p54 p54VarM9046b = q54Var.m9046b(new gx4(string, i2));
            if (p54VarM9046b != null) {
                listM9047c = arrayList;
                arrayList.add(p54VarM9046b);
                listM9047c = arrayList;
            }
        } else {
            listM9047c = q54Var.m9047c(string);
        }
        listM9047c = arrayList;
        for (p54 p54Var : listM9047c) {
            xc2.m11246h().m11249c(f1004e, "Handing stopWork work for " + string);
            ix4 ix4Var = eb4Var.f4225e;
            ix4Var.f7592d.m6477d(new n64(ix4Var, p54Var, false));
            Context context3 = this.f1005a;
            WorkDatabase workDatabase2 = eb4Var.f4225e.f7591c;
            gx4 gx4Var = p54Var.f13170a;
            String str5 = AbstractC2645p7.f13194a;
            lb4 lb4VarMo1174q = workDatabase2.mo1174q();
            jb4 jb4VarM7122d = lb4VarMo1174q.m7122d(gx4Var);
            if (jb4VarM7122d != null) {
                AbstractC2645p7.m8758a(context3, gx4Var, jb4VarM7122d.f8325c);
                xc2.m11246h().m11249c(AbstractC2645p7.f13194a, "Removing SystemIdInfo for workSpecId (" + gx4Var + ")");
                String str6 = gx4Var.f6232a;
                int i3 = gx4Var.f6233b;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) lb4VarMo1174q.f9770b;
                workDatabase_Impl.m1615b();
                kb4 kb4Var = (kb4) lb4VarMo1174q.f9772d;
                j91 j91VarM9714a = kb4Var.m9714a();
                if (str6 == null) {
                    j91VarM9714a.mo3862N(1);
                } else {
                    j91VarM9714a.mo3859B(1, str6);
                }
                j91VarM9714a.mo3860G(2, i3);
                workDatabase_Impl.m1616c();
                try {
                    j91VarM9714a.m6365b();
                    workDatabase_Impl.m1621m();
                    workDatabase_Impl.m1618j();
                    kb4Var.m9715c(j91VarM9714a);
                } catch (Throwable th2) {
                    workDatabase_Impl.m1618j();
                    kb4Var.m9715c(j91VarM9714a);
                    throw th2;
                }
            }
            eb4Var.onExecuted(p54Var.f13170a, false);
        }
    }

    @Override // p000.ut0
    public final void onExecuted(gx4 gx4Var, boolean z) {
        synchronized (this.f1007c) {
            try {
                tk0 tk0Var = (tk0) this.f1006b.remove(gx4Var);
                this.f1008d.m9046b(gx4Var);
                if (tk0Var != null) {
                    tk0Var.m10065f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
