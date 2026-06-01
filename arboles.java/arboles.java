public class AB<T extends Comparable <T>>{
    private Nodo <T> raiz;

protected class Nodo <T>{
    private T info;
    private Nodo <T> izq;
    private Nodo <T> der;

    public Nodo (T info){
        this.info =info;
    }
}
    public void agregar (T elem){
        Nodo <T> nuevo = new Nodo <T>(elem);
        if (raiz == null){
            raiz=nuevo;
        }
        else{
            agregar (raiz, nuevo);
            }
        }
    private void agregar (Nodo<T> padre , Nodo<T> nuevo){
        if (padre.izq==null) {
            padre.izq = nuevo;
        }
        else{
            if (padre.der==null) {
                padre.der =nuevo;
            }
            else{
                agregar(padre.der, nuevo);
                     }
                }
            }       

    
    public int cantNodos(){  
        return (raiz==null)? 0 : cantNodos(raiz);
    }
    private int cantNodos(Nodo <T> nodo){
        int cantIzq = (nodo.izq==null)? 0: cantNodos(nodo.izq);
        int cantder = (nodo.der==null)? 0 : cantNodos(nodo.der);
        return 1 +cantIzq+cantder;
    }
    public Nodo<T> buscar (T info){
        return (raiz==null)? null : buscar (raiz , info);
    }
    private Nodo<T> buscar (Nodo<T> nodo, T info){
        if (nodo.info.equals(info)) return nodo;
        else{
            Nodo<T> izq = null;
            Nodo<T> der = null;
            if (nodo.izq!= null){
                izq=buscar(nodo.izq, info);
            }
            if (nodo.der!=null){
                der=buscar(nodo.der,info);
            }
            if (izq!=null) return izq;
            else return der;
        }

    }
    public boolean pertenece (T elem){
        return (raiz==null)? false : pertenece(raiz, elem); 
    }
    private boolean pertenece (Nodo <T> nodo, T elem){
        if (nodo.info.equals(elem)) return true; 

        boolean resultado= false;
        if (nodo.izq!=null){
            resultado= resultado || pertenece(nodo.izq, elem);
        }
        if (nodo.der!=null){
            resultado= resultado || pertenece (nodo.der, elem);
        }
        return resultado;
        }
    
    public int altura (){
        return (raiz==null)? 0 : altura(raiz);
    }
    private int altura (Nodo <T> nodo){
        int altizq= (nodo.izq ==null)? 0 : altura(nodo.izq);
        int altder= (nodo.der==null)?0 : altura(nodo.der);
        return 1+ Math.max (altizq,altder);
        
    }

    public boolean esBalanceado(){
        if (raiz==null){
            return true;
        }
        else{
            return esBalanceado(raiz);
        }
    }
    private boolean esBalanceado(Nodo <T> nodo){
        boolean ret = true;
        int altizq= 0;
        int altder= 0;
        if (nodo.izq!=null){
            altizq=altura(nodo.izq);
            ret= ret && esBalanceado(nodo.izq);
        }
        if (nodo.der!=null){
            altder= altura (nodo.der);
            ret= ret && esBalanceado(nodo.der);
        }
        ret=ret&&Math.abs(altizq-altder)<=1;
        return ret;
        }
    public T minimo (){
        return minimo (raiz);
    }
    private T minimo (Nodo <T> n ){
        if (n== null){
            return null;
        }
        T min= n.info; 
        T minizq= minimo (n.izq);
        if (minizq!=null && minizq.compareTo(min)<0){
            min=minizq;
        } 
        T minder = minimo (n.der);
        if (minder!=null && minder.compareTo(min)<0){
            min=minder;
        }
        return min;
    }
    
    public int nivel (T info){
        return nivel(raiz, info , 0);
    }
    private int nivel (Nodo n, T info, int nivelactual){
       if (n==null){
        return -1;
       }
       if ( n.info.equals(info)){
        return nivelactual;
       }
       int nivelizq= nivel(n.izq,info,nivelactual +1);
       if (nivelizq != -1){
        return nivelizq;
       }
       return nivel(n.der,info,nivelactual+1);
        }

    public int hojas() {
        return hojas(raiz);
    }

    private int hojas(Nodo n) {
        if (n == null) {
            return 0;
        }

        if (n.izq == null && n.der == null) {
            return 1;
        }

        return hojas(n.izq) + hojas(n.der);
    }
    public int longanisa (){
        return longanisa(raiz);
    }
    private int longanisa (Nodo n) {
        if (n==null){
            return null;
        }
        int ramamax= 0;
        if(n.izq!=null) {
            int ramaizq= longanisa(n.izq) +1 ;
                if(ramaizq>rammax){
                    ramamax=ramaizq;
                }
        if(n.der!=null){
            int ramader=longanisa(n.der)+1;
                if (ramader>rammamax){
                    ramamax=ramader;
                }
        }
        return ramamax;
        }

    }
    public void cambiarporhijo(){
        cambiarporhijo(raiz);
    }
    private void cambiarporhijo(Nodo n) {
         if (n==null){
                return ;
            }
        cambiarporhijo(n.der);
        cambiarporhijo(n.izq);

        if (n.izq!=null && n.der!=null){
            
            if(n.izq.info.compareTo(n.der.info)>0){
                n.info= n.izq.info;
            }
            else{
                n.info=n.der.info;
                }
            }
        }
    }
        //es O(n) porque a cada elemento se le accede una sola ves y como no sabemos cuantas veces se accede y sabemo que el arbol tiene n nodas sabes que tardaria n veces es completar 
        // no cambia de ordenamiento estando balanceado o no porque simpre se accede una sola ves a cada hoja
    

