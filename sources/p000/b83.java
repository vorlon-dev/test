package p000;

import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b83 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f1378a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1379b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ e83 f1380c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f1381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b83(List<jw1> list, String str, e83 e83Var, List<jw1> list2, Continuation<? super b83> continuation) {
        super(2, continuation);
        this.f1378a = list;
        this.f1379b = str;
        this.f1380c = e83Var;
        this.f1381d = list2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new b83(this.f1378a, this.f1379b, this.f1380c, this.f1381d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((b83) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        try {
            for (jw1 jw1Var : this.f1378a) {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = jw1Var.f8752c;
                kw1 kw1Var = jw1Var.f8751b;
                if (jSONArray2 != null) {
                    int length = jSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        String string = jSONArray2.getString(i);
                        AbstractC2606oe.m8066U(((ch0) this.f1380c.f4147a).m1955a(), "cached_unique_outcome", new String[0], "channel_influence_id = ? AND channel_type = ? AND name = ?", new String[]{string, kw1Var.toString(), this.f1379b}, null, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, new a83(jSONArray, string), 112);
                    }
                    if (jSONArray.length() > 0) {
                        jw1 jw1Var2 = new jw1(kw1Var, jw1Var.f8750a, jw1Var.f8752c);
                        jw1Var2.f8752c = jSONArray;
                        this.f1381d.add(jw1Var2);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }
}
