package com.onesignal.notifications.services;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerBase;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.b43;
import p000.gc2;
import p000.m33;
import p000.n91;
import p000.oo1;
import p000.pa4;
import p000.qd2;
import p000.tu2;
import p000.vz1;
import p000.xd4;
import p000.xm1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ADMMessageHandler extends ADMMessageHandlerBase {

    /* JADX INFO: renamed from: com.onesignal.notifications.services.ADMMessageHandler$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1112a extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3111a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f3112b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Bundle f3113c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1112a(Context context, Bundle bundle, Continuation<? super C1112a> continuation) {
            super(1, continuation);
            this.f3112b = context;
            this.f3113c = bundle;
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1112a(this.f3112b, this.f3113c, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C1112a) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3111a;
            Context context = this.f3112b;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                context.getClass();
                this.f3111a = 1;
                obj = m33.m7376h(context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                qd2.m9189d("onMessage skipped due to failed OneSignal init");
                return Unit.INSTANCE;
            }
            m33.f10330a.getClass();
            xm1 xm1Var = (xm1) m33.m7373e().mo3527a(xm1.class);
            context.getClass();
            ((tu2) xm1Var).m10154a(context, this.f3113c);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.services.ADMMessageHandler$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1113b extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3114a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f3115b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1113b(String str, Continuation<? super C1113b> continuation) {
            super(1, continuation);
            this.f3115b = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1113b(this.f3115b, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C1113b) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3114a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                m33.f10330a.getClass();
                oo1 oo1Var = (oo1) m33.m7373e().mo3527a(oo1.class);
                this.f3114a = 1;
                if (oo1Var.mo7245a(this.f3115b) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.services.ADMMessageHandler$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1114c extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3116a;

        public C1114c(Continuation<? super C1114c> continuation) {
            super(1, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1114c(continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return new C1114c((Continuation) obj).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3116a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                m33.f10330a.getClass();
                oo1 oo1Var = (oo1) m33.m7373e().mo3527a(oo1.class);
                this.f3116a = 1;
                if (oo1Var.mo7245a(null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public ADMMessageHandler() {
        super("ADMMessageHandler");
    }

    public void onMessage(Intent intent) {
        intent.getClass();
        Context applicationContext = getApplicationContext();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        b43 b43Var = b43.f1297a;
        Context applicationContext2 = getApplicationContext();
        b43Var.getClass();
        b43.m1329f(applicationContext2);
        xd4.m11264f(true, new C1112a(applicationContext, extras, null));
    }

    public void onRegistered(String str) {
        str.getClass();
        String strConcat = "ADM registration ID: ".concat(str);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, strConcat, null);
        b43 b43Var = b43.f1297a;
        Context applicationContext = getApplicationContext();
        b43Var.getClass();
        b43.m1329f(applicationContext);
        xd4.m11264f(true, new C1113b(str, null));
    }

    public void onRegistrationError(String str) {
        str.getClass();
        String strConcat = "ADM:onRegistrationError: ".concat(str);
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.INFO;
        qd2.m9188c(gc2Var, strConcat, null);
        if ("INVALID_SENDER".equals(str)) {
            qd2.m9188c(gc2Var, "Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.", null);
        }
        b43 b43Var = b43.f1297a;
        Context applicationContext = getApplicationContext();
        b43Var.getClass();
        b43.m1329f(applicationContext);
        xd4.m11264f(true, new C1114c(null));
    }

    public void onUnregistered(String str) {
        str.getClass();
        String strConcat = "ADM:onUnregistered: ".concat(str);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, strConcat, null);
    }
}
