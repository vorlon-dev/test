package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: p6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2644p6 extends AbstractC1558i6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2691q6 f13172a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f13173b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC0510c6 f13174c;

    public C2644p6(AbstractC2691q6 abstractC2691q6, String str, AbstractC0510c6 abstractC0510c6) {
        this.f13172a = abstractC2691q6;
        this.f13173b = str;
        this.f13174c = abstractC0510c6;
    }

    /* JADX INFO: renamed from: a */
    public final void m8754a(Object obj) {
        AbstractC2691q6 abstractC2691q6 = this.f13172a;
        ArrayList arrayList = abstractC2691q6.f13868d;
        LinkedHashMap linkedHashMap = abstractC2691q6.f13866b;
        String str = this.f13173b;
        Object obj2 = linkedHashMap.get(str);
        AbstractC0510c6 abstractC0510c6 = this.f13174c;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC0510c6 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj2).intValue();
        arrayList.add(str);
        try {
            abstractC2691q6.mo172b(iIntValue, abstractC0510c6, obj);
        } catch (Exception e) {
            arrayList.remove(str);
            throw e;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8755b() {
        this.f13172a.m9054f(this.f13173b);
    }
}
