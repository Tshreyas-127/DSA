package Queue;

public class Circular_Queue {//bounded buffer uses this
	
	int front=0 ,rear=-1, MaxSize, Circularqueue[],counter=0;
	void create_CircQueue(int size)
	{
	MaxSize=size;
	Circularqueue=new int[MaxSize];	
	}
	
	
	//enqueue: entry on queue; In this rear+1 and then new entry taken
	void enqueue(int data)
	{
		Circularqueue[(rear+1)%MaxSize]=data ;
		counter+=1;
	}
	
	
	
	//is_full:
	// if rear is at last location return true(full) else false
	boolean is_full()
	{
//	if(counter == MaxSize)
//	return true;
//
//	else
//
//	return false;
	return(counter == MaxSize);
	}
	
	
	
	//dequeue: 
	//remove and returns element from front
	//in this front+1 on every dequeue
	int dequeue()
	{
		int temp = Circularqueue[front];
		front = (front+1)%MaxSize;
		counter--;
		return(temp);
	}
	
	
	//is_empty
	boolean is_empty()
	{
//	if(counter==0)
//	return true;
//	else
//
//	return false;
	return(counter==0);
	}
	
	
	
	
	void print_circular_queue()// print 
	{
		int i = front, c = 0;
		while(c<counter){
			System.out.println(Circularqueue[i]+",");
			i=(i+1)%MaxSize;
			c++;
		}
	}	
}
