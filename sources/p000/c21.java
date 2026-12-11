package p000;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c21 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1975a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f1976b;

    public /* synthetic */ c21(Context context, int i) {
        this.f1975a = i;
        this.f1976b = context;
    }

    @Override // p000.l91
    public final Object invoke() throws IOException {
        int i = this.f1975a;
        Context context = this.f1976b;
        switch (i) {
            case 0:
                File fileM7235r = lh0.m7235r(context, "firebaseSessions/sessionConfigsDataStore.data");
                d21.m2858b(fileM7235r);
                return fileM7235r;
            default:
                File fileM7235r2 = lh0.m7235r(context, "firebaseSessions/sessionDataStore.data");
                d21.m2858b(fileM7235r2);
                return fileM7235r2;
        }
    }
}
