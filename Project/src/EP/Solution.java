package EP;

public interface Solution {

    public double calculateComfort();
    public Solution mutate();
    public Solution deepCopy();
    public String getFormatedEmpire();
}
