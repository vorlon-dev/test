package p000;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ui3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public static final ui3 f17036a = new ui3();

    public ui3() {
        super(0);
    }

    @Override // p000.l91
    public final Object invoke() {
        boolean z;
        zv0.f20762a.getClass();
        try {
            FirebaseMessaging.class.getMethod("register", null);
            z = true;
        } catch (NoSuchMethodException unused) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
