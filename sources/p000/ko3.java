package p000;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.zen.music.zenmusic.C1261R;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ko3 implements wo1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f9361a;

    /* JADX INFO: renamed from: b */
    public final lo1 f9362b;

    /* JADX INFO: renamed from: c */
    public boolean f9363c;

    /* JADX INFO: renamed from: d */
    public boolean f9364d;

    /* JADX INFO: renamed from: e */
    public final HashMap f9365e;

    /* JADX INFO: renamed from: f */
    public final ConcurrentHashMap f9366f;

    /* JADX INFO: renamed from: g */
    public final bb4 f9367g;

    /* JADX INFO: renamed from: ko3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class C2423a implements zj1 {

        /* JADX INFO: renamed from: a */
        public final String f9368a;

        /* JADX INFO: renamed from: b */
        public final String f9369b;

        /* JADX INFO: renamed from: c */
        public final Class f9370c;

        /* JADX INFO: renamed from: d */
        public final boolean f9371d;

        /* JADX INFO: renamed from: e */
        public final AtomicBoolean f9372e;

        /* JADX INFO: renamed from: f */
        public fh1 f9373f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ko3 f9374g;

        public C2423a(ko3 ko3Var, String str, String str2, Class<?> cls, boolean z) {
            cls.getClass();
            this.f9374g = ko3Var;
            this.f9368a = str;
            this.f9369b = str2;
            this.f9370c = cls;
            this.f9371d = z;
            this.f9372e = new AtomicBoolean(false);
        }

        @Override // p000.zj1
        /* JADX INFO: renamed from: a */
        public final void mo3043a(Activity activity) {
            activity.getClass();
            if (this.f9372e.get()) {
                return;
            }
            fh1 fh1Var = this.f9373f;
            if (fh1Var != null) {
                g36.m4033s(new fo3(fh1Var, activity));
                return;
            }
            if (activity instanceof PermissionsActivity) {
                ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f9374g.f9361a).f3042a.m9400e(this);
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) PermissionsActivity.class);
            intent.setFlags(131072);
            intent.putExtra("INTENT_EXTRA_PERMISSION_TYPE", this.f9368a).putExtra("INTENT_EXTRA_ANDROID_PERMISSION_STRING", this.f9369b).putExtra("INTENT_EXTRA_CALLBACK_CLASS", this.f9370c.getName());
            try {
                activity.startActivity(intent);
                activity.overridePendingTransition(C1261R.anim.onesignal_fade_in, C1261R.anim.onesignal_fade_out);
            } catch (ActivityNotFoundException e) {
                m6886d(activity, e);
            } catch (SecurityException e2) {
                m6886d(activity, e2);
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m6884b() {
            if (!this.f9372e.compareAndSet(false, true)) {
                return false;
            }
            ko3 ko3Var = this.f9374g;
            ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ko3Var.f9361a).f3042a.m9400e(this);
            String str = this.f9369b;
            if (str != null) {
                ko3Var.f9366f.remove(str, this);
            }
            return true;
        }

        /* JADX INFO: renamed from: c */
        public final void m6885c() {
            if (m6884b()) {
                qa3 qa3Var = (qa3) this.f9374g.f9367g.getValue();
                fh1 fh1Var = this.f9373f;
                qa3Var.m9178a(new ka3(this.f9368a, this.f9369b, this.f9371d, fh1Var != null ? fh1Var.f5052i : false), false, null, false);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m6886d(Activity activity, RuntimeException runtimeException) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "PermissionsActivity is missing from the merged manifest. <application tools:node=\"replace\"> drops library activities. Use tools:replace on the specific attribute instead.", runtimeException);
            String str = p53.f13168a;
            String str2 = this.f9369b;
            if (str2 == null || !(activity instanceof d50)) {
                qd2.m9188c(gc2.ERROR, n32.m7633i("No host activity can prompt for ", str2, ". Completing the prompt as denied."), null);
                m6885c();
                return;
            }
            ko3 ko3Var = this.f9374g;
            if (ko3Var.f9366f.putIfAbsent(str2, this) != null) {
                qd2.m9189d("A host prompt for " + str2 + " is already in flight.");
                m6884b();
                return;
            }
            fh1 fh1Var = new fh1(this.f9369b, null, new ho3(ko3Var), new io3(this), new jo3(this));
            this.f9373f = fh1Var;
            g36.m4033s(new go3(this, fh1Var, activity));
        }

        @Override // p000.zj1
        public final void onActivityStopped(Activity activity) {
            activity.getClass();
        }
    }

    /* JADX INFO: renamed from: ko3$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2424b extends o52 implements l91 {
        public C2424b() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            ko3 ko3Var = ko3.this;
            return new qa3(ko3Var, ko3Var.f9362b);
        }
    }

    public ko3(ck1 ck1Var, lo1 lo1Var) {
        ck1Var.getClass();
        lo1Var.getClass();
        this.f9361a = ck1Var;
        this.f9362b = lo1Var;
        this.f9365e = new HashMap();
        this.f9366f = new ConcurrentHashMap();
        this.f9367g = new bb4(new C2424b());
    }
}
