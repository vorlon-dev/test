package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: rc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2740rc implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final View f14689a;

    /* JADX INFO: renamed from: b */
    public final String f14690b;

    /* JADX INFO: renamed from: c */
    public Method f14691c;

    /* JADX INFO: renamed from: d */
    public Context f14692d;

    public ViewOnClickListenerC2740rc(View view, String str) {
        this.f14689a = view;
        this.f14690b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f14691c != null) {
            break;
        }
        View view2 = this.f14689a;
        Context context = view2.getContext();
        while (true) {
            String str2 = this.f14690b;
            if (context == null) {
                int id = view2.getId();
                if (id == -1) {
                    str = "";
                } else {
                    str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                }
                StringBuilder sbM7642r = n32.m7642r("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                sbM7642r.append(view2.getClass());
                sbM7642r.append(str);
                throw new IllegalStateException(sbM7642r.toString());
            }
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                    this.f14691c = method;
                    this.f14692d = context;
                    break;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        try {
            this.f14691c.invoke(this.f14692d, view);
        } catch (IllegalAccessException e) {
            qg1.m9203k("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            qg1.m9203k("Could not execute method for android:onClick", e2);
        }
    }
}
