package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: l2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2445l2 {
    private final C0447av callOptions;
    private final AbstractC2489lw channel;

    public AbstractC2445l2(AbstractC2489lw abstractC2489lw, C0447av c0447av) {
        jd1.m6448t(abstractC2489lw, "channel");
        this.channel = abstractC2489lw;
        jd1.m6448t(c0447av, "callOptions");
        this.callOptions = c0447av;
    }

    public abstract AbstractC2445l2 build(AbstractC2489lw abstractC2489lw, C0447av c0447av);

    public final C0447av getCallOptions() {
        return this.callOptions;
    }

    public final AbstractC2489lw getChannel() {
        return this.channel;
    }

    public final AbstractC2445l2 withCallCredentials(AbstractC2932vu abstractC2932vu) {
        AbstractC2489lw abstractC2489lw = this.channel;
        C0447av c0447av = this.callOptions;
        c0447av.getClass();
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av);
        c2527mlM1254b.f10675f = abstractC2932vu;
        return build(abstractC2489lw, new C0447av(c2527mlM1254b));
    }

    @Deprecated
    public final AbstractC2445l2 withChannel(AbstractC2489lw abstractC2489lw) {
        return build(abstractC2489lw, this.callOptions);
    }

    public final AbstractC2445l2 withCompression(String str) {
        AbstractC2489lw abstractC2489lw = this.channel;
        C0447av c0447av = this.callOptions;
        c0447av.getClass();
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av);
        c2527mlM1254b.f10671b = str;
        return build(abstractC2489lw, new C0447av(c2527mlM1254b));
    }

    public final AbstractC2445l2 withDeadline(ih0 ih0Var) {
        AbstractC2489lw abstractC2489lw = this.channel;
        C0447av c0447av = this.callOptions;
        c0447av.getClass();
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av);
        c2527mlM1254b.f10673d = ih0Var;
        return build(abstractC2489lw, new C0447av(c2527mlM1254b));
    }

    public final AbstractC2445l2 withDeadlineAfter(long j, TimeUnit timeUnit) {
        AbstractC2489lw abstractC2489lw = this.channel;
        C0447av c0447av = this.callOptions;
        c0447av.getClass();
        if (timeUnit == null) {
            C0522cg.m1954n("units");
            return null;
        }
        ih0 ih0Var = new ih0(timeUnit.toNanos(j));
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av);
        c2527mlM1254b.f10673d = ih0Var;
        return build(abstractC2489lw, new C0447av(c2527mlM1254b));
    }

    public final AbstractC2445l2 withExecutor(Executor executor) {
        AbstractC2489lw abstractC2489lw = this.channel;
        C0447av c0447av = this.callOptions;
        c0447av.getClass();
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av);
        c2527mlM1254b.f10674e = executor;
        return build(abstractC2489lw, new C0447av(c2527mlM1254b));
    }

    public final AbstractC2445l2 withInterceptors(f00... f00VarArr) {
        AbstractC2489lw h00Var = this.channel;
        List listAsList = Arrays.asList(f00VarArr);
        jd1.m6448t(h00Var, "channel");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                xh2.m11303i();
                return null;
            }
            h00Var = new h00(h00Var);
        }
        return build(h00Var, this.callOptions);
    }

    public final AbstractC2445l2 withMaxInboundMessageSize(int i) {
        return build(this.channel, this.callOptions.m1256c(i));
    }

    public final AbstractC2445l2 withMaxOutboundMessageSize(int i) {
        return build(this.channel, this.callOptions.m1257d(i));
    }

    public final <T> AbstractC2445l2 withOption(C3108zu c3108zu, T t) {
        return build(this.channel, this.callOptions.m1258e(c3108zu, t));
    }

    public final AbstractC2445l2 withWaitForReady() {
        AbstractC2489lw abstractC2489lw = this.channel;
        C0447av c0447av = this.callOptions;
        c0447av.getClass();
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av);
        c2527mlM1254b.f10678x = Boolean.TRUE;
        return build(abstractC2489lw, new C0447av(c2527mlM1254b));
    }
}
