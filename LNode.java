public class LNode{

	private int val;
	private LNode previous;
	private LNode next;
	
	public LNode(LNode p, int v, LNode n){

		previous = p;
		val = v;
		next = n;
	}
	
	public int getVal(){
		return val;		
	} 
	
	public void setVal(int v){
		val = v;
	}	
	
	public LNode getNext(){
		return next;
	}
	
	public void setNext(LNode n){
		next = n;
	}

	public LNode getPrevious(){
		return previous;
	}

	public void setPrevious(LNode p){
		previous = p;
	}
}