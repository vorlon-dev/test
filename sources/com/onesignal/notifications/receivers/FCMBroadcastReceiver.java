package com.onesignal.notifications.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.notifications.internal.ingress.C1102b;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import p000.C0522cg;
import p000.da1;
import p000.pa4;
import p000.si0;
import p000.tx3;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FCMBroadcastReceiver extends BroadcastReceiver {
    public static final C1108a Companion = new C1108a(null);
    private static final String FCM_RECEIVE_ACTION = "com.google.android.c2dm.intent.RECEIVE";
    private static final String FCM_TYPE = "gcm";
    private static final String MESSAGE_TYPE_EXTRA_KEY = "message_type";

    /* JADX INFO: renamed from: com.onesignal.notifications.receivers.FCMBroadcastReceiver$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1109b extends pa4 implements da1 {

        /* JADX INFO: renamed from: a */
        public int f3099a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ boolean f3100b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ BroadcastReceiver.PendingResult f3101c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Intent f3102d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FCMBroadcastReceiver f3103e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Context f3104f;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Bundle f3105v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1109b(Intent intent, FCMBroadcastReceiver fCMBroadcastReceiver, Context context, Bundle bundle, Continuation<? super C1109b> continuation) {
            super(3, continuation);
            this.f3102d = intent;
            this.f3103e = fCMBroadcastReceiver;
            this.f3104f = context;
            this.f3105v = bundle;
        }

        @Override // p000.da1
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Context context = this.f3104f;
            Bundle bundle = this.f3105v;
            C1109b c1109b = new C1109b(this.f3102d, this.f3103e, context, bundle, (Continuation) obj3);
            c1109b.f3100b = zBooleanValue;
            c1109b.f3101c = (BroadcastReceiver.PendingResult) obj2;
            return c1109b.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws JSONException {
            String stringExtra;
            boolean z;
            BroadcastReceiver.PendingResult pendingResult;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3099a;
            FCMBroadcastReceiver fCMBroadcastReceiver = this.f3103e;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                boolean z2 = this.f3100b;
                BroadcastReceiver.PendingResult pendingResult2 = this.f3101c;
                FCMBroadcastReceiver.Companion.getClass();
                Intent intent = this.f3102d;
                if (!FCMBroadcastReceiver.FCM_RECEIVE_ACTION.equals(intent.getAction()) || ((stringExtra = intent.getStringExtra(FCMBroadcastReceiver.MESSAGE_TYPE_EXTRA_KEY)) != null && !FCMBroadcastReceiver.FCM_TYPE.equals(stringExtra))) {
                    fCMBroadcastReceiver.setSuccessfulResultCode(pendingResult2, z2);
                    return Unit.INSTANCE;
                }
                C1102b c1102b = C1102b.f3081a;
                this.f3101c = pendingResult2;
                this.f3100b = z2;
                this.f3099a = 1;
                Object objM2628c = c1102b.m2628c(this.f3104f, intent, this.f3105v, this);
                if (objM2628c == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = z2;
                obj = objM2628c;
                pendingResult = pendingResult2;
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.f3100b;
                pendingResult = this.f3101c;
                AbstractC2425a.m6890b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                fCMBroadcastReceiver.setAbort(pendingResult, z);
            } else {
                fCMBroadcastReceiver.setSuccessfulResultCode(pendingResult, z);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAbort(BroadcastReceiver.PendingResult pendingResult, boolean z) {
        if (!z || pendingResult == null) {
            return;
        }
        pendingResult.abortBroadcast();
        pendingResult.setResultCode(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSuccessfulResultCode(BroadcastReceiver.PendingResult pendingResult, boolean z) {
        if (!z || pendingResult == null) {
            return;
        }
        pendingResult.setResultCode(-1);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Bundle extras = intent.getExtras();
        if (extras == null || "google.com/iid".equals(extras.getString("from"))) {
            return;
        }
        tx3.m10196z(this, context, "FCMBroadcastReceiver", new C1109b(intent, this, context, extras, null));
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.receivers.FCMBroadcastReceiver$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1108a {
        public /* synthetic */ C1108a(si0 si0Var) {
            this();
        }

        private C1108a() {
        }
    }
}
