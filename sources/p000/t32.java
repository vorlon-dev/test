package p000;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t32 implements n13, rq4 {

    /* JADX INFO: renamed from: a */
    public final boolean f15829a = true;

    /* JADX INFO: renamed from: b */
    public final JsonWriter f15830b;

    /* JADX INFO: renamed from: c */
    public final Map f15831c;

    /* JADX INFO: renamed from: d */
    public final Map f15832d;

    /* JADX INFO: renamed from: e */
    public final m13 f15833e;

    /* JADX INFO: renamed from: f */
    public final boolean f15834f;

    public t32(Writer writer, HashMap map, HashMap map2, l22 l22Var, boolean z) {
        this.f15830b = new JsonWriter(writer);
        this.f15831c = map;
        this.f15832d = map2;
        this.f15833e = l22Var;
        this.f15834f = z;
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: a */
    public final n13 mo7612a(dy0 dy0Var, Object obj) throws IOException {
        m9935i(obj, dy0Var.f3959a);
        return this;
    }

    @Override // p000.rq4
    /* JADX INFO: renamed from: b */
    public final rq4 mo9216b(String str) throws IOException {
        m9936j();
        this.f15830b.value(str);
        return this;
    }

    @Override // p000.rq4
    /* JADX INFO: renamed from: c */
    public final rq4 mo9217c(boolean z) throws IOException {
        m9936j();
        this.f15830b.value(z);
        return this;
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: d */
    public final n13 mo7613d(dy0 dy0Var, boolean z) throws IOException {
        String str = dy0Var.f3959a;
        m9936j();
        JsonWriter jsonWriter = this.f15830b;
        jsonWriter.name(str);
        m9936j();
        jsonWriter.value(z);
        return this;
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: e */
    public final n13 mo7614e(dy0 dy0Var, int i) throws IOException {
        String str = dy0Var.f3959a;
        m9936j();
        JsonWriter jsonWriter = this.f15830b;
        jsonWriter.name(str);
        m9936j();
        jsonWriter.value(i);
        return this;
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: f */
    public final n13 mo7615f(dy0 dy0Var, double d) throws IOException {
        String str = dy0Var.f3959a;
        m9936j();
        JsonWriter jsonWriter = this.f15830b;
        jsonWriter.name(str);
        m9936j();
        jsonWriter.value(d);
        return this;
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: g */
    public final n13 mo7616g(dy0 dy0Var, long j) throws IOException {
        String str = dy0Var.f3959a;
        m9936j();
        JsonWriter jsonWriter = this.f15830b;
        jsonWriter.name(str);
        m9936j();
        jsonWriter.value(j);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final t32 m9934h(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f15830b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m9934h(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m9935i(entry.getValue(), (String) key);
                    } catch (ClassCastException e) {
                        throw new xr0(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            m13 m13Var = (m13) this.f15831c.get(obj.getClass());
            if (m13Var != null) {
                jsonWriter.beginObject();
                m13Var.mo368a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            qq4 qq4Var = (qq4) this.f15832d.get(obj.getClass());
            if (qq4Var != null) {
                qq4Var.mo368a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f15833e.mo368a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            if (obj instanceof a13) {
                int number = ((a13) obj).getNumber();
                m9936j();
                jsonWriter.value(number);
                return this;
            }
            String strName = ((Enum) obj).name();
            m9936j();
            jsonWriter.value(strName);
            return this;
        }
        if (obj instanceof byte[]) {
            m9936j();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                jsonWriter.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                long j = jArr[i];
                m9936j();
                jsonWriter.value(j);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                jsonWriter.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                jsonWriter.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i < length5) {
                m9934h(numberArr[i]);
                i++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i < length6) {
                m9934h(objArr[i]);
                i++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final t32 m9935i(Object obj, String str) throws IOException {
        boolean z = this.f15834f;
        JsonWriter jsonWriter = this.f15830b;
        if (z) {
            if (obj == null) {
                return this;
            }
            m9936j();
            jsonWriter.name(str);
            m9934h(obj);
            return this;
        }
        m9936j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        m9934h(obj);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final void m9936j() {
        if (this.f15829a) {
            return;
        }
        C0522cg.m1953m("Parent context used since this context was created. Cannot use this context anymore.");
    }
}
