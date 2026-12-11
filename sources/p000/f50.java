package p000;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class f50 extends Dialog implements f72, d33, pt3 {

    /* JADX INFO: renamed from: a */
    public i72 f4822a;

    /* JADX INFO: renamed from: b */
    public final mt3 f4823b;

    /* JADX INFO: renamed from: c */
    public final c33 f4824c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f50(Context context, int i) {
        super(context, i);
        context.getClass();
        mt3.Companion.getClass();
        this.f4823b = lt3.m7303a(this);
        this.f4824c = new c33(new k61(this, 14));
    }

    /* JADX INFO: renamed from: a */
    public static void m3543a(f50 f50Var) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        m3544b();
        super.addContentView(view, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m3544b() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(C1261R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(C1261R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(C1261R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // p000.f72
    public final w62 getLifecycle() {
        i72 i72Var = this.f4822a;
        if (i72Var != null) {
            return i72Var;
        }
        i72 i72Var2 = new i72(this);
        this.f4822a = i72Var2;
        return i72Var2;
    }

    @Override // p000.d33
    public final c33 getOnBackPressedDispatcher() {
        return this.f4824c;
    }

    @Override // p000.pt3
    public final kt3 getSavedStateRegistry() {
        return this.f4823b.f10795b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f4824c.m1811c();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            c33 c33Var = this.f4824c;
            c33Var.getClass();
            c33Var.f1998e = onBackInvokedDispatcher;
            c33Var.m1812d(c33Var.f2000g);
        }
        this.f4823b.m7559a(bundle);
        i72 i72Var = this.f4822a;
        if (i72Var == null) {
            i72Var = new i72(this);
            this.f4822a = i72Var;
        }
        i72Var.m4832e(u62.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.f4823b.m7560b(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        i72 i72Var = this.f4822a;
        if (i72Var == null) {
            i72Var = new i72(this);
            this.f4822a = i72Var;
        }
        i72Var.m4832e(u62.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        i72 i72Var = this.f4822a;
        if (i72Var == null) {
            i72Var = new i72(this);
            this.f4822a = i72Var;
        }
        i72Var.m4832e(u62.ON_DESTROY);
        this.f4822a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        m3544b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m3544b();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        m3544b();
        super.setContentView(view, layoutParams);
    }
}