public class ABB <T> extends AB <T>{
    private Nodo <T> raiz;
    protected class Nodo <T>{
    private T info;
    private Nodo izq; 
    private Nodo der;

    public Nodo (T info){
        this.info =info;
    }
    @override
    public int nivel (T info){
        return nivel(raiz, info , 0);
    }
    @override
    private int nivel (Nodo n, T info, int nivelactual){
       if (n==null){
        return -1;
       }
       if ( n.info.equals(info)){
        return nivelactual;
       }
       int nivelizq= nivel(n.izq,info,nivelactual +1);
       if (nivelizq != -1){
        return nivelizq;
       }
       return nivel(n.der,info,nivelactual+1);
        }
    @override
    public int hojas() {
        return hojas(raiz);
    }
    @override
    private int hojas(Nodo n) {
        if (n == null) {
            return 0;
        }

        if (n.izq == null && n.der == null) {
            return 1;
        }

        return hojas(n.izq) + hojas(n.der);
    }
    @override
        public T minimo (){
        return minimo (raiz);
    }
    private T minimo (Nodo <Integer> n ){
        if (n== null){
            return null;
        }
        if (n.izq==null){
            return n.info;
        }
        return minimo(n.izq);
        }
        //ABB: balanceado: O(log n)
        //ABB: debalanceado: O(n)
        // en el abb si importa si el arbol esta balanceado 
        
    }
      @Override
    public T minimo (){
        return minimo (raiz);
    }
    private T minimo (Nodo <T> n){
        if (n== null){
            return null;
        }
        if (n.izq==null){
            return n.info;
        }
        return minimo(n.izq);
        }
    @Override
    public String inorder (){
        return inorder(raiz);
    }
    private String inorder(Nodo n){
        if (n==null){
            return "";
        }
        return inorder(n.izq) + n.elem + "" + inorder(n.der);
    }
        
    @Override
    public String Preorden(){ 
        return inorder(raiz);
    }
    private String Preorden(Nodo n){
        if (n==null){
            return "";
        }
        return n.elem + "" + Preorden(n.izq) + Preourden(n.der);
        
    }

    @Override
    public String Postorden(){
        return Postorden(raiz);
    }
    private String Postorden(Nodo n){
        if (n==null){
            return "" ;
        }
        return  Postorden(n.izq) + Postorden(n.der) + "" + n.info;
    }
    //cuando usamos inorden 

 
        @Override
    public String desorden (){
        return inorder(raiz);
    }
    private String desoden(Nodo n){
        if (n==null){
            return "";
        }
        return inorder(n.der) + n.elem + "" + inorder(n.izq);
    }
        public int longanisa (){
        return longanisa(raiz);
    }
    private int longanisa (Nodo n) {
        if (n==null){
            return null;
        }
        int ramamax= 0;
        if(n.izq!=null) {
            int ramaizq= longanisa(n.izq) +1 ;
                if(ramaizq>rammax){
                    ramamax=ramaizq;
                }
        if(n.der!=null){
            int ramader=longanisa(n.der)+1;
                if (ramader>rammamax){
                    ramamax=ramader;
                }
        }
        return ramamax;
            } 
        }
    Public <T> maximaHoja (){
            return maximahoja(raiz);
        }

    private <T> maximahoja (Nodo <T> n){
        if (n==null) {
             return null;
        }
        if (n.der==null && n.izq==null){
            return n.elem;
        }
        if (n.der!=null){
            return maximaHoja(n.der);
        }
            return maximaHoja(n.izq);
        }
        
        
        
        public <T> mmaximaHoja (){
            return mmaximaHoja(raiz);
        }
        private <T> mmaximahoja (Nodo <T> n){
            if(n==null){
                return null;
            }
            if (n.der==null && n.izq==null){
                return n.info;
            }
            if(n.der!=null){
                return mmaximahoja(n.der.info);
        }
                return mmaximahoja(n.izq.info);
    
            }
        }