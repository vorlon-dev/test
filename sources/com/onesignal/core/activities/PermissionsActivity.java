package com.onesignal.core.activities;

import android.content.Intent;
import android.os.Bundle;
import com.zen.music.zenmusic.C1261R;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import p000.C0522cg;
import p000.d50;
import p000.e64;
import p000.fa0;
import p000.fm3;
import p000.gu0;
import p000.in0;
import p000.jr0;
import p000.js4;
import p000.kj0;
import p000.ko3;
import p000.l91;
import p000.la3;
import p000.lh0;
import p000.lu2;
import p000.mf2;
import p000.n32;
import p000.na3;
import p000.o52;
import p000.oa3;
import p000.oq4;
import p000.os4;
import p000.pa3;
import p000.qd0;
import p000.r00;
import p000.ra3;
import p000.ss4;
import p000.ta3;
import p000.vz1;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PermissionsActivity extends d50 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f3034b = 0;

    /* JADX INFO: renamed from: a */
    public final js4 f3035a = new js4(fm3.m3701a(ra3.class), new C1091b(this), new C1090a(this), new C1092c(null, this));

    /* JADX INFO: renamed from: com.onesignal.core.activities.PermissionsActivity$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1090a extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d50 f3036a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1090a(d50 d50Var) {
            super(0);
            this.f3036a = d50Var;
        }

        @Override // p000.l91
        public final Object invoke() {
            os4 defaultViewModelProviderFactory = this.f3036a.getDefaultViewModelProviderFactory();
            defaultViewModelProviderFactory.getClass();
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.activities.PermissionsActivity$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1091b extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d50 f3037a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1091b(d50 d50Var) {
            super(0);
            this.f3037a = d50Var;
        }

        @Override // p000.l91
        public final Object invoke() {
            ss4 viewModelStore = this.f3037a.getViewModelStore();
            viewModelStore.getClass();
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.activities.PermissionsActivity$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1092c extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ l91 f3038a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ d50 f3039b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1092c(l91 l91Var, d50 d50Var) {
            super(0);
            this.f3038a = l91Var;
            this.f3039b = d50Var;
        }

        @Override // p000.l91
        public final Object invoke() {
            qd0 qd0Var;
            l91 l91Var = this.f3038a;
            if (l91Var != null && (qd0Var = (qd0) l91Var.invoke()) != null) {
                return qd0Var;
            }
            qd0 defaultViewModelCreationExtras = this.f3039b.getDefaultViewModelCreationExtras();
            defaultViewModelCreationExtras.getClass();
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: h */
    public static final Object m2602h(PermissionsActivity permissionsActivity, Bundle bundle, z80 z80Var) {
        la3 la3Var;
        PermissionsActivity permissionsActivity2;
        String str;
        permissionsActivity.getClass();
        if (z80Var instanceof la3) {
            la3Var = (la3) z80Var;
            int i = la3Var.f9760e;
            if ((i & Integer.MIN_VALUE) != 0) {
                la3Var.f9760e = i - Integer.MIN_VALUE;
            } else {
                la3Var = new la3(permissionsActivity, z80Var);
            }
        } else {
            la3Var = new la3(permissionsActivity, z80Var);
        }
        Object objM9487e = la3Var.f9758c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = la3Var.f9760e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM9487e);
            if (bundle != null) {
                String string = bundle.getString("INTENT_EXTRA_CALLBACK_CLASS");
                try {
                    Class.forName(string);
                    String string2 = bundle.getString("INTENT_EXTRA_PERMISSION_TYPE");
                    String string3 = bundle.getString("INTENT_EXTRA_ANDROID_PERMISSION_STRING");
                    ra3 ra3VarM2603i = permissionsActivity.m2603i();
                    la3Var.f9756a = permissionsActivity;
                    la3Var.f9757b = string3;
                    la3Var.f9760e = 1;
                    objM9487e = ra3VarM2603i.m9487e(permissionsActivity, string2, string3, la3Var);
                    if (objM9487e == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    permissionsActivity2 = permissionsActivity;
                    str = string3;
                } catch (ClassNotFoundException unused) {
                    gu0.m4315f(n32.m7632h("Could not find callback class for PermissionActivity: ", string));
                    return null;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = la3Var.f9757b;
        permissionsActivity2 = la3Var.f9756a;
        AbstractC2425a.m6890b(objM9487e);
        if (!((Boolean) objM9487e).booleanValue()) {
            permissionsActivity2.finish();
            permissionsActivity2.overridePendingTransition(C1261R.anim.onesignal_fade_in, C1261R.anim.onesignal_fade_out);
        } else if (str != null) {
            e64 e64Var = permissionsActivity2.m2603i().f14670f;
            if (!((Boolean) e64Var.m3322c()).booleanValue()) {
                e64Var.m3323d(null, Boolean.TRUE);
                ((ko3) permissionsActivity2.m2603i().f14666b.getValue()).f9364d = ym4.m11672E(permissionsActivity2, str);
                ym4.m11669B(permissionsActivity2, new String[]{str}, 2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: i */
    public final ra3 m2603i() {
        return (ra3) this.f3035a.getValue();
    }

    @Override // p000.d50, p000.c50, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras() == null) {
            finish();
            overridePendingTransition(C1261R.anim.onesignal_fade_in, C1261R.anim.onesignal_fade_out);
        } else {
            ym4.m11704s(oq4.m8606p(this), null, new na3(this, null), 3);
            ym4.m11704s(oq4.m8606p(this), null, new oa3(this, null), 3);
        }
    }

    @Override // p000.d50, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        ym4.m11704s(oq4.m8606p(this), null, new pa3(this, intent, null), 3);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        e64 e64Var = m2603i().f14670f;
        Boolean bool = Boolean.FALSE;
        e64Var.getClass();
        e64Var.m3323d(null, bool);
    }

    @Override // p000.d50, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        r00 r00Var;
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 2) {
            boolean zM11672E = strArr.length != 0 ? ym4.m11672E(this, strArr[0]) : false;
            ra3 ra3VarM2603i = m2603i();
            e64 e64Var = ra3VarM2603i.f14670f;
            Boolean bool = Boolean.FALSE;
            e64Var.getClass();
            e64Var.m3323d(null, bool);
            synchronized (lh0.f9939f) {
                r00Var = (r00) ra3VarM2603i.m4552c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
                if (r00Var == null) {
                    fa0 fa0Var = jr0.f8629a;
                    try {
                        kj0 kj0Var = in0.f7320a;
                        fa0Var = mf2.f10544a.f13406d;
                    } catch (IllegalStateException | lu2 unused) {
                    }
                    r00 r00Var2 = new r00(fa0Var.plus(lh0.m7221a()));
                    ra3VarM2603i.m4550a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", r00Var2);
                    r00Var = r00Var2;
                }
            }
            ym4.m11704s(r00Var, null, new ta3(iArr, ra3VarM2603i, strArr, zM11672E, null), 3);
        }
    }
}
