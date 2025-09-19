import java.util.Arrays;

public class ArrayListImplementation {
    int a[];
    int top;
    int size;
    public ArrayListImplementation(int size){
        this.size = size;
        a=new int[size];
        top=0;
    }
    public void add(int x){
        if(top==size){
            resize();
        }
        a[top++]=x;
    }
    public void resize(){
        int n1 = size;
        size = size+size/2;
        int []b=new int[size];
        for(int i=0;i<n1;i++){
            b[i]=a[i];
        }
        a=b;
    }
    public int remove(){
        if(top>0){
            top--;
            int val = a[top];
            a[top]=0;
            return val;
        }
        return -1;
    }
    public boolean removefirst(){
        if (top == 0)return false;
        if(top>=size-1){
            resize();
        }

        for(int i=0;i<=top;i++) {
            a[i] = a[i + 1];
        }
        a[top+1] = 0;
        top--;
        return true;

    }
    public void addfirst(int x){
        if(top>=size-1){
            resize();
        }
        //System.out.println(top+" "+size);
        //System.out.println(Arrays.toString(a));
        for(int i=top;i>0;i--){
            //System.out.println(i +" "+Arrays.toString(a));
            a[i]=a[i-1];
        }
        a[0]=x;
        //System.out.println(Arrays.toString(a));
    }
}
