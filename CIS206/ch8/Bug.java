public class Bug
{

	private int position;
	private int direction = 1; //Bug begins in right direction

	public Bug(int initialPosition)
	{
		position = initialPosition;
	}				

	public void move()
	{
		if(direction == 1)
			position ++;
		else if( direction == 2)
			position --;
	}
	
	
	public void turn()
	{
		if(direction == 1)
			direction = 2;
		else
			direction = 1;
	}
	
	public int getPosition()
	{
		return position;
	}			
}
