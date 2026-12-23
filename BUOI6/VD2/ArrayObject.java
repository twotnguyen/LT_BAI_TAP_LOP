// ArrayObject: code mẫu trong VD02.pdf (VD06-2) - đóng gói mảng số nguyên để tuần tự hóa qua Socket.
import java.io.Serializable;

public class ArrayObject implements Serializable {
    private static final long serialVersionUID = 1L;
    private int[] a = null;

    public ArrayObject() {
    }

    public void setArray(int a[]) {
        this.a = a;
    }

    public int[] getArray() {
        return a;
    }
}
