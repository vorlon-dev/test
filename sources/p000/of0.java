package p000;

import android.content.Context;
import android.content.SharedPreferences;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class of0 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11785a;

    /* JADX INFO: renamed from: b */
    public int f11786b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11787c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ of0(Object obj, Continuation continuation, int i) {
        super(1, continuation);
        this.f11785a = i;
        this.f11787c = obj;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        int i = this.f11785a;
        Object obj = this.f11787c;
        switch (i) {
            case 0:
                return new of0((k14) obj, continuation, 0);
            case 1:
                return new of0((qg0) obj, continuation, 1);
            default:
                return new of0((cx1) obj, continuation, 2);
        }
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f11785a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((of0) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        Context context;
        int i = this.f11785a;
        Object obj2 = this.f11787c;
        switch (i) {
            case 0:
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i2 = this.f11786b;
                if (i2 == 0) {
                    AbstractC2425a.m6890b(obj);
                    k14 k14Var = (k14) obj2;
                    this.f11786b = 1;
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) k14Var.f8855e.getValue()).edit();
                    Set set = k14Var.f8856f;
                    if (set == null) {
                        editorEdit.clear();
                    } else {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            editorEdit.remove((String) it.next());
                        }
                    }
                    if (!editorEdit.commit()) {
                        gu0.m4318i("Unable to delete migrated keys from SharedPreferences.");
                        return null;
                    }
                    if (((SharedPreferences) k14Var.f8855e.getValue()).getAll().isEmpty() && (context = k14Var.f8853c) != null) {
                        context.deleteSharedPreferences(k14Var.f8854d);
                    }
                    if (set != null) {
                        set.clear();
                    }
                    if (Unit.INSTANCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i3 = this.f11786b;
                if (i3 == 0) {
                    AbstractC2425a.m6890b(obj);
                    this.f11786b = 1;
                    Object objInvoke = ((qg0) obj2).invoke(this);
                    return objInvoke == coroutine_suspended2 ? coroutine_suspended2 : objInvoke;
                }
                if (i3 == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                Object coroutine_suspended3 = vz1.getCOROUTINE_SUSPENDED();
                int i4 = this.f11786b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        AbstractC2425a.m6890b(obj);
                        return obj;
                    }
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                HttpClient httpClient = ((cx1) obj2).f3305a;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "https://music.youtube.com/sw.js_data");
                httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                this.f11786b = 1;
                Object objExecute = httpStatement.execute(this);
                return objExecute == coroutine_suspended3 ? coroutine_suspended3 : objExecute;
        }
    }
}
