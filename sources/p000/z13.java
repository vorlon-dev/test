package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z13 implements el3 {
    private Object value;

    public z13(Object obj) {
        this.value = obj;
    }

    public abstract void afterChange(q42 q42Var, Object obj, Object obj2);

    public boolean beforeChange(q42 q42Var, Object obj, Object obj2) {
        q42Var.getClass();
        return true;
    }

    @Override // p000.dl3
    public Object getValue(Object obj, q42 q42Var) {
        q42Var.getClass();
        return this.value;
    }

    @Override // p000.el3
    public void setValue(Object obj, q42 q42Var, Object obj2) {
        q42Var.getClass();
        Object obj3 = this.value;
        if (beforeChange(q42Var, obj3, obj2)) {
            this.value = obj2;
            afterChange(q42Var, obj3, obj2);
        }
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
