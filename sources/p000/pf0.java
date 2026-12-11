package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pf0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public Iterator f13397a;

    /* JADX INFO: renamed from: b */
    public k14 f13398b;

    /* JADX INFO: renamed from: c */
    public Object f13399c;

    /* JADX INFO: renamed from: d */
    public int f13400d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f13401e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List f13402f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ArrayList f13403v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf0(List list, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f13402f = list;
        this.f13403v = arrayList;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        pf0 pf0Var = new pf0(this.f13402f, this.f13403v, continuation);
        pf0Var.f13401e = obj;
        return pf0Var;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((pf0) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r11.f13400d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L30
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L19
            java.util.Iterator r1 = r11.f13397a
            java.lang.Object r5 = r11.f13401e
            java.util.List r5 = (java.util.List) r5
            kotlin.AbstractC2425a.m6890b(r12)
            goto L3d
        L19:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r11)
            return r4
        L1f:
            java.lang.Object r1 = r11.f13399c
            k14 r5 = r11.f13398b
            java.util.Iterator r6 = r11.f13397a
            java.lang.Object r7 = r11.f13401e
            java.util.List r7 = (java.util.List) r7
            kotlin.AbstractC2425a.m6890b(r12)
            r10 = r7
            r7 = r5
            r5 = r10
            goto L5f
        L30:
            kotlin.AbstractC2425a.m6890b(r12)
            java.lang.Object r12 = r11.f13401e
            java.util.List r1 = r11.f13402f
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r5 = r11.f13403v
        L3d:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L96
            java.lang.Object r6 = r1.next()
            k14 r6 = (p000.k14) r6
            r11.f13401e = r5
            r11.f13397a = r1
            r11.f13398b = r6
            r11.f13399c = r12
            r11.f13400d = r3
            java.lang.Object r7 = r6.m6653a(r12, r11)
            if (r7 != r0) goto L5a
            goto L91
        L5a:
            r10 = r1
            r1 = r12
            r12 = r7
            r7 = r6
            r6 = r10
        L5f:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L94
            of0 r12 = new of0
            r8 = 0
            r12.<init>(r7, r4, r8)
            r5.add(r12)
            r11.f13401e = r5
            r11.f13397a = r6
            r11.f13398b = r4
            r11.f13399c = r4
            r11.f13400d = r2
            l14 r12 = r7.f8852b
            o14 r8 = new o14
            bb4 r9 = r7.f8855e
            java.lang.Object r9 = r9.getValue()
            android.content.SharedPreferences r9 = (android.content.SharedPreferences) r9
            java.util.Set r7 = r7.f8856f
            r8.<init>(r9, r7)
            java.lang.Object r12 = r12.invoke(r8, r1, r11)
            if (r12 != r0) goto L92
        L91:
            return r0
        L92:
            r1 = r6
            goto L3d
        L94:
            r12 = r1
            goto L92
        L96:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.pf0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
