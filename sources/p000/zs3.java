package p000;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zs3 {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f20727a;

    /* JADX INFO: renamed from: b */
    public final q70 f20728b;

    /* JADX INFO: renamed from: c */
    public final q70 f20729c;

    public zs3(ClassLoader classLoader, q70 q70Var) {
        this.f20727a = classLoader;
        this.f20728b = q70Var;
        this.f20729c = new q70(classLoader);
    }

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent m12040a() {
        q70 q70Var = this.f20729c;
        q70Var.getClass();
        boolean zM12041b = false;
        try {
            new xs3(q70Var, 0).invoke();
            if (rl5.m9566C("WindowExtensionsProvider#getWindowExtensions is not valid", new xs3(q70Var, 1)) && rl5.m9566C("WindowExtensions#getWindowLayoutComponent is not valid", new ys3(this, 3)) && rl5.m9566C("FoldingFeature class is not valid", new ys3(this, 0))) {
                int iM7578a = mv0.m7578a();
                if (iM7578a == 1) {
                    zM12041b = m12041b();
                } else if (2 <= iM7578a && iM7578a <= Integer.MAX_VALUE && m12041b()) {
                    if (rl5.m9566C("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new ys3(this, 2))) {
                        zM12041b = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zM12041b) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12041b() {
        return rl5.m9566C("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new ys3(this, 1));
    }
}
