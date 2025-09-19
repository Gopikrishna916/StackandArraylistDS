import java.util.Stack;

public class Stackimplemetation {
    int []a;
    int top=0;
    int size;
    public Stackimplemetation(int n){
        a=new int[n];
        top=0;
        size=n;
    }
    public int insert1(int x){
        if(top < size){
            a[top++]=x;
        }
        return -1;
    }
    public int delete1() {
        if (top > 0) {
            return a[--top];

        }
        return -1;
    }
    public int peak(){
        if(top==0){
            return -1;
        }
        return a[top];
    }
    public void   print(){
        for(int i=0;i<top;i++){
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
    public int capacity(){
        return top+1;
    }



}
