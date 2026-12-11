package p000;

import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.http.content.OutgoingContent;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mg1 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10569b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10570c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f10571d;

    public /* synthetic */ mg1(og1 og1Var, String str, String str2, xe3 xe3Var) {
        this.f10568a = 0;
        this.f10569b = str;
        this.f10570c = str2;
        this.f10571d = xe3Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        Object obj2;
        int i = this.f10568a;
        Object obj3 = this.f10571d;
        Object obj4 = this.f10570c;
        Object obj5 = this.f10569b;
        switch (i) {
            case 0:
                String str = (String) obj5;
                String str2 = (String) obj4;
                xe3 xe3Var = (xe3) obj3;
                xq2 xq2Var = (xq2) obj;
                xe3 xe3Var2 = og1.f11806c;
                xe3 xe3Var3 = og1.f11807d;
                String str3 = "";
                if (((String) rl5.m9596p(xq2Var, xe3Var3, "")).equals(str)) {
                    xe3 xe3VarM8125c = og1.m8125c(xq2Var, str);
                    if (xe3VarM8125c != null && !xe3VarM8125c.f18921a.equals(str2)) {
                        og1.m8126d(xq2Var, str);
                        HashSet hashSet = new HashSet((Collection) rl5.m9596p(xq2Var, xe3Var, new HashSet()));
                        hashSet.add(str);
                        xq2Var.m11372f(xe3Var, hashSet);
                    }
                    return null;
                }
                long jLongValue = ((Long) rl5.m9596p(xq2Var, xe3Var2, 0L)).longValue();
                if (jLongValue + 1 == 30) {
                    long jLongValue2 = ((Long) rl5.m9596p(xq2Var, xe3Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : xq2Var.m11367a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((xe3) entry.getKey()).f18921a;
                                    str4 = str5;
                                    hashSet2 = set;
                                }
                            }
                        }
                    }
                    obj2 = null;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str4);
                    str3.getClass();
                    xq2Var.m11372f(new xe3(str3), hashSet3);
                    jLongValue = jLongValue2 - 1;
                    xq2Var.m11372f(xe3Var2, Long.valueOf(jLongValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) rl5.m9596p(xq2Var, xe3Var, new HashSet()));
                hashSet4.add(str);
                xq2Var.m11372f(xe3Var, hashSet4);
                xq2Var.m11372f(xe3Var2, Long.valueOf(jLongValue + 1));
                xq2Var.m11372f(xe3Var3, str);
                return obj2;
            case 1:
                return HttpCacheKt.mergedHeadersLookup$lambda$0((OutgoingContent) obj5, (n91) obj4, (n91) obj3, (String) obj);
            default:
                C2996xd c2996xd = (C2996xd) obj3;
                Throwable th = (Throwable) obj;
                ((C2771s) obj5).invoke(th);
                C2972ws c2972ws = (C2972ws) ((by3) obj4).f1865c;
                c2972ws.m11067f(th, false);
                while (true) {
                    Object objM3230b = C1334dx.m3230b(c2972ws.mo7874b());
                    if (objM3230b == null) {
                        return Unit.INSTANCE;
                    }
                    c2996xd.invoke(objM3230b, th);
                }
                break;
        }
    }

    public /* synthetic */ mg1(Object obj, Object obj2, ca1 ca1Var, int i) {
        this.f10568a = i;
        this.f10569b = obj;
        this.f10570c = obj2;
        this.f10571d = ca1Var;
    }
}
