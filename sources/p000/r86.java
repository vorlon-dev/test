package p000;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r86 implements InterfaceC2915ve {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14657a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0483bl f14658b;

    public /* synthetic */ r86(C0483bl c0483bl, int i) {
        this.f14657a = i;
        this.f14658b = c0483bl;
    }

    @Override // p000.InterfaceC2915ve
    public final ListenableFuture apply(Object obj) throws IOException {
        ListenableFuture listenableFuture;
        int i = this.f14657a;
        C0483bl c0483bl = this.f14658b;
        switch (i) {
            case 0:
                synchronized (c0483bl.f1614h) {
                    listenableFuture = (ListenableFuture) c0483bl.f1616j;
                    break;
                }
                return listenableFuture;
            case 1:
                return va1.m10626d(c0483bl.m1514d((Uri) va1.m10624b((ListenableFuture) c0483bl.f1608b)));
            case 2:
                c0483bl.m1515e((Uri) va1.m10624b((ListenableFuture) c0483bl.f1608b), obj);
                return yq1.f19927b;
            default:
                Uri uri = (Uri) obj;
                Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".bak")).build();
                try {
                    l66 l66Var = (l66) c0483bl.f1611e;
                    lb4 lb4VarM7106b = l66Var.m7106b(uriBuild);
                    if (((g76) lb4VarM7106b.f9770b).mo4065b((Uri) lb4VarM7106b.f9773e)) {
                        lb4 lb4VarM7106b2 = l66Var.m7106b(uriBuild);
                        lb4 lb4VarM7106b3 = l66Var.m7106b(uri);
                        g76 g76Var = (g76) lb4VarM7106b2.f9770b;
                        if (g76Var != ((g76) lb4VarM7106b3.f9770b)) {
                            throw new b10("Cannot rename file across backends");
                        }
                        g76Var.mo4069f((Uri) lb4VarM7106b2.f9773e, (Uri) lb4VarM7106b3.f9773e);
                    }
                    return yq1.f19927b;
                } catch (IOException e) {
                    return va1.m10625c(e);
                }
        }
    }
}
