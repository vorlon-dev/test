package p000;

import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wi3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0618a f18372a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi3(C0618a c0618a) {
        super(0);
        this.f18372a = c0618a;
    }

    @Override // p000.l91
    public final Object invoke() throws Throwable {
        zv0 zv0Var = zv0.f20762a;
        Object objM2202c = this.f18372a.m2202c(FirebaseMessaging.class);
        objM2202c.getClass();
        zv0Var.getClass();
        try {
            try {
                Object objInvoke = objM2202c.getClass().getMethod("register", null).invoke(objM2202c, null);
                objInvoke.getClass();
                return (Task) objInvoke;
            } catch (InvocationTargetException e) {
                Throwable targetException = e.getTargetException();
                if (targetException == null) {
                    throw e;
                }
                throw targetException;
            }
        } catch (NoSuchMethodException e2) {
            throw new tv0(uv0.REGISTER_API_UNAVAILABLE, "Firebase Installation ID registration is enabled but FirebaseMessaging.register() was not found. It requires firebase-messaging 25.1.2 or newer, and has to survive minification, so check that OneSignal's consumer ProGuard rules are applied.", e2);
        }
    }
}
