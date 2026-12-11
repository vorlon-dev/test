package com.google.firebase;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import p000.C1436fe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
class FirebaseApp$UserUnlockReceiver extends BroadcastReceiver {
    private static AtomicReference<FirebaseApp$UserUnlockReceiver> INSTANCE = new AtomicReference<>();
    private final Context applicationContext;

    public FirebaseApp$UserUnlockReceiver(Context context) {
        this.applicationContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ensureReceiverRegistered(Context context) {
        if (INSTANCE.get() == null) {
            FirebaseApp$UserUnlockReceiver firebaseApp$UserUnlockReceiver = new FirebaseApp$UserUnlockReceiver(context);
            AtomicReference<FirebaseApp$UserUnlockReceiver> atomicReference = INSTANCE;
            while (!atomicReference.compareAndSet(null, firebaseApp$UserUnlockReceiver)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(firebaseApp$UserUnlockReceiver, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        synchronized (C0618a.f2639k) {
            try {
                Iterator it = ((C1436fe) C0618a.f2640l.values()).iterator();
                while (it.hasNext()) {
                    ((C0618a) it.next()).m2204h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        unregister();
    }

    public void unregister() {
        this.applicationContext.unregisterReceiver(this);
    }
}
