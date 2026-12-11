package com.onesignal.notifications.services;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerJobBase;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.b43;
import p000.gc2;
import p000.m33;
import p000.n32;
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
public final class ADMMessageHandlerJob extends ADMMessageHandlerJobBase {

    /* JADX INFO: renamed from: com.onesignal.notifications.services.ADMMessageHandlerJob$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1115a extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3117a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f3118b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Bundle f3119c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1115a(Context context, Bundle bundle, Continuation<? super C1115a> continuation) {
            super(1, continuation);
            this.f3118b = context;
            this.f3119c = bundle;
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1115a(this.f3118b, this.f3119c, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C1115a) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3117a;
            Context context = this.f3118b;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                context.getClass();
                this.f3117a = 1;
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
            ((tu2) xm1Var).m10154a(context, this.f3119c);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.services.ADMMessageHandlerJob$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1116b extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3120a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f3121b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1116b(String str, Continuation<? super C1116b> continuation) {
            super(1, continuation);
            this.f3121b = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1116b(this.f3121b, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C1116b) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3120a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                m33.f10330a.getClass();
                oo1 oo1Var = (oo1) m33.m7373e().mo3527a(oo1.class);
                this.f3120a = 1;
                if (oo1Var.mo7245a(this.f3121b) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.onesignal.notifications.services.ADMMessageHandlerJob$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1117c extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3122a;

        public C1117c(Continuation<? super C1117c> continuation) {
            super(1, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1117c(continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return new C1117c((Continuation) obj).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3122a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                m33.f10330a.getClass();
                oo1 oo1Var = (oo1) m33.m7373e().mo3527a(oo1.class);
                this.f3122a = 1;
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

    public void onMessage(Context context, Intent intent) {
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (context == null || extras == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        b43.f1297a.getClass();
        b43.m1329f(context);
        xd4.m11264f(true, new C1115a(applicationContext, extras, null));
    }

    public void onRegistered(Context context, String str) {
        String strM7632h = n32.m7632h("ADM registration ID: ", str);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, strM7632h, null);
        b43.f1297a.getClass();
        b43.m1329f(context);
        xd4.m11264f(true, new C1116b(str, null));
    }

    public void onRegistrationError(Context context, String str) {
        String strM7632h = n32.m7632h("ADM:onRegistrationError: ", str);
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.INFO;
        qd2.m9188c(gc2Var, strM7632h, null);
        if ("INVALID_SENDER".equals(str)) {
            qd2.m9188c(gc2Var, "Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.", null);
        }
        b43.f1297a.getClass();
        b43.m1329f(context);
        xd4.m11264f(true, new C1117c(null));
    }

    public void onUnregistered(Context context, String str) {
        String strM7632h = n32.m7632h("ADM:onUnregistered: ", str);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, strM7632h, null);
    }
}
