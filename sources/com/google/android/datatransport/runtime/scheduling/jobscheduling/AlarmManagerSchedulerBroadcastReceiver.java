package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import java.util.concurrent.Executor;
import p000.C1393em;
import p000.C2527ml;
import p000.RunnableC2554n7;
import p000.bl4;
import p000.bs3;
import p000.lx4;
import p000.xf3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        bl4.m1522b(context);
        lx4 lx4VarM3422a = C1393em.m3422a();
        lx4VarM3422a.m7335N(queryParameter);
        lx4VarM3422a.f10257d = xf3.m11289b(iIntValue);
        int i2 = 0;
        if (queryParameter2 != null) {
            lx4VarM3422a.f10256c = Base64.decode(queryParameter2, 0);
        }
        C2527ml c2527ml = bl4.m1521a().f1626d;
        ((Executor) c2527ml.f10676v).execute(new bs3(c2527ml, lx4VarM3422a.m7341q(), i, new RunnableC2554n7(i2), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onReceive$0() {
    }
}
