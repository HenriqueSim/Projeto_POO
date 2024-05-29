package EP;

public interface IEvent extends Comparable<IEvent>{

    public int compareTo(IEvent event);

    public void execute();
}
