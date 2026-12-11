package p000;

import androidx.media3.extractor.p003ts.PsExtractor;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tv1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rv1 f16517a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv1(rv1 rv1Var, Continuation<? super tv1> continuation) {
        super(2, continuation);
        this.f16517a = rv1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new tv1(this.f16517a, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((tv1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        jf3 jf3Var;
        Set setM6471b;
        rv1 rv1Var = this.f16517a;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        String[] strArr = {"message_id", "click_ids"};
        String[] strArr2 = {String.valueOf((System.currentTimeMillis() / 1000) - 15552000)};
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        try {
            AbstractC2606oe.m8066U(((ch0) rv1Var.f15027a).m1955a(), "in_app_message", strArr, "last_display < ?", strArr2, null, null, new sv1(linkedHashSet, linkedHashSet2), PsExtractor.VIDEO_STREAM_MASK);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        uk1 uk1Var = rv1Var.f15027a;
        ul1 ul1Var = rv1Var.f15029c;
        ((ch0) uk1Var).m1955a().m2848b("in_app_message", "last_display < ?", strArr2);
        lo1 lo1Var = ((qv1) ul1Var).f14414a;
        if (!linkedHashSet.isEmpty()) {
            jf3 jf3Var2 = (jf3) lo1Var;
            Set setM6471b2 = jf3Var2.m6471b("PREFS_OS_DISPLAYED_IAMS");
            Set setM6471b3 = jf3Var2.m6471b("PREFS_OS_IMPRESSIONED_IAMS");
            if (setM6471b2 != null && !setM6471b2.isEmpty()) {
                LinkedHashSet linkedHashSet3 = new LinkedHashSet(setM6471b2);
                linkedHashSet3.removeAll(linkedHashSet);
                jf3Var2.m6472c("OneSignal", "PREFS_OS_DISPLAYED_IAMS", linkedHashSet3);
            }
            if (setM6471b3 != null && !setM6471b3.isEmpty()) {
                LinkedHashSet linkedHashSet4 = new LinkedHashSet(setM6471b3);
                linkedHashSet4.removeAll(linkedHashSet);
                jf3Var2.m6472c("OneSignal", "PREFS_OS_IMPRESSIONED_IAMS", linkedHashSet4);
            }
        }
        lo1 lo1Var2 = ((qv1) ul1Var).f14414a;
        if (!linkedHashSet2.isEmpty() && (setM6471b = (jf3Var = (jf3) lo1Var2).m6471b("PREFS_OS_CLICKED_CLICK_IDS_IAMS")) != null && !setM6471b.isEmpty()) {
            LinkedHashSet linkedHashSet5 = new LinkedHashSet(setM6471b);
            linkedHashSet5.removeAll(linkedHashSet2);
            jf3Var.m6472c("OneSignal", "PREFS_OS_CLICKED_CLICK_IDS_IAMS", linkedHashSet5);
        }
        return Unit.INSTANCE;
    }
}
