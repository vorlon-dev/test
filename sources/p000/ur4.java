package p000;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ur4 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public fw4 f17148a = null;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f17149b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ t23 f17150c;

    public ur4(View view, t23 t23Var) {
        this.f17149b = view;
        this.f17150c = t23Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        fw4 fw4VarM3969c = fw4.m3969c(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        t23 t23Var = this.f17150c;
        if (i < 30) {
            vr4.m10714a(windowInsets, this.f17149b);
            if (fw4VarM3969c.equals(this.f17148a)) {
                return t23Var.mo6874r(view, fw4VarM3969c).m3970b();
            }
        }
        this.f17148a = fw4VarM3969c;
        fw4 fw4VarMo6874r = t23Var.mo6874r(view, fw4VarM3969c);
        if (i >= 30) {
            return fw4VarMo6874r.m3970b();
        }
        WeakHashMap weakHashMap = cs4.f3237a;
        view.requestApplyInsets();
        return fw4VarMo6874r.m3970b();
    }
}
