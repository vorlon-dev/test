package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Parcelable;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.HashMap;
import p000.AbstractC2606oe;
import p000.lg5;
import p000.m21;
import p000.v92;
import p000.w92;
import p000.wl5;

/* JADX INFO: renamed from: com.google.firebase.auth.internal.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0620b {

    /* JADX INFO: renamed from: c */
    public static C0620b f2689c;

    /* JADX INFO: renamed from: a */
    public boolean f2690a;

    /* JADX INFO: renamed from: b */
    public BroadcastReceiver f2691b;

    /* JADX INFO: renamed from: a */
    public static wl5 m2245a(Intent intent) {
        Parcelable.Creator<lg5> creator = lg5.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST");
        lg5 lg5Var = (lg5) (byteArrayExtra == null ? null : AbstractC2606oe.m8103s(byteArrayExtra, creator));
        lg5Var.f9922x = true;
        return wl5.m11049l(lg5Var);
    }

    /* JADX INFO: renamed from: c */
    public static void m2246c(Context context) {
        C0620b c0620b = f2689c;
        c0620b.f2690a = false;
        if (c0620b.f2691b != null) {
            w92 w92VarM10897b = w92.m10897b(context);
            BroadcastReceiver broadcastReceiver = f2689c.f2691b;
            synchronized (((HashMap) w92VarM10897b.f18166c)) {
                try {
                    ArrayList arrayList = (ArrayList) ((HashMap) w92VarM10897b.f18166c).remove(broadcastReceiver);
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            v92 v92Var = (v92) arrayList.get(size);
                            v92Var.f17544d = true;
                            for (int i = 0; i < v92Var.f17541a.countActions(); i++) {
                                String action = v92Var.f17541a.getAction(i);
                                ArrayList arrayList2 = (ArrayList) ((HashMap) w92VarM10897b.f18167d).get(action);
                                if (arrayList2 != null) {
                                    for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                        v92 v92Var2 = (v92) arrayList2.get(size2);
                                        if (v92Var2.f17542b == broadcastReceiver) {
                                            v92Var2.f17544d = true;
                                            arrayList2.remove(size2);
                                        }
                                    }
                                    if (arrayList2.size() <= 0) {
                                        ((HashMap) w92VarM10897b.f18167d).remove(action);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f2689c.f2691b = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m2247b(Activity activity, BroadcastReceiver broadcastReceiver) {
        this.f2691b = broadcastReceiver;
        w92 w92VarM10897b = w92.m10897b(activity);
        IntentFilter intentFilter = new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        synchronized (((HashMap) w92VarM10897b.f18166c)) {
            try {
                v92 v92Var = new v92(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) ((HashMap) w92VarM10897b.f18166c).get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    ((HashMap) w92VarM10897b.f18166c).put(broadcastReceiver, arrayList);
                }
                arrayList.add(v92Var);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList arrayList2 = (ArrayList) ((HashMap) w92VarM10897b.f18167d).get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        ((HashMap) w92VarM10897b.f18167d).put(action, arrayList2);
                    }
                    arrayList2.add(v92Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2248d(Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, m21 m21Var) {
        if (this.f2690a) {
            return false;
        }
        m2247b(activity, new zzbe(this, activity, taskCompletionSource, firebaseAuth, m21Var));
        this.f2690a = true;
        return true;
    }
}
