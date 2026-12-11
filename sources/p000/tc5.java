package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p012firebaseauthapi.C0535a;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tc5 extends va5 {

    /* JADX INFO: renamed from: c */
    public final String f16037c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0535a f16038d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc5(C0535a c0535a, va5 va5Var, String str) {
        super(va5Var.f17566a, va5Var.f17567b);
        Objects.requireNonNull(c0535a);
        this.f16038d = c0535a;
        this.f16037c = str;
    }

    @Override // p000.va5, p000.ta5
    /* JADX INFO: renamed from: a */
    public final void mo7394a(Status status) {
        int i = 0;
        C0535a.f2444e.m11951c(n32.m7634j("SMS verification code request failed: ", nz1.m7918r(status.f2424a), ServerSentEventKt.SPACE, status.f2425b), new Object[0]);
        C0535a c0535a = this.f16038d;
        HashMap map = c0535a.f2447c;
        String str = this.f16037c;
        vc5 vc5Var = (vc5) map.get(str);
        if (vc5Var == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(vc5Var.f17584b);
        c0535a.m2046e(str);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((va5) obj).mo7394a(status);
        }
    }

    @Override // p000.va5, p000.ta5
    public final void zzb(String str) {
        C0535a.f2444e.m11949a("onCodeSent", new Object[0]);
        C0535a c0535a = this.f16038d;
        HashMap map = c0535a.f2447c;
        String str2 = this.f16037c;
        vc5 vc5Var = (vc5) map.get(str2);
        if (vc5Var == null) {
            return;
        }
        Iterator it = vc5Var.f17584b.iterator();
        while (it.hasNext()) {
            ((va5) it.next()).zzb(str);
        }
        vc5Var.f17589g = true;
        vc5Var.f17586d = str;
        if (vc5Var.f17583a <= 0) {
            vc5 vc5Var2 = (vc5) c0535a.f2447c.get(str2);
            if (vc5Var2 == null) {
                return;
            }
            if (!vc5Var2.f17591i) {
                c0535a.m2048g(str2);
            }
            c0535a.m2046e(str2);
            return;
        }
        if (!vc5Var.f17585c) {
            c0535a.m2048g(str2);
        } else {
            if (lh0.m7219T(vc5Var.f17587e)) {
                return;
            }
            C0535a.m2043d(c0535a, str2);
        }
    }
}
