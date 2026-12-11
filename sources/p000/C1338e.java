package p000;

import androidx.appcompat.widget.ActionBarContextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.C2426a;
import kotlinx.serialization.json.C2428c;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: renamed from: e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1338e implements ys4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3987a;

    /* JADX INFO: renamed from: b */
    public int f3988b;

    /* JADX INFO: renamed from: c */
    public boolean f3989c;

    /* JADX INFO: renamed from: d */
    public final Object f3990d;

    public C1338e(C0447av c0447av, int i, boolean z) {
        this.f3987a = 1;
        jd1.m6448t(c0447av, "callOptions");
        this.f3990d = c0447av;
        this.f3988b = i;
        this.f3989c = z;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009a -> B:27:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public static final java.lang.Object m3257d(p000.C1338e r13, p000.sh0 r14, p000.AbstractC2620on r15) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1338e.m3257d(e, sh0, on):java.lang.Object");
    }

    @Override // p000.ys4
    /* JADX INFO: renamed from: a */
    public void mo3258a() {
        this.f3989c = true;
    }

    @Override // p000.ys4
    /* JADX INFO: renamed from: b */
    public void mo3259b() {
        super/*android.view.View*/.setVisibility(0);
        this.f3989c = false;
    }

    @Override // p000.ys4
    /* JADX INFO: renamed from: c */
    public void mo3260c() {
        if (this.f3989c) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f3990d;
        actionBarContextView.f508f = null;
        super/*android.view.View*/.setVisibility(this.f3988b);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC2427b m3261e() {
        AbstractC2427b c2428c;
        Object obj;
        AbstractC3023y0 abstractC3023y0 = (AbstractC3023y0) this.f3990d;
        byte bM11445v = abstractC3023y0.m11445v();
        if (bM11445v == 1) {
            return m3263g(true);
        }
        if (bM11445v == 0) {
            return m3263g(false);
        }
        if (bM11445v != 6) {
            if (bM11445v == 8) {
                return m3262f();
            }
            AbstractC3023y0.m11430q(abstractC3023y0, "Cannot read Json element because of unexpected ".concat(t93.m9960D(bM11445v)), 0, null, 6);
            throw null;
        }
        int i = this.f3988b + 1;
        this.f3988b = i;
        if (i == 200) {
            r32 r32Var = new r32(this, null);
            Unit unit = Unit.INSTANCE;
            Object obj2 = rh0.f14751a;
            sh0 sh0Var = new sh0();
            sh0Var.f15450a = r32Var;
            sh0Var.f15451b = unit;
            sh0Var.f15452c = sh0Var;
            Object obj3 = rh0.f14751a;
            sh0Var.f15453d = obj3;
            while (true) {
                obj = sh0Var.f15453d;
                Continuation continuation = sh0Var.f15452c;
                if (continuation == null) {
                    break;
                }
                if (Result.m12275equalsimpl0(obj3, obj)) {
                    try {
                        r32 r32Var2 = sh0Var.f15450a;
                        Unit unit2 = sh0Var.f15451b;
                        im4.m4988g(3, r32Var2);
                        Object objInvoke = r32Var2.invoke(sh0Var, unit2, continuation);
                        if (objInvoke != vz1.getCOROUTINE_SUSPENDED()) {
                            continuation.resumeWith(Result.m12273constructorimpl(objInvoke));
                        }
                    } catch (Throwable th) {
                        continuation.resumeWith(Result.m12273constructorimpl(new Result.Failure(th)));
                    }
                } else {
                    sh0Var.f15453d = obj3;
                    continuation.resumeWith(obj);
                }
            }
            AbstractC2425a.m6890b(obj);
            c2428c = (AbstractC2427b) obj;
        } else {
            byte bM11436g = abstractC3023y0.m11436g((byte) 6);
            if (abstractC3023y0.m11445v() == 4) {
                AbstractC3023y0.m11430q(abstractC3023y0, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (abstractC3023y0.mo1853c()) {
                String strM11440l = this.f3989c ? abstractC3023y0.m11440l() : abstractC3023y0.m11438j();
                abstractC3023y0.m11436g((byte) 5);
                linkedHashMap.put(strM11440l, m3261e());
                bM11436g = abstractC3023y0.mo1855f();
                if (bM11436g != 4) {
                    if (bM11436g == 7) {
                        break;
                    }
                    AbstractC3023y0.m11430q(abstractC3023y0, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bM11436g == 6) {
                abstractC3023y0.m11436g((byte) 7);
            } else if (bM11436g == 4) {
                u30.m10248F(abstractC3023y0, "object");
                throw null;
            }
            c2428c = new C2428c(linkedHashMap);
        }
        this.f3988b--;
        return c2428c;
    }

    /* JADX INFO: renamed from: f */
    public C2426a m3262f() {
        AbstractC3023y0 abstractC3023y0 = (AbstractC3023y0) this.f3990d;
        byte bMo1855f = abstractC3023y0.mo1855f();
        if (abstractC3023y0.m11445v() == 4) {
            AbstractC3023y0.m11430q(abstractC3023y0, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractC3023y0.mo1853c()) {
            arrayList.add(m3261e());
            bMo1855f = abstractC3023y0.mo1855f();
            if (bMo1855f != 4) {
                boolean z = bMo1855f == 9;
                int i = abstractC3023y0.f19302a;
                if (!z) {
                    AbstractC3023y0.m11430q(abstractC3023y0, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bMo1855f == 8) {
            abstractC3023y0.m11436g((byte) 9);
        } else if (bMo1855f == 4) {
            u30.m10248F(abstractC3023y0, "array");
            throw null;
        }
        return new C2426a(arrayList);
    }

    /* JADX INFO: renamed from: g */
    public AbstractC2429d m3263g(boolean z) {
        AbstractC3023y0 abstractC3023y0 = (AbstractC3023y0) this.f3990d;
        String strM11440l = (this.f3989c || !z) ? abstractC3023y0.m11440l() : abstractC3023y0.m11438j();
        return (z || !nz1.m7903b(strM11440l, "null")) ? new c32(strM11440l, z) : JsonNull.INSTANCE;
    }

    public String toString() {
        switch (this.f3987a) {
            case 1:
                u11 u11VarM9565A = rl5.m9565A(this);
                u11VarM9565A.m10230b((C0447av) this.f3990d, "callOptions");
                u11VarM9565A.m10232d("previousAttempts", String.valueOf(this.f3988b));
                u11VarM9565A.m10231c("isTransparentRetry", this.f3989c);
                return u11VarM9565A.toString();
            default:
                return super.toString();
        }
    }

    public C1338e(k22 k22Var, AbstractC3023y0 abstractC3023y0) {
        this.f3987a = 2;
        this.f3990d = abstractC3023y0;
        this.f3989c = k22Var.f8865c;
    }

    public C1338e(ActionBarContextView actionBarContextView) {
        this.f3987a = 0;
        this.f3990d = actionBarContextView;
        this.f3989c = false;
    }
}
