package p000;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pa2 implements vo1, fp1, al1 {
    public static final C2649a Companion = new C2649a(null);

    /* JADX INFO: renamed from: a */
    public final wo1 f13281a;

    /* JADX INFO: renamed from: b */
    public final ck1 f13282b;

    /* JADX INFO: renamed from: c */
    public final pt4 f13283c;

    /* JADX INFO: renamed from: d */
    public final bw1 f13284d;

    /* JADX INFO: renamed from: e */
    public final qt0 f13285e;

    /* JADX INFO: renamed from: f */
    public String f13286f;

    public pa2(wo1 wo1Var, ck1 ck1Var) {
        wo1Var.getClass();
        ck1Var.getClass();
        this.f13281a = wo1Var;
        this.f13282b = ck1Var;
        this.f13283c = new pt4();
        this.f13284d = new bw1();
        this.f13285e = new qt0();
        this.f13286f = "";
    }

    @Override // p000.vo1
    /* JADX INFO: renamed from: a */
    public final void mo5804a() throws Exception {
        this.f13283c.m8987a(Boolean.TRUE);
        this.f13285e.m9398a(qa2.f14013a);
    }

    @Override // p000.vo1
    /* JADX INFO: renamed from: b */
    public final void mo5805b(boolean z) throws Exception {
        if (!z) {
            this.f13283c.m8987a(Boolean.FALSE);
            this.f13285e.m9398a(ra2.f14665a);
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f13282b;
        Activity activity = viewTreeObserverOnGlobalLayoutListenerC1093a.f3047f;
        if (activity == null || (activity instanceof PermissionsActivity)) {
            viewTreeObserverOnGlobalLayoutListenerC1093a.m2604a(new ta2(this));
            return;
        }
        C1304d8 c1304d8 = C1304d8.f3501a;
        String string = activity.getString(C1261R.string.location_permission_name_for_title);
        string.getClass();
        String string2 = activity.getString(C1261R.string.location_permission_settings_message);
        string2.getClass();
        xa2 xa2Var = new xa2(this, activity);
        c1304d8.getClass();
        C1304d8.m2926a(activity, string, string2, xa2Var);
    }

    @Override // p000.fp1
    public final void start() {
        ((ko3) this.f13281a).f9365e.put("LOCATION", this);
    }

    /* JADX INFO: renamed from: pa2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2649a {
        public /* synthetic */ C2649a(si0 si0Var) {
            this();
        }

        private C2649a() {
        }
    }
}
