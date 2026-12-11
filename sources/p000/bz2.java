package p000;

import android.content.ContentValues;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f1891a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f1892b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1893c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ yy2 f1894d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f1895e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f1896f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ boolean f1897v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ String f1898w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ String f1899x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ long f1900y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ String f1901z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz2(String str, boolean z, int i, yy2 yy2Var, String str2, String str3, boolean z2, String str4, String str5, long j, String str6, Continuation<? super bz2> continuation) {
        super(2, continuation);
        this.f1891a = str;
        this.f1892b = z;
        this.f1893c = i;
        this.f1894d = yy2Var;
        this.f1895e = str2;
        this.f1896f = str3;
        this.f1897v = z2;
        this.f1898w = str4;
        this.f1899x = str5;
        this.f1900y = j;
        this.f1901z = str6;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new bz2(this.f1891a, this.f1892b, this.f1893c, this.f1894d, this.f1895e, this.f1896f, this.f1897v, this.f1898w, this.f1899x, this.f1900y, this.f1901z, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((bz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        boolean z = this.f1897v;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        StringBuilder sb = new StringBuilder("Saving Notification id=");
        String str = this.f1891a;
        sb.append(str);
        String string = sb.toString();
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.DEBUG;
        qd2.m9188c(gc2Var, string, null);
        try {
            boolean z2 = this.f1892b;
            int i = this.f1893c;
            yy2 yy2Var = this.f1894d;
            if (z2) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("dismissed", new Integer(1));
                ((ch0) yy2Var.f20151c).m1955a().m2846S("notification", contentValues, "android_notification_id = " + i, null);
                ((C1536hn) yy2Var.f20153e).m4530b();
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("notification_id", str);
            String str2 = this.f1895e;
            if (str2 != null) {
                contentValues2.put("group_id", str2);
            }
            String str3 = this.f1896f;
            if (str3 != null) {
                contentValues2.put("collapse_id", str3);
            }
            contentValues2.put("opened", new Integer(z ? 1 : 0));
            if (!z) {
                contentValues2.put("android_notification_id", new Integer(i));
            }
            String str4 = this.f1898w;
            if (str4 != null) {
                contentValues2.put(LinkHeader.Parameters.Title, str4);
            }
            String str5 = this.f1899x;
            if (str5 != null) {
                contentValues2.put("message", str5);
            }
            contentValues2.put("expire_time", new Long(this.f1900y));
            contentValues2.put("full_data", this.f1901z);
            ((ch0) yy2Var.f20151c).m1955a().m2852z(contentValues2);
            qd2.m9188c(gc2Var, "Notification saved values: " + contentValues2, null);
            if (!z) {
                ((C1536hn) yy2Var.f20153e).m4530b();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }
}
