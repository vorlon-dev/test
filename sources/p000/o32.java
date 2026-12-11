package p000;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.C2428c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class o32 extends AbstractC3069z0 {

    /* JADX INFO: renamed from: f */
    public final C2428c f11568f;

    /* JADX INFO: renamed from: g */
    public final ww3 f11569g;

    /* JADX INFO: renamed from: h */
    public int f11570h;

    /* JADX INFO: renamed from: i */
    public boolean f11571i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o32(f22 f22Var, C2428c c2428c, String str, ww3 ww3Var) {
        super(f22Var, str);
        f22Var.getClass();
        this.f11568f = c2428c;
        this.f11569g = ww3Var;
    }

    @Override // p000.AbstractC3069z0, p000.nh0
    /* JADX INFO: renamed from: A */
    public final boolean mo3010A() {
        return !this.f11571i && super.mo3010A();
    }

    @Override // p000.AbstractC3069z0
    /* JADX INFO: renamed from: E */
    public AbstractC2427b mo6239E(String str) {
        str.getClass();
        return (AbstractC2427b) jh2.m6504J(mo6240S(), str);
    }

    @Override // p000.AbstractC3069z0
    /* JADX INFO: renamed from: Q */
    public String mo7949Q(ww3 ww3Var, int i) {
        ww3Var.getClass();
        f22 f22Var = this.f20184c;
        dc0.m2995k0(f22Var, ww3Var);
        String strMo353e = ww3Var.mo353e(i);
        if (this.f20186e.f8871i && !mo6240S().f9378a.keySet().contains(strMo353e)) {
            kl5 kl5Var = f22Var.f4746c;
            xp0 xp0Var = dc0.f3576b;
            is0 is0Var = new is0(4, ww3Var, f22Var);
            kl5Var.getClass();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) kl5Var.f9339b;
            Map map = (Map) concurrentHashMap.get(ww3Var);
            Object obj = null;
            Object objInvoke = map != null ? map.get(xp0Var) : null;
            if (objInvoke == null) {
                objInvoke = null;
            }
            if (objInvoke == null) {
                objInvoke = is0Var.invoke();
                Object concurrentHashMap2 = concurrentHashMap.get(ww3Var);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(ww3Var, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(xp0Var, objInvoke);
            }
            Map map2 = (Map) objInvoke;
            for (Object obj2 : mo6240S().f9378a.keySet()) {
                Integer num = (Integer) map2.get((String) obj2);
                if (num != null && num.intValue() == i) {
                    obj = obj2;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return strMo353e;
    }

    @Override // p000.AbstractC3069z0
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public C2428c mo6240S() {
        return this.f11568f;
    }

    @Override // p000.AbstractC3069z0, p000.p50
    /* JADX INFO: renamed from: b */
    public void mo3015b(ww3 ww3Var) {
        Set setM4784p;
        ww3Var.getClass();
        f22 f22Var = this.f20184c;
        if (dc0.m2990f0(f22Var, ww3Var) || (ww3Var.getKind() instanceof ae3)) {
            return;
        }
        dc0.m2995k0(f22Var, ww3Var);
        if (this.f20186e.f8871i) {
            Set setM10179d = tx3.m10179d(ww3Var);
            kl5 kl5Var = f22Var.f4746c;
            xp0 xp0Var = dc0.f3576b;
            kl5Var.getClass();
            Map map = (Map) ((ConcurrentHashMap) kl5Var.f9339b).get(ww3Var);
            Object obj = map != null ? map.get(xp0Var) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = pr0.f13592a;
            }
            setM4784p = i15.m4784p(setM10179d, setKeySet);
        } else {
            setM4784p = tx3.m10179d(ww3Var);
        }
        for (String str : mo6240S().f9378a.keySet()) {
            if (!setM4784p.contains(str) && !nz1.m7903b(str, this.f20185d)) {
                StringBuilder sbM7642r = n32.m7642r("Encountered an unknown key '", str, "' at element: ");
                sbM7642r.append(m11836U());
                sbM7642r.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                sbM7642r.append((Object) u30.m10253K(mo6240S().toString(), -1));
                throw u30.m10274e(-1, sbM7642r.toString());
            }
        }
    }

    @Override // p000.AbstractC3069z0, p000.nh0
    /* JADX INFO: renamed from: c */
    public final p50 mo3016c(ww3 ww3Var) {
        ww3Var.getClass();
        ww3 ww3Var2 = this.f11569g;
        if (ww3Var != ww3Var2) {
            return super.mo3016c(ww3Var);
        }
        AbstractC2427b abstractC2427bM11823F = m11823F();
        String strMo356h = ww3Var2.mo356h();
        if (abstractC2427bM11823F instanceof C2428c) {
            return new o32(this.f20184c, (C2428c) abstractC2427bM11823F, this.f20185d, ww3Var2);
        }
        throw u30.m10276f("Expected " + fm3.m3701a(C2428c.class).m3239f() + ", but had " + fm3.m3701a(abstractC2427bM11823F.getClass()).m3239f() + " as the serialized body of " + strMo356h + " at element: " + m11836U(), abstractC2427bM11823F.toString(), -1);
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: v */
    public int mo6241v(ww3 ww3Var) {
        ww3Var.getClass();
        while (this.f11570h < ww3Var.mo352d()) {
            int i = this.f11570h;
            this.f11570h = i + 1;
            String strM11834R = m11834R(ww3Var, i);
            int i2 = this.f11570h - 1;
            this.f11571i = false;
            if (!mo6240S().containsKey(strM11834R)) {
                boolean z = (this.f20184c.f4744a.f8867e || ww3Var.mo357i(i2) || !ww3Var.mo355g(i2).mo350b()) ? false : true;
                this.f11571i = z;
                if (z) {
                }
            }
            this.f20186e.getClass();
            return i2;
        }
        return -1;
    }

    public /* synthetic */ o32(f22 f22Var, C2428c c2428c, String str, int i) {
        this(f22Var, c2428c, (i & 4) != 0 ? null : str, (ww3) null);
    }
}
